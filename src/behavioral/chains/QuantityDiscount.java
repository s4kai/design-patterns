package behavioral.chains;

public class QuantityDiscount extends DiscountHandler {
    @Override
    public double applyDiscount(double price, String customerType, int quantity) {
        if (quantity >= 10) {
            System.out.println("Aplicando desconto por quantidade: 15%");
            price *= 0.85;
        }
        return next != null ? next.applyDiscount(price, customerType, quantity) : price;
    }
}