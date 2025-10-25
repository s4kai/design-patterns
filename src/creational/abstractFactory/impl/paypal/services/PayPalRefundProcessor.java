package creational.abstractFactory.impl.paypal.services;

import creational.abstractFactory.interfaces.RefundProcessor;

public class PayPalRefundProcessor implements RefundProcessor {
    public void processRefund(double amount) {
        System.out.println("Processing PayPal refund of $" + amount);
    }
}