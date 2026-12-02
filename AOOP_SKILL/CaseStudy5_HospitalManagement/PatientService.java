public class PatientService {
    private PatientRepository repository;

    public PatientService(PatientRepository repository) {
        this.repository = repository;
    }

    public void registerPatient(Patient patient) {
        repository.save(patient);
        System.out.println("Patient registered successfully.");
    }

    public void showPatient(int id) {
        Patient patient = repository.findById(id);

        if (patient != null) {
            patient.display();
        } else {
            System.out.println("Patient not found.");
        }
    }
}