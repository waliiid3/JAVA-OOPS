package com.javaoops.inheritance;

/*
 * HIERARCHICAL INHERITANCE
 *
 * Multiple child classes extend the same parent class.
 * Here, Dog and Bird both extend AnimalBase.
 */
class AnimalBase {
    void eat() {
        System.out.println("This animal eats.");
    }
}

class DogChild extends AnimalBase {
    void bark() {
        System.out.println("Dog barks.");
    }
}

class BirdChild extends AnimalBase {
    void fly() {
        System.out.println("Bird flies.");
    }
}

public class HierarchicalInheritanceDemo {
    public static void main(String[] args) {
        DogChild dog = new DogChild();
        BirdChild bird = new BirdChild();
        dog.eat();
        dog.bark();
        bird.eat();
        bird.fly();
    }
}
