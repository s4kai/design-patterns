package creational.abstractFactory.impl.stripe.services;

import creational.abstractFactory.interfaces.RefundProcessor;

public class StripeRefundProcessor implements RefundProcessor {
    public void processRefund(double amount) {
        System.out.println("Processing Stripe refund of $" + amount);
    }
}
