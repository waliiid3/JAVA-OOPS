package com.javaoops.basics;

/*
 * CLASS AND OBJECT
 *
 * A class is a blueprint that describes what an object will have and do.
 * An object is a real instance created from a class.
 *
 * In this example:
 * - Car is the class.
 * - myCar and anotherCar are two separate objects.
 * - brand and speed are fields (data).
 * - drive() is a method (behavior).
 */
class Car {
    String brand;
    int speed;

    void drive() {
        System.out.println(brand + " is moving at " + speed + " km/h.");
    }
}

public class ClassAndObjectDemo {
    public static void main(String[] args) {
        Car myCar = new Car();
        myCar.brand = "Toyota";
        myCar.speed = 80;

        Car anotherCar = new Car();
        anotherCar.brand = "Honda";
        anotherCar.speed = 60;

        myCar.drive();
        anotherCar.drive();
    }
}
