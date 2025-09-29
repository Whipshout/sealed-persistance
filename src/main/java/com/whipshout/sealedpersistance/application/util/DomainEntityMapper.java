package com.whipshout.sealedpersistance.application.util;

import com.whipshout.sealedpersistance.application.model.Payment;
import com.whipshout.sealedpersistance.persistence.entity.PaymentEntity;
import com.whipshout.sealedpersistance.persistence.entity.PaymentType;

public class DomainEntityMapper {
    public static PaymentEntity toEntity(Payment payment) {
        var entity = new PaymentEntity();
        switch (payment) {
            case Payment.Paypal paypal -> addPaypalInfo(entity, paypal);
            case Payment.CreditCard creditCard -> addCreditCardInfo(entity, creditCard);
        }
        return entity;
    }

    private static void addPaypalInfo(PaymentEntity entity, Payment.Paypal paypal) {
        entity.setEmail(paypal.email());
        entity.setType(PaymentType.PAYPAL);
    }

    private static void addCreditCardInfo(PaymentEntity entity, Payment.CreditCard creditCard) {
        entity.setCcv(creditCard.ccv());
        entity.setNumber(creditCard.number());
        entity.setType(PaymentType.CREDIT_CARD);
    }

    public static Payment toDomain(PaymentEntity entity) {
        return switch (entity.getType()) {
            case PAYPAL -> new Payment.Paypal(entity.getEmail());
            case CREDIT_CARD -> new Payment.CreditCard(entity.getNumber(), entity.getCcv());
        };
    }
}
