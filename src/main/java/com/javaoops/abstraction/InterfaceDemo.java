package com.javaoops.abstraction;

/*
 * INTERFACE
 *
 * An interface defines a contract that implementing classes agree to follow.
 * A class uses implements to implement an interface.
 *
 * Interface methods without a body are public and abstract by default.
 * Interfaces can also contain default and static methods.
 * A class can implement more than one interface.
 */
interface Printable {
    void print();

    default void showReadyMessage() {
        System.out.println("Ready to print.");
    }
}

class Report implements Printable {
    @Override
    public void print() {
        System.out.println("Printing report...");
    }
}

public class InterfaceDemo {
    public static void main(String[] args) {
        Printable printable = new Report();
        printable.showReadyMessage();
        printable.print();
    }
}
