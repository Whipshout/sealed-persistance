package com.whipshout.sealedpersistance;

import com.whipshout.sealedpersistance.application.model.Payment;
import com.whipshout.sealedpersistance.application.service.PaymentService;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SealedPersistanceApplicationTests {
    private static final Logger log = LoggerFactory.getLogger(SealedPersistanceApplicationTests.class);

    @Autowired
    private PaymentService service;

    @Test
    void entitySaveRetrieve() {
        var creditCard = new Payment.CreditCard("123-456", "123");
        this.service.save(creditCard);

        var paypal = new Payment.Paypal("sam@gmail.com");
        this.service.save(paypal);

        log.info("{}", this.service.getPayment(1));
        log.info("{}", this.service.getPayment(2));

        this.service.printAllRecords();
    }
}
