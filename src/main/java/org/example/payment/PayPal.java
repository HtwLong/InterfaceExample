package org.example.payment;

public class PayPal {

    public boolean sendMoney(double amount) {
        System.out.println("Redirecting to PayPal servers...");
        System.out.println("Successfully transferred: $" + amount);
        return true;
    }

    public boolean returnMoney(double amount) {
        System.out.println("Reversing PayPal transaction...");
        System.out.println("Successfully returned funds: $" + amount);
        return true;
    }

}