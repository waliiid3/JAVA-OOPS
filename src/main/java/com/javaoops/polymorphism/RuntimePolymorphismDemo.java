package com.javaoops.polymorphism;

/*
 * POLYMORPHISM
 *
 * Polymorphism means "many forms".
 *
 * Compile-time polymorphism: commonly shown through method overloading.
 * Runtime polymorphism: an overridden method is selected at runtime
 * based on the actual object, not just the reference type.
 */
class Payment {
    void pay() {
        System.out.println("Making a payment.");
    }
}

class CardPayment extends Payment {
    @Override
    void pay() {
        System.out.println("Paid using a card.");
    }
}

class MobilePayment extends Payment {
    @Override
    void pay() {
        System.out.println("Paid using mobile banking.");
    }
}

public class RuntimePolymorphismDemo {
    public static void main(String[] args) {
        Payment payment;

        payment = new CardPayment();
        payment.pay();

        payment = new MobilePayment();
        payment.pay();
    }
}
