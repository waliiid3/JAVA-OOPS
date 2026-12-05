package com.javaoops.constructors;

/*
 * CONSTRUCTOR OVERLOADING
 *
 * A class can have multiple constructors with different parameter lists.
 * Java chooses the matching constructor based on the arguments.
 */
class Rectangle {
    int width;
    int height;

    Rectangle() {
        width = 1;
        height = 1;
    }

    Rectangle(int side) {
        width = side;
        height = side;
    }

    Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    int area() {
        return width * height;
    }
}

public class ConstructorOverloadingDemo {
    public static void main(String[] args) {
        System.out.println(new Rectangle().area());
        System.out.println(new Rectangle(5).area());
        System.out.println(new Rectangle(4, 6).area());
    }
}
