package com.credit.service.dto;

import com.credit.service.domain.CreditType;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;

@Document(collection = "credits")
public record CreditDocument(
        @Id String id,
        String customerId,
        CreditType type,
        BigDecimal amount,
        BigDecimal pendingAmount,
        Integer installments
) {
}
