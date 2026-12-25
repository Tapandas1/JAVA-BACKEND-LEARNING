package com.example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {


    // =====================================================
    // ENGINE BEAN
    // =====================================================

    @Bean
    public Engine engine() {

        return new Engine("Petrol");
    }


    // =====================================================
    // CAR BEAN
    // =====================================================

    @Bean
    public Car car() {

        return new Car(engine());
    }
}