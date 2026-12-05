package com.javaoops.polymorphism;

/*
 * METHOD OVERLOADING
 *
 * Same method name, different parameter lists.
 * The compiler chooses which method to call using the arguments.
 * This is compile-time (static) polymorphism.
 *
 * Changing only the return type is not enough to overload a method.
 */
class Calculator {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }
}

public class MethodOverloadingDemo {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        System.out.println(calculator.add(2, 3));
        System.out.println(calculator.add(2, 3, 4));
        System.out.println(calculator.add(2.5, 3.5));
    }
}
