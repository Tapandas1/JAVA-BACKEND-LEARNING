package com.example.accessmodifier;

public class DefaultExample {
    // DEFAULT / PACKAGE-PRIVATE
    // No modifier is written here.
    //
    // Accessible only inside the SAME PACKAGE.
    String name = "Raj";

    // Also default access.
    void display() {

        System.out.println("Default name: " + name);
    }
}
