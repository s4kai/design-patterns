package creational.abstractFactory.impl.stripe;

import creational.abstractFactory.impl.stripe.services.StripePaymentProcessor;
import creational.abstractFactory.impl.stripe.services.StripeRefundProcessor;
import creational.abstractFactory.interfaces.PaymentGatewayFactory;
import creational.abstractFactory.interfaces.PaymentProcessor;
import creational.abstractFactory.interfaces.RefundProcessor;

public class StripeGatewayFactory implements PaymentGatewayFactory {
    public PaymentProcessor createPaymentProcessor() {
        return new StripePaymentProcessor();
    }

    public RefundProcessor createRefundProcessor() {
        return new StripeRefundProcessor();
    }
}