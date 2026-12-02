public interface PatientRepository {
    void save(Patient patient);
    Patient findById(int id);
}