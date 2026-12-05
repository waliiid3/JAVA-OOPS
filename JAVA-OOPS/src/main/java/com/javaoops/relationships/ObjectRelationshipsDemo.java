package com.javaoops.relationships;

/*
 * OBJECT RELATIONSHIPS
 *
 * Association: two objects know about or use each other.
 * Aggregation: a weak "has-a" relationship; the contained object can live
 *              independently of the container.
 * Composition: a strong "has-a" relationship; the owner creates and manages
 *              a part as part of its own lifecycle.
 *
 * These are design concepts, not special Java keywords.
 */
class Teacher {
    String name;

    Teacher(String name) {
        this.name = name;
    }
}

class Department {
    String name;
    Teacher head; // aggregation: Teacher can exist without Department

    Department(String name, Teacher head) {
        this.name = name;
        this.head = head;
    }
}

class Engine {
    void start() {
        System.out.println("Engine started.");
    }
}

class CarWithEngine {
    private final Engine engine = new Engine(); // composition

    void startCar() {
        engine.start();
        System.out.println("Car is ready.");
    }
}

public class ObjectRelationshipsDemo {
    public static void main(String[] args) {
        Teacher teacher = new Teacher("Mr. Karim");
        Department department = new Department("CSE", teacher);
        System.out.println(department.name + " head: " + department.head.name);

        CarWithEngine car = new CarWithEngine();
        car.startCar();
    }
}
