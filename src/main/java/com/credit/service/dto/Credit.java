package com.credit.service.dto;

import com.credit.service.domain.CreditType;

import java.math.BigDecimal;

public record Credit(

        String id,
        String customerId,
        CreditType type,
        BigDecimal amount,
        BigDecimal pendingAmount,
        Integer installments

) {
}
