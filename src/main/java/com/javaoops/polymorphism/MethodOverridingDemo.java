package com.javaoops.polymorphism;

/*
 * METHOD OVERRIDING
 *
 * A child class provides its own version of an inherited method.
 * The method signature must match (or use a valid covariant return type).
 * Use @Override so the compiler can check your intention.
 */
class Shape {
    void draw() {
        System.out.println("Drawing a shape.");
    }
}

class Circle extends Shape {
    @Override
    void draw() {
        System.out.println("Drawing a circle.");
    }
}

public class MethodOverridingDemo {
    public static void main(String[] args) {
        Shape shape = new Circle();
        shape.draw(); // Circle's version runs
    }
}
