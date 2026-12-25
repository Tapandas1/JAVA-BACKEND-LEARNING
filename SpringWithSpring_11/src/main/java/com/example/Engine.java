package com.example;

import org.springframework.stereotype.Component;

@Component
public class Engine {

    public Engine() {

        System.out.println(
                "Engine object created by Spring"
        );
    }


    public void start() {

        System.out.println(
                "Engine started..."
        );
    }
}