package com.example;

import org.springframework.stereotype.Component;

/*
========================================================
CONSTRUCTOR INJECTION
========================================================

Car needs Engine.

Therefore:

Engine = dependency
Car    = dependent object

We provide Engine through the constructor.
*/

@Component
public class CarConstructor {

    private final Engine engine;


    /*
    ----------------------------------------------------
    CONSTRUCTOR INJECTION
    ----------------------------------------------------

    Spring sees:

    CarConstructor needs Engine

    Spring finds the Engine Bean and automatically
    passes it to this constructor.

    @Autowired is NOT required here because this
    class has only ONE constructor.
    */

    public CarConstructor(Engine engine) {

        this.engine = engine;
    }


    public void drive() {

        engine.start();

        System.out.println(
                "Car using Constructor Injection"
        );
    }
}