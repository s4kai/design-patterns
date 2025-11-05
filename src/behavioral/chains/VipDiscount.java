package behavioral.chains;

public class VipDiscount extends DiscountHandler {
    @Override
    public double applyDiscount(double price, String customerType, int quantity) {
        if ("VIP".equals(customerType)) {
            System.out.println("Aplicando desconto VIP: 20%");
            price *= 0.80;
        }
        return next != null ? next.applyDiscount(price, customerType, quantity) : price;
    }
}