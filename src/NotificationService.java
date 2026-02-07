// NotificationService.java
import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private List<NotificationSender> notificationSenders = new ArrayList<>();

    public void addNotificationSender(NotificationSender sender) {
        notificationSenders.add(sender);
    }

    public void sendNotification(String message) {
        for (NotificationSender sender : notificationSenders) {
            sender.send(message);
        }
    }
}