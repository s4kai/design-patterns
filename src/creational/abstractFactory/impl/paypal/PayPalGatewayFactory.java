package creational.abstractFactory.impl.paypal;

import creational.abstractFactory.impl.paypal.services.PayPalPaymentProcessor;
import creational.abstractFactory.impl.paypal.services.PayPalRefundProcessor;
import creational.abstractFactory.interfaces.PaymentGatewayFactory;
import creational.abstractFactory.interfaces.PaymentProcessor;
import creational.abstractFactory.interfaces.RefundProcessor;

public class PayPalGatewayFactory implements PaymentGatewayFactory {

    public PaymentProcessor createPaymentProcessor() {
        return new PayPalPaymentProcessor();
    }
    public RefundProcessor createRefundProcessor() {
        return new PayPalRefundProcessor();
    }
}