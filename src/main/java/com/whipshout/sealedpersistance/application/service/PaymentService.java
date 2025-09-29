package com.whipshout.sealedpersistance.application.service;

import com.whipshout.sealedpersistance.application.model.Payment;
import com.whipshout.sealedpersistance.application.util.DomainEntityMapper;
import com.whipshout.sealedpersistance.persistence.entity.PaymentEntity;
import com.whipshout.sealedpersistance.persistence.repository.PaymentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    private static final Logger log = LoggerFactory.getLogger(PaymentService.class);
    private final PaymentRepository repository;

    public PaymentService(PaymentRepository repository) {
        this.repository = repository;
    }

    public void save(Payment payment) {
        var entity = DomainEntityMapper.toEntity(payment);
        this.repository.save(entity);
        log.info("payment save successfully");
    }

    public Payment getPayment(Integer id) {
        return this.repository.findById(id)
                .map(DomainEntityMapper::toDomain)
                .orElseThrow();
    }

    public void printAllRecords() {
        this.repository.findAll()
                .stream()
                .map(PaymentEntity::toString)
                .forEach(log::info);
    }
}
