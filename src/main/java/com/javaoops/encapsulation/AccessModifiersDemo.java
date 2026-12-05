package com.javaoops.encapsulation;

/*
 * ACCESS MODIFIERS
 *
 * public: accessible from anywhere.
 * protected: accessible in the same package and in subclasses.
 * default (no keyword): accessible only in the same package.
 * private: accessible only inside the declaring class.
 *
 * Prefer the most restrictive access that still allows your design to work.
 */
class AccessExample {
    public String publicText = "public";
    protected String protectedText = "protected";
    String packageText = "default";
    private String privateText = "private";

    public void printPrivateText() {
        System.out.println(privateText); // allowed inside this class
    }
}

public class AccessModifiersDemo {
    public static void main(String[] args) {
        AccessExample example = new AccessExample();
        System.out.println(example.publicText);
        System.out.println(example.protectedText);
        System.out.println(example.packageText);
        example.printPrivateText();
        // System.out.println(example.privateText); // compile-time error
    }
}
