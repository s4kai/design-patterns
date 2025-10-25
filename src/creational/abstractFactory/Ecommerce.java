package creational.abstractFactory;

import creational.abstractFactory.interfaces.PaymentGatewayFactory;
import creational.abstractFactory.interfaces.PaymentProcessor;
import creational.abstractFactory.interfaces.RefundProcessor;

public class Ecommerce {
    private final PaymentProcessor paymentProcessor;
    private final RefundProcessor refundProcessor;

    public Ecommerce(PaymentGatewayFactory factory) {
        paymentProcessor = factory.createPaymentProcessor();
        refundProcessor = factory.createRefundProcessor();
    }

    public void checkout(double amount) {
        paymentProcessor.processPayment(amount);
    }

    public void refund(double amount) {
        refundProcessor.processRefund(amount);
    }
}
