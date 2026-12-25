package com.example;

/*
========================================================
INTERFACE
========================================================

Both StripePayment and RazorpayPayment will implement
this interface.

This allows PaymentService to depend on the interface
rather than a specific payment provider.
*/

public interface PaymentGateway {

    void pay(double amount);
}