package com.example.accessmodifier;

public class PublicExample {
    // PUBLIC
    // Can be accessed from any class.
    public String name = "Rahul";

    // PUBLIC method
    // Can also be called from any class.
    public void display() {

        System.out.println("Public name: " + name);
    }
}
