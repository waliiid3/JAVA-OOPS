package com.javaoops.abstraction;

/*
 * ABSTRACT CLASS VS INTERFACE
 *
 * Use an abstract class when related classes share state or common code.
 * Use an interface when different classes should follow the same contract.
 *
 * A class can extend only one class, but can implement multiple interfaces.
 */
abstract class EmployeeRole {
    String name;

    EmployeeRole(String name) {
        this.name = name;
    }

    abstract void work();
}

interface Payable {
    double calculatePay();
}

class Developer extends EmployeeRole implements Payable {
    Developer(String name) {
        super(name);
    }

    @Override
    void work() {
        System.out.println(name + " writes code.");
    }

    @Override
    public double calculatePay() {
        return 50000;
    }
}

public class AbstractClassVsInterfaceDemo {
    public static void main(String[] args) {
        Developer developer = new Developer("Samira");
        developer.work();
        System.out.println("Pay: " + developer.calculatePay());
    }
}
