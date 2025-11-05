package behavioral.chains;

public class SeasonalDiscount extends DiscountHandler {
    @Override
    public double applyDiscount(double price, String customerType, int quantity) {
        System.out.println("Aplicando desconto Black Friday: 10%");
        price *= 0.90;
        return next != null ? next.applyDiscount(price, customerType, quantity) : price;
    }
}