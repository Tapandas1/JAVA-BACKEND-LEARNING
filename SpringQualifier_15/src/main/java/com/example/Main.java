package com.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {


        // ==============================================
        // START SPRING
        // ==============================================

        ApplicationContext context =
                new AnnotationConfigApplicationContext(
                        "com.example"
                );


        // ==============================================
        // GET PAYMENT SERVICE
        // ==============================================

        PaymentService paymentService =
                context.getBean(
                        PaymentService.class
                );


        // ==============================================
        // MAKE PAYMENT
        // ==============================================

        paymentService.makePayment(1000);
    }
}