// your code goes here
public class Q1_HospitalAntiPatterns {
    static class HospitalManagement {
        void registerPatient() { System.out.println("Patient registered"); }
        void repairEquipment() { System.out.println("Equipment repair scheduled"); }
        void sendAlert() { System.out.println("Emergency alert sent"); }
        void createBill() { System.out.println("Bill generated"); }
    }
    static class Patient {
        String name; Patient(String n) { name=n; }
        void admit() { System.out.println(name + " admitted"); }
    }
    public static void main(String[] args) {
        HospitalManagement h = new HospitalManagement();
        h.registerPatient(); h.repairEquipment(); h.sendAlert(); h.createBill();
        new Patient("Ravi").admit();
        System.out.println("God Class: too many responsibilities. Anaemic Model: data without behaviour. Pattern-itis: unnecessary patterns.");
    }
}
