# CO4 Case Study 2: LedgerPay Payment Switch

**Topics:** Idempotency, Retry Budget, Exponential Backoff, Retry Amplification, Circuit Breaker and Chaos Testing.

## Project files

- `Main.java` - Runs the demonstration.
- `RetryBudget.java` - Implements the thread-safe retry budget using `AtomicInteger`.
- `ChargeOperation.java` - Defines the bank charge operation.
- `LedgerPayService.java` - Implements idempotency-key handling, business-key uniqueness, retry logic and payment reconciliation.
- `PaymentRecord.java` - Stores payment details, state and version; demonstrates optimistic concurrency and a state-machine guard.
- `PaymentState.java` - Defines payment states.
- `CircuitBreaker.java` - Implements CLOSED, OPEN and HALF_OPEN states.
- `ChaosTest.java` - Provides repeatable fault selection and latency acceptance calculation.

## Requirements

- Java JDK 17 or later.
- VS Code with the Java Extension Pack, or any Java IDE.

## Run in VS Code

1. Extract the project folder.
2. Open `CO4_CaseStudy2_LedgerPay` in VS Code.
3. Open `Main.java`.
4. Click **Run** above the `main` method.

Alternatively, open the VS Code terminal in this folder and run:

```powershell
javac *.java
java Main
```

## Important implementation details

### A. Idempotency protections

1. **Idempotency key:** `paymentsByIdempotencyKey` returns the existing payment for a repeated key.
2. **Unique business key:** `putIfAbsent` ensures only one in-memory payment record is created for a business transaction. A production implementation must enforce this with a database `UNIQUE` constraint.
3. **Optimistic concurrency:** `PaymentRecord.updateState` updates only when the expected version matches the current version.
4. **State-machine guard:** A payment already in `CHARGED` state cannot be charged again.

### B. Retry budget

- Starts with 100 tokens.
- A retry is allowed when the current balance is at least 20.
- Each retry consumes 5 tokens.
- A successful payment adds one token, up to 100.
- The original attempt does not consume a token.
- Starting from 100 tokens, 17 additional retries are allowed: the last allowed retry consumes 5 tokens from 20, leaving 15.

`AtomicInteger.compareAndSet` makes token consumption safe when multiple threads compete for the budget.

### C. Retry policy

- Maximum four total attempts.
- Retries only `IOException`.
- Reuses the same idempotency key on every attempt.
- Checks the retry budget before every retry.
- Uses full jitter: `random(0, min(2000, 100 * 2^(retry number - 1)))` milliseconds.
- Records a successful payment and replenishes one token after success.

The sample uses an in-memory bank operation. In a real payment system, the bank/acquirer must also support idempotency or provide a reliable transaction lookup. A timeout can mean that the bank charged the customer but the response was lost.

### D. Retry amplification calculation

Each layer makes one original attempt and three retries, so each layer can make four attempts.

- LedgerCore calls: `200 * 4 = 800`.
- AcquirerBank calls: `200 * 4 * 4 * 4 = 12,800`.
- Amplification: `12,800 / 200 = 64x`.

When only the API Gateway retries and the retry budget starts at 100 tokens, 17 additional retries are allowed. Total calls reaching LedgerCore are `200 + 17 = 217`, assuming each allowed retry is used.

### E. Chaos acceptance test plan

Use a fault-injection proxy or bank simulator to apply a repeatable schedule:

- 10% HTTP 503 responses.
- 10% responses delayed by more than two seconds.
- 10% TCP connection resets.
- 70% requests without an injected fault.

Use a fixed seed or predetermined request-ID schedule to make runs repeatable. Record the actual injected fault counts and verify that they match the test configuration.

Verify duplicate-charge safety by comparing unique business payment references, idempotency keys and successful bank transaction references. The required duplicate successful charge count is zero.

Identify `PENDING` and `UNKNOWN` payments and reconcile them asynchronously against the bank's transaction API or settlement report. Do not assume a timeout means the bank did not charge the customer.

Measure successful no-fault request latency under the same workload before and after the change:

`Latency increase (%) = ((new latency - baseline latency) / baseline latency) * 100`

The latency requirement passes only when the increase is strictly below 5%. Also record p95 and p99 latency.

### PASS conditions

- All three fault types are injected at the configured 10% rates.
- Zero duplicate successful charges.
- Happy-path latency increase is less than 5%.
- Retry attempts never exceed four total attempts per payment.
- No retry is made when the retry budget has fewer than 20 tokens.
- Pending and unknown payments are tracked and reconciled.
- The circuit breaker blocks bank calls while OPEN and permits a controlled HALF_OPEN probe after 10 seconds.

### FAIL conditions

The test fails if any duplicate successful charge occurs, happy-path latency increases by 5% or more, retry limits are violated, the retry budget is bypassed, the circuit breaker continues sending bank calls while OPEN, or a payment is silently lost or incorrectly finalized.

## Important production note

This is an educational, runnable Java simulation. The maps are in-memory and are not a substitute for durable database transactions. For production, enforce business-key uniqueness with a database `UNIQUE` constraint, persist idempotency records and payment states transactionally, and reconcile uncertain bank outcomes asynchronously. A local circuit breaker and client-side idempotency alone cannot guarantee exactly-once charging at an external bank.
