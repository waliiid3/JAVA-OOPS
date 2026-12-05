package com.javaoops.inheritance;

/*
 * MULTILEVEL INHERITANCE
 *
 * A class inherits from a child class, creating a chain:
 * LivingThing -> Animal -> Dog.
 */
class LivingThing {
    void breathe() {
        System.out.println("Breathing...");
    }
}

class AnimalType extends LivingThing {
    void eat() {
        System.out.println("Eating...");
    }
}

class Dog extends AnimalType {
    void bark() {
        System.out.println("Woof!");
    }
}

public class MultilevelInheritanceDemo {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.breathe();
        dog.eat();
        dog.bark();
    }
}
