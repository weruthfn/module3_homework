public class PriceCalculator {
    public double calculateTotalPrice(Order order) {
        return order.getQuantity() * order.getPrice() * 0.9;
    }
    public double calculateTotalPriceWithTax(Order order, double taxRate) {
        double basePrice = order.getQuantity() * order.getPrice();
        return basePrice * 0.9 * (1 + taxRate);
    }
}
