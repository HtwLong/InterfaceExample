package org.example;

import org.example.payment.CreditCard;
import org.example.payment.PayPal;

public class Main {
    public static void main(String[] args) {
        // 1. Create our specific payment objects
        CreditCard myVisa = new CreditCard();
        PayPal myPayPalAccount = new PayPal();

        // 2. Create the store, defaulting to credit card
        Store onlineStore = new Store(myVisa, myPayPalAccount, "CREDIT");

        System.out.println("--- Customer 1 buys a shirt ---");
        onlineStore.checkout(25.50);

        System.out.println("\n--- Customer 1 returns the shirt ---");
        onlineStore.processRefund(25.50);

        System.out.println("\n--- Customer 2 wants to use PayPal ---");
        onlineStore.setActiveMethod("PAYPAL");
        onlineStore.checkout(100.00);
    }
}