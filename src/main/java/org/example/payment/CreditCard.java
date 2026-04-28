package org.example.payment;

public class CreditCard {

    public boolean charge(double amount) {
        System.out.println("Processing credit card...");
        System.out.println("Successfully charged: $" + amount);
        return true;
    }

    public boolean refundToCard(double amount) {
        System.out.println("Connecting to bank...");
        System.out.println("Successfully refunded to card: $" + amount);
        return true;
    }
}