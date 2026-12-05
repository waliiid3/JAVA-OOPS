package com.javaoops.keywords;

/*
 * super KEYWORD
 *
 * super refers to the parent-class part of the current object.
 * It can call a parent constructor, method, or field.
 */
class Animal {
    String sound = "Some sound";

    Animal(String name) {
        System.out.println("Animal created: " + name);
    }

    void makeSound() {
        System.out.println("Animal makes a sound.");
    }
}

class Cat extends Animal {
    String sound = "Meow";

    Cat() {
        super("Cat"); // call the parent constructor
    }

    void showSounds() {
        System.out.println("Child field: " + this.sound);
        System.out.println("Parent field: " + super.sound);
        super.makeSound();
    }
}

public class SuperKeywordDemo {
    public static void main(String[] args) {
        new Cat().showSounds();
    }
}
