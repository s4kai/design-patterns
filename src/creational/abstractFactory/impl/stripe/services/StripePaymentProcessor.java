package creational.abstractFactory.impl.stripe.services;

import creational.abstractFactory.interfaces.PaymentProcessor;

public class StripePaymentProcessor implements PaymentProcessor {
    public void processPayment(double amount) {
        System.out.println("Processing Stripe payment of $" + amount);
    }
}