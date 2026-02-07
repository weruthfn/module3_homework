public class EmailNotificationService {
    public void sendConfirmationEmail(String email, Order order) {
        System.out.println("Confirmation email sent to: " + email +
                " for order: " + order.getProductName());
    }
}