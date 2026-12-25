package com.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {


        // =================================================
        // COMPONENT SCANNING
        // =================================================
        /*
        Spring scans the com.example package.

        It finds:

        @Component
        Engine

        @Component
        CarConstructor

        @Component
        CarSetter

        @Component
        CarField

        Spring creates Beans for all of them.
        */

        ApplicationContext context =
                new AnnotationConfigApplicationContext(
                        "com.example"
                );


        // =================================================
        // 1. CONSTRUCTOR INJECTION
        // =================================================

        CarConstructor carConstructor =
                context.getBean(CarConstructor.class);

        carConstructor.drive();


        // =================================================
        // 2. SETTER INJECTION
        // =================================================

        CarSetter carSetter =
                context.getBean(CarSetter.class);

        carSetter.drive();


        // =================================================
        // 3. FIELD INJECTION
        // =================================================

        CarField carField =
                context.getBean(CarField.class);

        carField.drive();
    }
}