package creational.abstractFactory;

import creational.abstractFactory.impl.paypal.PayPalGatewayFactory;
import creational.abstractFactory.impl.stripe.StripeGatewayFactory;
import creational.abstractFactory.interfaces.PaymentGatewayFactory;

public class Main {
    public static void main(String[] args) {
        PaymentGatewayFactory factory;

        factory = new PayPalGatewayFactory();
        // factory = new StripeGatewayFactory();

        Ecommerce platform = new Ecommerce(factory);

        platform.checkout(100.00);
        platform.refund(25.00);
    }
}
