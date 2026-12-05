package com.javaoops.keywords;

/*
 * static AND final
 *
 * static belongs to the class, not to one particular object.
 * final variable: cannot be assigned again after initialization.
 * final method: cannot be overridden.
 * final class: cannot be extended.
 */
class Counter {
    static int totalObjects = 0;
    final int id;

    Counter(int id) {
        this.id = id;
        totalObjects++;
    }

    static void showTotal() {
        System.out.println("Objects created: " + totalObjects);
    }
}

public class StaticAndFinalDemo {
    public static void main(String[] args) {
        Counter first = new Counter(1);
        Counter second = new Counter(2);

        System.out.println(first.id);
        System.out.println(second.id);
        Counter.showTotal();
    }
}
