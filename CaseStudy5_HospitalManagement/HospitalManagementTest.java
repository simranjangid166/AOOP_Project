public class HospitalManagementTest {
    public static void main(String[] args) {

        System.out.println("=== HOSPITAL MANAGEMENT SYSTEM ===");

        // Patient registration
        PatientRepository repository = new InMemoryPatientRepository();
        PatientService patientService = new PatientService(repository);

        Patient patient = new Patient(101, "Rahul", 25);
        patientService.registerPatient(patient);
        patientService.showPatient(101);

        // Billing Strategy
        System.out.println("\n=== BILLING ===");
        BillingService billing = new BillingService();

        billing.generateBill(new CashPayment(), 5000);
        billing.generateBill(new InsurancePayment(), 5000);

        // Factory Pattern
        System.out.println("\n=== DIAGNOSTIC SERVICES ===");
        DiagnosticService lab =
            HospitalServiceFactory.getService("lab");
        DiagnosticService radiology =
            HospitalServiceFactory.getService("radiology");

        lab.performTest();
        radiology.performTest();

        // Observer Pattern
        System.out.println("\n=== APPOINTMENT NOTIFICATION ===");
        AppointmentObserver observer = new PatientNotifier();
        observer.update("Your appointment is confirmed.");

        System.out.println("\nHospital Management System completed.");
    }
}