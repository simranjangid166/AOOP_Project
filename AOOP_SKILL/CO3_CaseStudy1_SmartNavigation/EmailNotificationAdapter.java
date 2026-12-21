public class EmailNotificationAdapter implements NotificationService {

    @Override
    public void sendNotification(String message) {
        System.out.println("Email notification: " + message);
    }
}