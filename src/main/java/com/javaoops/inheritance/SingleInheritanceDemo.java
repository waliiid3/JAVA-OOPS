package com.javaoops.inheritance;

/*
 * INHERITANCE
 *
 * Inheritance lets a child class reuse and extend a parent class.
 * Java uses extends for class inheritance.
 *
 * Single inheritance: one child class extends one parent class.
 */
class Person {
    String name;

    Person(String name) {
        this.name = name;
    }

    void introduce() {
        System.out.println("My name is " + name);
    }
}

class Student extends Person {
    int studentId;

    Student(String name, int studentId) {
        super(name);
        this.studentId = studentId;
    }

    void study() {
        System.out.println(name + " is studying.");
    }
}

public class SingleInheritanceDemo {
    public static void main(String[] args) {
        Student student = new Student("Nadia", 101);
        student.introduce();
        student.study();
    }
}
