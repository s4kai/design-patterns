package creational.abstractFactory.impl.paypal.services;

import creational.abstractFactory.interfaces.PaymentProcessor;

public class PayPalPaymentProcessor implements PaymentProcessor {
    public void processPayment(double amount) {
        System.out.println("Processing PayPal payment of $" + amount);
    }
}
