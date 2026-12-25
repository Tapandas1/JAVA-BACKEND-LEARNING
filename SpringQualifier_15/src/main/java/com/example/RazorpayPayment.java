package com.example;

import org.springframework.stereotype.Component;

/*
========================================================
RAZORPAY PAYMENT
========================================================

This is also a PaymentGateway Bean.

Now Spring has TWO Beans of the same interface:

1. StripePayment
2. RazorpayPayment

Normally this creates ambiguity.

But StripePayment has @Primary,
so Spring will choose Stripe by default.
*/

@Component
public class RazorpayPayment implements PaymentGateway {

    @Override
    public void pay(double amount) {

        System.out.println(
                "Payment of ₹" + amount +
                        " processed using Razorpay."
        );
    }
}