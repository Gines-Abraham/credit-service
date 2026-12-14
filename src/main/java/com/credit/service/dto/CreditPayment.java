package com.credit.service.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CreditPayment(

        String id,
        String creditId,
        BigDecimal amount,
        LocalDateTime paymentDate

) {
}
