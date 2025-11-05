package behavioral.chains;

public class ShoppingCart {
    private final DiscountHandler discountChain;
    
    public ShoppingCart() {
        QuantityDiscount quantity = new QuantityDiscount();
        VipDiscount vip = new VipDiscount();
        SeasonalDiscount seasonal = new SeasonalDiscount();
        
        quantity.setNext(vip);
        vip.setNext(seasonal);
        
        this.discountChain = quantity;
    }
    
    public void checkout(double price, String customerType, int quantity) {
        System.out.println("Preço original: R$ " + price);
        double finalPrice = discountChain.applyDiscount(price, customerType, quantity);
        System.out.println("Preço final: R$ " + String.format("%.2f", finalPrice));
        System.out.println("Economia: R$ " + String.format("%.2f", price - finalPrice));
        System.out.println("---");
    }
}