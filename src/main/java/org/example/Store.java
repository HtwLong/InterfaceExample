package org.example;

import org.example.payment.CreditCard;
import org.example.payment.PayPal;

public class Store {
    // The store is forced to know about EVERY payment type
    private CreditCard creditCard;
    private PayPal payPal;
    private String activeMethod;

    public Store(CreditCard creditCard, PayPal payPal, String activeMethod) {
        this.creditCard = creditCard;
        this.payPal = payPal;
        this.activeMethod = activeMethod;
    }

    // A method to let the user switch payment methods
    public void setActiveMethod(String activeMethod) {
        this.activeMethod = activeMethod;
    }

    public void checkout(double amount) {
        if (activeMethod.equals("CREDIT")) {
            creditCard.charge(amount);
        } else if (activeMethod.equals("PAYPAL")) {
            payPal.sendMoney(amount);
        } else {
            System.out.println("Error: Unknown payment method.");
        }
    }

    public void processRefund(double amount) {
        if (activeMethod.equals("CREDIT")) {
            creditCard.refundToCard(amount);
        } else if (activeMethod.equals("PAYPAL")) {
            payPal.returnMoney(amount);
        } else {
            System.out.println("Error: Unknown payment method.");
        }
    }
}