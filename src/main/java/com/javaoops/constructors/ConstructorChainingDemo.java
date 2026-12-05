package com.javaoops.constructors;

/*
 * CONSTRUCTOR CHAINING
 *
 * Constructor chaining means calling one constructor from another.
 * this(...) calls another constructor in the same class.
 * super(...) calls a constructor in the parent class.
 *
 * The call to this(...) or super(...) must be the first statement
 * in the constructor.
 */
class Device {
    String brand;
    int warrantyMonths;

    Device() {
        this("Not set", 0);
    }

    Device(String brand) {
        this(brand, 12);
    }

    Device(String brand, int warrantyMonths) {
        this.brand = brand;
        this.warrantyMonths = warrantyMonths;
    }

    void show() {
        System.out.println(brand + ", warranty: " + warrantyMonths + " months");
    }
}

public class ConstructorChainingDemo {
    public static void main(String[] args) {
        new Device().show();
        new Device("Samsung").show();
        new Device("Apple", 24).show();
    }
}
