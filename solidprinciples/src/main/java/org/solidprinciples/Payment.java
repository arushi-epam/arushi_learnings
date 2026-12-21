package org.solidprinciples;
/* Practising second principle of SOLID:
 Open/Closed Principle

Here we added functionality without modifying the existing payment classes. We add new behavior through extension rather than repeatedly changing existing code. */

public interface Payment {
    void pay();
}
class UPIPayment implements Payment {
    public void pay() {
        System.out.println("UPI payment");
    }
}
class CardPayment implements Payment {
    public void pay() {
        System.out.println("Card Payment");
    }
}
class PayPalPayment implements Payment {
    public void pay() {
        System.out.println("Paypal Payment");
    }
}