package com.credit.service.infrastructure.repository;

import com.credit.service.dto.CreditPaymentDocument;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface CreditPaymentRepository extends ReactiveMongoRepository<CreditPaymentDocument, String> {

    Flux<CreditPaymentDocument> findByCreditId(String creditId);

    Mono<CreditPaymentDocument> findByOperationId(String operationId);
}
