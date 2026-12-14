package com.credit.service.infrastructure.service;

import com.credit.service.domain.CreditType;
import com.credit.service.dto.CreateCreditRequest;
import com.credit.service.dto.CreditDocument;
import com.credit.service.infrastructure.repository.CreditRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
class CreditServiceTest {

    @Mock
    private CreditRepository repository;

    @InjectMocks
    private CreditService service;

    @Test
    void createSavesCreditWithFullPendingAmount() {
        CreateCreditRequest request = new CreateCreditRequest(
                "customer-1",
                CreditType.PERSONAL,
                new BigDecimal("1200.00"),
                12
        );
        CreditDocument savedCredit = new CreditDocument(
                "credit-1",
                "customer-1",
                CreditType.PERSONAL,
                new BigDecimal("1200.00"),
                new BigDecimal("1200.00"),
                12
        );
        when(repository.save(any(CreditDocument.class))).thenReturn(Mono.just(savedCredit));

        Mono<CreditDocument> result = service.create(request);

        verifyNoInteractions(repository);
        assertSame(savedCredit, result.block());

        ArgumentCaptor<CreditDocument> creditCaptor = ArgumentCaptor.forClass(CreditDocument.class);
        verify(repository).save(creditCaptor.capture());
        assertEquals(new CreditDocument(
                null,
                "customer-1",
                CreditType.PERSONAL,
                new BigDecimal("1200.00"),
                new BigDecimal("1200.00"),
                12
        ), creditCaptor.getValue());
    }

    @Test
    void findByIdReturnsRepositoryResult() {
        CreditDocument credit = new CreditDocument(
                "credit-1", "customer-1", CreditType.BUSINESS,
                new BigDecimal("500.00"), new BigDecimal("500.00"), 5
        );
        when(repository.findById("credit-1")).thenReturn(Mono.just(credit));

        assertSame(credit, service.findById("credit-1").block());

        verify(repository).findById("credit-1");
    }

    @Test
    void findByCustomerReturnsMatchingCredits() {
        CreditDocument credit = new CreditDocument(
                "credit-1", "customer-1", CreditType.PERSONAL,
                new BigDecimal("300.00"), new BigDecimal("300.00"), 3
        );
        when(repository.findByCustomerId("customer-1")).thenReturn(Flux.just(credit));

        List<CreditDocument> results = service.findByCustomer("customer-1").collectList().block();

        assertEquals(List.of(credit), results);
        verify(repository).findByCustomerId("customer-1");
    }
}
