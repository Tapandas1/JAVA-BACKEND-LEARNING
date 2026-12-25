package com.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {

        // =================================================
        // STEP 1
        // Create Spring Container
        // =================================================

        ApplicationContext context =
                new AnnotationConfigApplicationContext(
                        "com.example"
                );


        // =================================================
        // STEP 2
        // Ask Spring for Car Bean
        // =================================================

        Car car =
                context.getBean(Car.class);


        // =================================================
        // STEP 3
        // Use Car
        // =================================================

        car.drive();
    }
}