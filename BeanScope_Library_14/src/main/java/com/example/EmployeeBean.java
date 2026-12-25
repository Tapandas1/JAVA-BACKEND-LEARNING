package com.example;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class EmployeeBean {

    public EmployeeBean() {

        System.out.println(
                "1. Constructor called"
        );
    }


    // =============================================
    // @POSTCONSTRUCT
    // =============================================

    @PostConstruct
    public void init() {

        System.out.println(
                "2. @PostConstruct called"
        );
    }


    // =============================================
    // NORMAL METHOD
    // =============================================

    public void work() {

        System.out.println(
                "3. EmployeeBean is working"
        );
    }


    // =============================================
    // @PREDESTROY
    // =============================================

    @PreDestroy
    public void destroy() {

        System.out.println(
                "4. @PreDestroy called"
        );
    }
}