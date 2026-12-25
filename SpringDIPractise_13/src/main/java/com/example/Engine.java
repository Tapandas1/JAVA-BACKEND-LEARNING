package com.example;

import org.springframework.stereotype.Component;

/*
========================================================
@Component
========================================================

This tells Spring:

"Find this class during component scanning
and create an object of it as a Spring Bean."

So Spring creates:

Engine Bean
*/
@Component
public class Engine {

    public void start() {

        System.out.println("Engine started...");
    }
}