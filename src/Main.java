import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Демонстрация принципов SOLID ===\n");
        System.out.println("1. Принцип единственной ответственности (SRP):");
        Order order = new Order("Ноутбук", 2, 50000);
        PriceCalculator calculator = new PriceCalculator();
        PaymentProcessor processor = new PaymentProcessor();
        EmailNotificationService emailService = new EmailNotificationService();
        double totalPrice = calculator.calculateTotalPrice(order);
        System.out.println("Total price: " + totalPrice);
        processor.processPayment("Credit Card", totalPrice);
        emailService.sendConfirmationEmail("client@example.com", order);
        System.out.println();
        System.out.println("2. Принцип открытости/закрытости (OCP):");
        Employee employee = new Employee("Иван Иванов", 100000);
        SalaryCalculator salaryCalculator = new PermanentEmployeeSalaryCalculator();
        double salary = salaryCalculator.calculateSalary(employee);
        System.out.println("Permanent employee salary: " + salary);
        System.out.println("\n3. Принцип разделения интерфейсов (ISP):");
        AllInOnePrinter printer = new AllInOnePrinter();
        printer.print("Документ для печати");
        printer.scan("Документ для сканирования");
        System.out.println("\n4. Принцип инверсии зависимостей (DIP):");
        NotificationService notificationService = new NotificationService();
        notificationService.addNotificationSender(new EmailSender());
        notificationService.addNotificationSender(new NotificationSender() {
            @Override
            public void send(String message) {
                System.out.println("SMS sent (анонимный класс): " + message);
            }
        });
        notificationService.sendNotification("Ваш заказ готов!");
    }
}