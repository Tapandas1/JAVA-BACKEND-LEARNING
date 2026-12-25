package com.example;

/*
========================================================
          @QUALIFIER + @PRIMARY
========================================================


1. THE PROBLEM
--------------------------------------------------------

Suppose we have:

PaymentGateway
      |
      |---- StripePayment
      |
      |---- RazorpayPayment


Both are Spring Beans.

PaymentService requires:

PaymentGateway


Spring now has two possible Beans.

Therefore Spring needs to know which one to use.


========================================================
2. @PRIMARY
========================================================

@Primary tells Spring:

"Use this Bean as the default choice."


Example:

@Component
@Primary
public class StripePayment
        implements PaymentGateway {

}


If PaymentService asks for:

PaymentGateway

Spring chooses:

StripePayment


========================================================
3. @QUALIFIER
========================================================

@Qualifier tells Spring exactly which Bean to use.


Example:

public PaymentService(
    @Qualifier("razorpayPayment")
    PaymentGateway paymentGateway
) {

    this.paymentGateway = paymentGateway;
}


Spring chooses:

RazorpayPayment


========================================================
4. @PRIMARY VS @QUALIFIER
========================================================

@Primary:

Default choice.


@Qualifier:

Specific choice.


Memory trick:

@Primary
    ↓
"Choose me by default."


@Qualifier
    ↓
"I specifically want this one."


========================================================
5. BEAN NAME
========================================================

Class:

RazorpayPayment


Default Bean name:

razorpayPayment


Class:

StripePayment


Default Bean name:

stripePayment


Therefore:

@Qualifier("razorpayPayment")


selects RazorpayPayment.


========================================================
6. WITHOUT @PRIMARY OR @QUALIFIER
========================================================

If Spring finds:

StripePayment
RazorpayPayment

and both implement:

PaymentGateway


Then:

PaymentService(PaymentGateway gateway)


causes ambiguity.

Spring doesn't know which Bean to inject.


========================================================
7. REAL-WORLD USE
========================================================

Common examples:

PaymentGateway
    ↓
Stripe
Razorpay
PayPal


NotificationSender
    ↓
Email
SMS
WhatsApp


Storage
    ↓
AWS S3
Local Storage


========================================================
8. PRIORITY
========================================================

@Qualifier
    ↓
Specific Bean


@Primary
    ↓
Default Bean


========================================================
NEXT
========================================================

Bean Scope
    ↓
Bean Lifecycle
    ↓
SPRING CORE COMPLETE


========================================================
*/