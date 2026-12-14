package com.credit.service.dto;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Document(collection = "credit_payments")
public record CreditPaymentDocument(

        @Id
        String id,
        String operationId,
        String creditId,
        BigDecimal amount,
        LocalDateTime paymentDate

) {
}
