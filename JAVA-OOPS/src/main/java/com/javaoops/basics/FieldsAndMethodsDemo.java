package com.javaoops.basics;

/*
 * FIELDS AND METHODS
 *
 * Fields store an object's information.
 * Methods describe what an object can do.
 * Each Student object has its own name and marks.
 */
class Learner {
    String name;
    double marks;

    void introduce() {
        System.out.println("I am " + name + ".");
    }

    boolean hasPassed() {
        return marks >= 40;
    }
}

public class FieldsAndMethodsDemo {
    public static void main(String[] args) {
        Learner learner = new Learner();
        learner.name = "Amina";
        learner.marks = 82.5;

        learner.introduce();
        System.out.println("Passed: " + learner.hasPassed());
    }
}
