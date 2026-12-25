package com.example.accessmodifier;

public class PrivateExample {
    // PRIVATE
    // This variable can ONLY be accessed directly
    // inside PrivateExample class.
    private String name = "Amit";

    // This method is public, so Main can call it.
    // But Main cannot directly access the private variable.
    public void display() {

        // We CAN access name here because
        // we are inside the same class.
        System.out.println("Private name: " + name);
    }

    // Public getter
    // Provides controlled access to private data.
    public String getName() {

        return name;
    }
}
