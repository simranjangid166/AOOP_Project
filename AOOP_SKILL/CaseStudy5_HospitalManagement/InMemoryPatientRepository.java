import java.util.*;

public class InMemoryPatientRepository implements PatientRepository {
    private Map<Integer, Patient> patients = new HashMap<>();

    public void save(Patient patient) {
        patients.put(patient.getId(), patient);
    }

    public Patient findById(int id) {
        return patients.get(id);
    }
}