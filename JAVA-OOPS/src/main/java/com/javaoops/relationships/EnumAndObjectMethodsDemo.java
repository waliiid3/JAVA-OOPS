package com.javaoops.relationships;

/*
 * ENUM AND COMMON OBJECT METHODS
 *
 * An enum represents a fixed set of named constants.
 * Every Java class directly or indirectly inherits from Object.
 * toString() can be overridden to provide a useful text representation.
 */
enum OrderStatus {
    PENDING, PAID, SHIPPED, DELIVERED
}

class Order {
    private final int id;
    private final OrderStatus status;

    Order(int id, OrderStatus status) {
        this.id = id;
        this.status = status;
    }

    @Override
    public String toString() {
        return "Order{id=" + id + ", status=" + status + "}";
    }
}

public class EnumAndObjectMethodsDemo {
    public static void main(String[] args) {
        Order order = new Order(10, OrderStatus.PAID);
        System.out.println(order);
    }
}
