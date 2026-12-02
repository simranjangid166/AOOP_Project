public class PatientNotifier implements AppointmentObserver {
    public void update(String message) {
        System.out.println("Patient Notification: " + message);
    }
}