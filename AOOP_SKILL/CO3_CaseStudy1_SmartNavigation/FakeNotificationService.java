public class FakeNotificationService implements NotificationService {

    private String lastMessage;

    @Override
    public void sendNotification(String message) {
        lastMessage = message;
        System.out.println("Fake notification: " + message);
    }

    public String getLastMessage() {
        return lastMessage;
    }
}