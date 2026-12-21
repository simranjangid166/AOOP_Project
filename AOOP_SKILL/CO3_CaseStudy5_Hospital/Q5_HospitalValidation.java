// your code goes here
public class Q5_HospitalValidation {
    interface EquipmentRepository { String find(String id); }
    static class FakeRepository implements EquipmentRepository {
        public String find(String id) { return "Equipment " + id; }
    }
    static class MaintenanceService {
        EquipmentRepository repository;
        MaintenanceService(EquipmentRepository r) { repository=r; }
        void inspect(String id) { System.out.println("Inspecting " + repository.find(id)); }
    }
    public static void main(String[] args) {
        MaintenanceService service = new MaintenanceService(new FakeRepository());
        service.inspect("EQ-10");
        System.out.println("Validation: low coupling, high cohesion, inward dependencies, easy testing, small change blast radius.");
        System.out.println("YAGNI: do not add a design pattern until a real requirement needs it.");
    }
}
