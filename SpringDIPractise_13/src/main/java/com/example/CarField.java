package com.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/*
========================================================
FIELD INJECTION
========================================================

Spring directly injects Engine into the field.

This is very short but generally not our preferred
approach for required dependencies.
*/

@Component
public class CarField {

    /*
    Spring finds Engine Bean
    and injects it directly here.
    */

    @Autowired
    private Engine engine;


    public void drive() {

        engine.start();

        System.out.println(
                "Car using Field Injection"
        );
    }
}