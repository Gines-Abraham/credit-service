package com.credit.service.infrastructure.repository;

import com.credit.service.dto.CreditDocument;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface CreditRepository extends ReactiveMongoRepository<CreditDocument, String> {

    Flux<CreditDocument> findByCustomerId(String customerId);
}
