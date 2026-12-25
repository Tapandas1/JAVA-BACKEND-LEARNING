package com.example;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

/*
========================================================
STRIPE PAYMENT
========================================================

@Component tells Spring to create a Bean.

@Primary means:

"If Spring finds multiple PaymentGateway Beans,
prefer this Bean by default."
*/

@Component
@Primary
public class StripePayment implements PaymentGateway {

    @Override
    public void pay(double amount) {

        System.out.println(
                "Payment of ₹" + amount +
                        " processed using Stripe."
        );
    }
}