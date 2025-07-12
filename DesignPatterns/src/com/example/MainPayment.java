package com.example;

public class MainPayment {
    public static void main(String[] args) {
        PaymentContext context = new PaymentContext();

        PaymentStrategy creditCard = new CreditCardPayment("1234-5678-9876-5432");
        context.setPaymentStrategy(creditCard);
        context.pay(100.00);

        System.out.println("------------------");

        PaymentStrategy paypal = new PayPalPayment("user@example.com");
        context.setPaymentStrategy(paypal);
        context.pay(59.99);
    }
}
