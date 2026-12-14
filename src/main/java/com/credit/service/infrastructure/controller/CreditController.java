package com.credit.service.infrastructure.controller;

import com.credit.service.dto.CreateCreditRequest;
import com.credit.service.dto.CreditDocument;
import com.credit.service.infrastructure.service.CreditService;
import jakarta.validation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api/v1/credits")
public class CreditController {

    private final CreditService service;

    public CreditController(CreditService service) {
        this.service = service;
    }

    @PostMapping
    public Mono<ResponseEntity<CreditDocument>> create(
            @Valid @RequestBody CreateCreditRequest request) {

        return service.create(request)
                .map(credit ->
                        ResponseEntity.status(HttpStatus.CREATED)
                                .body(credit)
                );
    }

    @GetMapping("/{id}")
    public Mono<ResponseEntity<CreditDocument>> findById(
            @PathVariable String id) {

        return service.findById(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @GetMapping("/customer/{customerId}")
    public Flux<CreditDocument> findByCustomer(
            @PathVariable String customerId) {

        return service.findByCustomer(customerId);
    }
}
