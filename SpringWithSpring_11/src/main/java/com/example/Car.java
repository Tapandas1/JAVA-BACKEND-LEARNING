package com.example;

import org.springframework.stereotype.Component;

@Component
public class Car {

    private final Engine engine;


    public Car(Engine engine) {

        System.out.println(
                "Car object created by Spring"
        );

        this.engine = engine;
    }


    public void drive() {

        engine.start();

        System.out.println(
                "Car is driving..."
        );
    }
}