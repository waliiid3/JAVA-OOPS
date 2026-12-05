package com.javaoops.polymorphism;

/*
 * UPCASTING AND DOWNCASTING
 *
 * Upcasting: assigning a child object to a parent reference.
 * It is automatic and safe.
 *
 * Downcasting: converting a parent reference back to a child reference.
 * Check with instanceof before casting to avoid ClassCastException.
 */
class Vehicle {
    void move() {
        System.out.println("Vehicle is moving.");
    }
}

class Bike extends Vehicle {
    void balance() {
        System.out.println("Bike needs balance.");
    }
}

public class UpcastingDowncastingDemo {
    public static void main(String[] args) {
        Vehicle vehicle = new Bike(); // upcasting
        vehicle.move();

        if (vehicle instanceof Bike) {
            Bike bike = (Bike) vehicle; // downcasting
            bike.balance();
        }
    }
}
