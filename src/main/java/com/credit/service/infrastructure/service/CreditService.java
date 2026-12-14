package com.credit.service.infrastructure.service;

import com.credit.service.dto.CreateCreditRequest;
import com.credit.service.dto.CreditDocument;
import com.credit.service.infrastructure.repository.CreditRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class CreditService {

    private final CreditRepository repository;

    public CreditService(CreditRepository repository) {
        this.repository = repository;
    }

    public Mono<CreditDocument> create(
            CreateCreditRequest request) {

        return Mono.defer(() -> {

            CreditDocument document = new CreditDocument(
                    null,
                    request.customerId(),
                    request.type(),
                    request.amount(),
                    request.amount(),
                    request.installments()
            );

            return repository.save(document);
        });
    }

    public Mono<CreditDocument> findById(String id) {
        return repository.findById(id);
    }

    public Flux<CreditDocument> findByCustomer(String customerId) {
        return repository.findByCustomerId(customerId);
    }
}
