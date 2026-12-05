package com.javaoops.projects.school;

/*
 * MINI PROJECT 3: SCHOOL
 *
 * Concepts used:
 * - Inheritance: Student and Teacher extend Person
 * - Method overriding
 * - Runtime polymorphism: Person references hold different child objects
 * - Encapsulation through private fields
 */
class Person {
    private final String name;

    Person(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void showRole() {
        System.out.println(name + " is a person.");
    }
}

class Student extends Person {
    private final String studentId;

    Student(String name, String studentId) {
        super(name);
        this.studentId = studentId;
    }

    @Override
    public void showRole() {
        System.out.println(getName() + " is a student. ID: " + studentId);
    }
}

class Teacher extends Person {
    private final String subject;

    Teacher(String name, String subject) {
        super(name);
        this.subject = subject;
    }

    @Override
    public void showRole() {
        System.out.println(getName() + " teaches " + subject + ".");
    }
}

public class SchoolApp {
    public static void main(String[] args) {
        Person[] people = {
                new Student("Saba", "S-101"),
                new Teacher("Mr. Hasan", "Java"),
                new Student("Rafi", "S-102")
        };

        for (Person person : people) {
            person.showRole();
        }
    }
}
