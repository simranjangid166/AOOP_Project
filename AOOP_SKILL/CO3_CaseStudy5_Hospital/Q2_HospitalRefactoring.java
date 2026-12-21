// your code goes here
public class Q2_HospitalRefactoring {
    static class PatientService { void register() { System.out.println("Patient registered"); } }
    static class EquipmentService { void maintain() { System.out.println("Equipment maintained"); } }
    static class BillingService { void bill() { System.out.println("Bill created"); } }
    static class NotificationService { void alert() { System.out.println("Alert sent"); } }
    public static void main(String[] args) {
        PatientService p = new PatientService();
        EquipmentService e = new EquipmentService();
        BillingService b = new BillingService();
        NotificationService n = new NotificationService();
        p.register(); e.maintain(); b.bill(); n.alert();
        System.out.println("Five commits: add characterization tests; extract patient service; extract equipment service; extract billing; extract notifications and verify tests.");
    }
}
