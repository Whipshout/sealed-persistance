package com.whipshout.sealedpersistance.application.model;

public sealed interface Payment {
    record CreditCard(String number,
                      String ccv) implements Payment {
    }

    record Paypal(String email) implements Payment {
    }
}
