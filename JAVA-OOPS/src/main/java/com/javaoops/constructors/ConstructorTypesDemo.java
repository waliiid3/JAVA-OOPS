package com.javaoops.constructors;

/*
 * CONSTRUCTORS
 *
 * A constructor initializes an object.
 * Its name must match the class name and it has no return type.
 *
 * Common forms:
 * 1. Default constructor: supplied by Java only when you write no constructor.
 * 2. No-argument constructor: written by the programmer with no parameters.
 * 3. Parameterized constructor: receives values.
 * 4. Copy-style constructor: a programmer-created constructor that copies
 *    values from another object. Java does not provide it automatically.
 */
class Phone {
    String model;
    int price;

    // No-argument constructor
    Phone() {
        model = "Unknown";
        price = 0;
    }

    // Parameterized constructor
    Phone(String model, int price) {
        this.model = model;
        this.price = price;
    }

    // Copy-style constructor
    Phone(Phone other) {
        this.model = other.model;
        this.price = other.price;
    }

    void showInfo() {
        System.out.println(model + " - " + price);
    }
}

public class ConstructorTypesDemo {
    public static void main(String[] args) {
        Phone first = new Phone();
        Phone second = new Phone("Pixel", 500);
        Phone third = new Phone(second);

        first.showInfo();
        second.showInfo();
        third.showInfo();
    }
}
