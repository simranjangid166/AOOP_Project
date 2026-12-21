// your code goes here
import java.util.*;
public class Q3_HospitalPatterns {
    interface Facility { void show(); }
    static class Room implements Facility { String name; Room(String n) { name=n; } public void show() { System.out.println("Room: " + name); } }
    static class Ward implements Facility {
        List<Facility> items = new ArrayList<>();
        void add(Facility f) { items.add(f); }
        public void show() { for (Facility f : items) f.show(); }
    }
    interface DiagnosticGateway { void test(); }
    static class ExternalLab { void runTest() { System.out.println("External lab test completed"); } }
    static class LabAdapter implements DiagnosticGateway {
        ExternalLab lab = new ExternalLab();
        public void test() { lab.runTest(); }
    }
    static class LoggingGateway implements DiagnosticGateway {
        DiagnosticGateway next; LoggingGateway(DiagnosticGateway n) { next=n; }
        public void test() { System.out.println("Diagnostic log"); next.test(); }
    }
    public static void main(String[] args) {
        Ward ward = new Ward(); ward.add(new Room("101")); ward.add(new Room("102")); ward.show();
        DiagnosticGateway g = new LoggingGateway(new LabAdapter()); g.test();
    }
}
