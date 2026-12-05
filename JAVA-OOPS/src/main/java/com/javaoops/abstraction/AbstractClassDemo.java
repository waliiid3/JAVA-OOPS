package com.javaoops.abstraction;

/*
 * ABSTRACTION WITH AN ABSTRACT CLASS
 *
 * Abstraction means showing important operations while hiding
 * implementation details.
 *
 * An abstract class cannot be instantiated directly.
 * It can contain abstract methods (no body) and normal methods (with body).
 */
abstract class Appliance {
    abstract void turnOn();

    void plugIn() {
        System.out.println("Appliance is plugged in.");
    }
}

class Fan extends Appliance {
    @Override
    void turnOn() {
        System.out.println("Fan starts spinning.");
    }
}

public class AbstractClassDemo {
    public static void main(String[] args) {
        Appliance appliance = new Fan();
        appliance.plugIn();
        appliance.turnOn();
    }
}
