package com.credit.service.infrastructure.controller;

import com.credit.service.domain.CreditType;
import com.credit.service.dto.CreateCreditRequest;
import com.credit.service.dto.CreditDocument;
import com.credit.service.infrastructure.service.CreditService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CreditControllerTest {

    @Mock
    private CreditService service;

    @InjectMocks
    private CreditController controller;

    @Test
    void createReturnsCreatedAndSavedCredit() {
        CreateCreditRequest request = new CreateCreditRequest(
                "customer-1", CreditType.PERSONAL, new BigDecimal("1000.00"), 10
        );
        CreditDocument credit = new CreditDocument(
                "credit-1", "customer-1", CreditType.PERSONAL,
                new BigDecimal("1000.00"), new BigDecimal("1000.00"), 10
        );
        when(service.create(request)).thenReturn(Mono.just(credit));

        ResponseEntity<CreditDocument> response = controller.create(request).block();

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertSame(credit, response.getBody());
        verify(service).create(request);
    }

    @Test
    void findByIdReturnsOkWhenCreditExists() {
        CreditDocument credit = new CreditDocument(
                "credit-1", "customer-1", CreditType.BUSINESS,
                new BigDecimal("2500.00"), new BigDecimal("2500.00"), 25
        );
        when(service.findById("credit-1")).thenReturn(Mono.just(credit));

        ResponseEntity<CreditDocument> response = controller.findById("credit-1").block();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(credit, response.getBody());
        verify(service).findById("credit-1");
    }

    @Test
    void findByIdReturnsNotFoundWhenCreditDoesNotExist() {
        when(service.findById("missing")).thenReturn(Mono.empty());

        ResponseEntity<CreditDocument> response = controller.findById("missing").block();

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        verify(service).findById("missing");
    }

    @Test
    void findByCustomerReturnsCreditsFromService() {
        CreditDocument credit = new CreditDocument(
                "credit-1", "customer-1", CreditType.PERSONAL,
                new BigDecimal("400.00"), new BigDecimal("400.00"), 4
        );
        when(service.findByCustomer("customer-1")).thenReturn(Flux.just(credit));

        List<CreditDocument> response = controller.findByCustomer("customer-1").collectList().block();

        assertEquals(List.of(credit), response);
        verify(service).findByCustomer("customer-1");
    }
}
