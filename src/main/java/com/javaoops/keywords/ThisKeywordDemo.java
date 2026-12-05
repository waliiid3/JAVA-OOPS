package com.javaoops.keywords;

/*
 * this KEYWORD
 *
 * this refers to the current object.
 * It is useful when a parameter and a field have the same name.
 */
class User {
    private String name;

    User(String name) {
        this.name = name; // current object's field = constructor parameter
    }

    void showName() {
        System.out.println(this.name);
    }
}

public class ThisKeywordDemo {
    public static void main(String[] args) {
        User user = new User("Rahim");
        user.showName();
    }
}
