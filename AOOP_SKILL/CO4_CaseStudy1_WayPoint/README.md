# WayPoint Urban Mobility & Parking

## Case Study 1: Failure Taxonomy, Result Types, Timeout Ambiguity, Idempotency, Retries and Circuit Breakers

## Project Overview

WayPoint is a smart parking application that collects parking fees through a driver's wallet or UPI when a vehicle exits.

The existing system has three problems:

1. Insufficient wallet balance and an invalid ticket ID produce the same generic error.
2. The UPI bank may take more than three seconds to respond, so the system incorrectly treats a timeout as a payment failure.
3. Drivers may scan their tickets again after a timeout. If every scan creates a new payment request ID, the same parking fee may be debited more than once.

The objective is to handle these situations safely, prevent duplicate payments, and keep the application reliable when the payment service is unavailable.

---

# A. Idempotency and Duplicate Payments

## A(a) Define Idempotency

Idempotency means that performing the same operation multiple times produces the same effect as performing it once.

In WayPoint, if a driver scans the same parking ticket multiple times, the system should process the payment only once.

For example:

1. The driver initiates a payment of ₹100.
2. The system generates an idempotency key for that logical payment.
3. The driver accidentally scans the ticket again.
4. The system checks the idempotency key.
5. If the payment has already been processed, the system returns the stored result instead of charging the driver again.

Therefore, idempotency prevents duplicate payments when the same payment request is repeated.

## A(b) How can new request IDs cause duplicate payments?

If every scan generates a new payment request ID, the payment gateway may treat each request as a completely new transaction.

For example:

1. The driver scans the ticket and initiates a ₹100 payment.
2. The bank processes the payment, but its response is delayed.
3. The application reports a timeout.
4. The driver scans the ticket again.
5. The application generates a new request ID.
6. The bank may process the new request as another ₹100 payment.

This can result in duplicate debits.

The solution is to use the same idempotency key for every retry of the same logical payment. A genuinely new parking payment should use a new key.

## A(c) Load-Bearing Condition

The important condition is to check whether the idempotency key has already been processed before creating a new payment.

If the key already exists, the system should return the previously stored payment result.

If this condition is removed, repeated requests may create multiple transactions and cause duplicate debits.

In a production system, the check and recording of the payment must be atomic. A database unique constraint or payment provider's idempotency support can help prevent simultaneous duplicate processing.

---

# B. Failure Taxonomy and Result Types

## B(a) Three Types of Failures

| Failure type | Meaning | WayPoint example |
|---|---|---|
| S1: Business Failure | A valid operation cannot be completed because a business rule is not satisfied. | Insufficient wallet balance. |
| S2: Programmer Error | Invalid input or incorrect program usage. | Null or invalid ticket ID. |
| S3: Infrastructure Failure | An external service or network is unavailable or unresponsive. | UPI gateway timeout. |

**Explanation:**

- Business failures are expected situations and should be handled gracefully.
- Programmer errors indicate invalid inputs or incorrect program usage.
- Infrastructure failures are caused by external systems, networks, or services.

## B(b) Sealed Interface for Payment Failures

A sealed interface named `PaymentFailure` can represent the expected payment failures.

It permits two specific failure types:

1. `InsufficientBalance`: Represents insufficient wallet balance.
2. `UpiUnavailable`: Represents UPI service unavailability.

A null or empty ticket ID should not be represented as a payment failure. It should throw an `IllegalArgumentException` because it is invalid input.

This approach makes failure handling more structured and predictable.

## B(c) Exponential Backoff with Jitter

Exponential backoff is a retry strategy in which the maximum waiting time increases after every failed attempt.

Jitter adds a random delay so that multiple clients do not retry simultaneously.

The full-jitter formula is:

\[
Delay = Random(0,\min(C,B \times 2^n))
\]

Where:

- `B` = Base delay.
- `C` = Maximum delay.
- `n` = Retry attempt number, starting from zero.
- `Random` = A random value between zero and the calculated upper limit.

**Example:**

Assume:

- Base delay = 100 milliseconds.
- Maximum delay = 800 milliseconds.

| Retry attempt | Maximum possible delay |
|---|---:|
| 1 | 100 ms |
| 2 | 200 ms |
| 3 | 400 ms |
| 4 | 800 ms |

Jitter prevents all clients from retrying at exactly the same time, reducing pressure on the payment gateway.

## B(d) settleExit Method Behaviour

The `settleExit()` method handles parking exit payments.

Its expected behaviour is:

1. Check whether the ticket ID is null or empty.
2. If the ticket ID is invalid, throw `IllegalArgumentException`.
3. Check whether the wallet balance is sufficient.
4. If the balance is insufficient, return a `Failure` containing `InsufficientBalance`.
5. Generate one idempotency key for the logical payment.
6. Attempt the UPI payment up to three times.
7. Use the same idempotency key for all attempts.
8. Apply exponential backoff with jitter between retry attempts.
9. If payment succeeds, return `Success`.
10. If the UPI service remains unavailable after the allowed attempts, return `Failure` containing `UpiUnavailable`.

The same idempotency key is important because every retry belongs to the same logical payment.

**Important production consideration:** A timeout does not prove that the payment failed. An ambiguous timeout should be reconciled with the payment provider before another charge is attempted. Retries should be limited to transient failures, and the payment provider should support idempotency.

## B(e) Result Types

| Situation | Expected handling |
|---|---|
| Insufficient wallet balance | Return `Failure` with `InsufficientBalance`. |
| Null or empty ticket ID | Throw `IllegalArgumentException`. |
| UPI unavailable after retries | Return `Failure` with `UpiUnavailable`. |
| Successful payment | Return `Success`. |

The `Result` type separates successful operations from expected business or infrastructure failures. Invalid input is handled separately as an exception.

---

# C. Timeout Ambiguity and Circuit Breakers

## C(a) Why is a timeout not proof of payment failure?

A timeout only means that the application did not receive a response within the expected time. It does not necessarily mean that the bank failed to process the payment.

For example:

1. The driver initiates a ₹100 UPI payment.
2. The bank successfully deducts ₹100.
3. The bank's response is delayed because of network problems.
4. WayPoint receives a timeout.
5. The application incorrectly assumes that the payment failed.

If the driver retries using a new payment request, another debit may occur.

**Correct approach:**

- Mark the payment as `PENDING` or `UNKNOWN`.
- Do not immediately create a new payment.
- Query the payment provider using the original transaction reference or idempotency key.
- Update the payment status after confirming the actual result.

## C(b) Circuit Breaker State Transitions

A Circuit Breaker protects the application from repeatedly calling an unavailable external service.

WayPoint uses three states:

### 1. CLOSED

- Normal operation.
- Requests are allowed.
- Failures are counted.
- After three consecutive timeouts, the breaker moves to OPEN.

### 2. OPEN

- Requests to the UPI gateway are blocked.
- The system fails fast instead of waiting for a response from the unavailable service.
- After 10 seconds, the breaker moves to HALF_OPEN.

### 3. HALF_OPEN

- One test request is allowed to check whether the UPI service has recovered.
- If the request succeeds, the breaker moves to CLOSED.
- If the request fails, the breaker moves back to OPEN.

### Circuit Breaker State Diagram

```text
                 3 consecutive timeouts
        +------------------------------------+
        |                                    v
   +---------+                          +---------+
   | CLOSED  |                          |  OPEN   |
   +---------+                          +---------+
        ^                                    |
        |                                    | After 10 seconds
        |                                    v
        |                               +-----------+
        +------ Test request succeeds --| HALF_OPEN |
                                        +-----------+
                                             |
                                             |
                                  Test request fails
                                             |
                                             +------> OPEN
```

## C(c) How does a Circuit Breaker protect threads?

When the UPI gateway becomes unavailable, requests may remain waiting for a response.

If too many threads wait for the unavailable gateway, application resources can become exhausted.

A Circuit Breaker prevents this by blocking requests immediately when the circuit is OPEN. This is called **fail-fast behaviour**.

It helps to:

- Prevent unnecessary waiting.
- Reduce thread exhaustion.
- Reduce pressure on the payment gateway.
- Improve application stability.
- Give the external service time to recover.

---

# D. Graceful Degradation and Payment Reconciliation

## D(a) Graceful Degradation: Exit Now, Pay Later

Graceful degradation means that the application continues providing essential services even when one of its components is unavailable.

If the UPI gateway is down, WayPoint can provide an **Exit Now, Pay Later** option.

Instead of completely blocking the driver, the system can temporarily authorize the exit while recording the payment as pending. This option should be allowed only under defined risk and eligibility rules.

The system should persist the following information:

| Information | Purpose |
|---|---|
| Ticket ID | Identifies the parking ticket. |
| Vehicle number | Identifies the vehicle. |
| Driver or customer ID | Identifies the user. |
| Entry time | Records when the vehicle entered. |
| Exit time | Records when the vehicle exited. |
| Parking fee | Stores the amount due. |
| Idempotency key | Prevents duplicate payment processing. |
| Payment status | Tracks pending, successful, or failed payment. |
| UPI transaction reference | Helps reconcile the payment. |
| Exit authorization | Records whether the vehicle was allowed to exit. |

## D(b) Limiting Financial Risk

Allowing drivers to exit without immediate payment creates financial risk.

WayPoint should apply the following controls:

1. Set a maximum unpaid amount per vehicle or customer.
2. Limit the number of pending payments.
3. Monitor the total value of pending payments.
4. Apply risk-based eligibility rules before allowing deferred payment.
5. Maintain logs of all pending transactions.
6. Alert administrators when pending payments exceed defined limits.
7. Maintain an exception-handling process for unresolved payments.

These controls help reduce financial losses while maintaining a smooth parking experience.

## D(c) Payment Reconciliation

Payment reconciliation means comparing the application's payment records with the actual payment status provided by the bank or payment gateway.

When the UPI gateway becomes available again, WayPoint should reconcile pending payments.

The process is:

1. Retrieve all pending or unknown payment records.
2. Check the original transaction using its transaction reference or idempotency key.
3. If the payment was successful, mark it as `SUCCESS`. Do not charge the driver again.
4. If the payment definitely failed, retry using the same idempotency key, where supported.
5. If the result is still unknown, keep the payment as `PENDING` and check again later.
6. Update the database and maintain an audit record.

**Important:** The system must not create a new payment request simply because the original request timed out. The original transaction must be checked first.

This prevents duplicate debits and ensures that payment records remain consistent.

---

# Conclusion

The WayPoint case study demonstrates how reliable payment systems handle failures and uncertain outcomes.

The important concepts are:

- **Idempotency:** Prevents duplicate payments.
- **Failure Taxonomy:** Separates business, programmer, and infrastructure failures.
- **Result Types:** Represent successful operations and expected failures.
- **Exponential Backoff with Jitter:** Controls retry behaviour.
- **Timeout Ambiguity:** Recognizes that a timeout does not prove payment failure.
- **Circuit Breaker:** Protects application resources during service outages.
- **Graceful Degradation:** Allows essential services to continue during failures.
- **Payment Reconciliation:** Confirms the actual payment outcome after recovery.

Together, these techniques make WayPoint more reliable, fault-tolerant, and safe for financial transactions.

---

## Java Implementation Files

The Java implementation is maintained separately from this README.

- `Main.java` – Program execution and testing.
- `PaymentFailure.java` – Payment failure types.
- `Result.java` – Success and failure result types.
- `PaymentService.java` – Payment processing and retry logic.
- `CircuitBreaker.java` – Circuit Breaker implementation.
