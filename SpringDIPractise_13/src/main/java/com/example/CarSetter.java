package com.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/*
========================================================
SETTER INJECTION
========================================================

Here Engine is NOT passed through constructor.

Instead, Spring calls the setter method and
injects Engine.
*/

@Component
public class CarSetter {

    private Engine engine;


    /*
    ----------------------------------------------------
    @Autowired
    ----------------------------------------------------

    Spring sees @Autowired and looks for a suitable
    Engine Bean.

    Then it calls:

    setEngine(engine)
    */

    @Autowired
    public void setEngine(Engine engine) {

        this.engine = engine;
    }


    public void drive() {

        engine.start();

        System.out.println(
                "Car using Setter Injection"
        );
    }
}