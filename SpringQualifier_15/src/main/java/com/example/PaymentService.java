package com.example;

import org.springframework.stereotype.Service;

//Without Qualifier

//@Service
//public class PaymentService {
//
//    private final PaymentGateway paymentGateway;
//
//
//    /*
//    ====================================================
//    CONSTRUCTOR INJECTION
//    ====================================================
//
//    PaymentService needs PaymentGateway.
//
//    But Spring has:
//
//    StripePayment
//    RazorpayPayment
//
//    Both implement PaymentGateway.
//
//    StripePayment has @Primary.
//
//    Therefore Spring automatically injects
//    StripePayment.
//    */
//
//    public PaymentService(PaymentGateway paymentGateway) {
//
//        this.paymentGateway = paymentGateway;
//    }
//
//
//    public void makePayment(double amount) {
//
//        paymentGateway.pay(amount);
//    }
//}

//with Qualifier


import org.springframework.beans.factory.annotation.Qualifier;

@Service
public class PaymentService {

    private final PaymentGateway paymentGateway;


    /*
    ====================================================
    @QUALIFIER
    ====================================================

    We specifically want RazorpayPayment.

    "razorpayPayment" is the default Bean name created
    from the class name:

    RazorpayPayment
          ↓
    razorpayPayment
    */

    public PaymentService(
            @Qualifier("razorpayPayment")
            PaymentGateway paymentGateway
    ) {

        this.paymentGateway = paymentGateway;
    }


    public void makePayment(double amount) {

        paymentGateway.pay(amount);
    }
}