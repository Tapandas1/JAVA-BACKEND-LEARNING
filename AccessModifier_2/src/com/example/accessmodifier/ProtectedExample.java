package com.example.accessmodifier;

public class ProtectedExample {
    // PROTECTED
    // Accessible inside the same package
    // and also accessible by child/subclass classes.
    protected String name = "Suresh";

    protected void display() {

        System.out.println("Protected name: " + name);
    }
}
