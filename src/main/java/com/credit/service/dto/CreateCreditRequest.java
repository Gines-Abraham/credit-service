package com.credit.service.dto;

import com.credit.service.domain.CreditType;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record CreateCreditRequest(
        @NotBlank String customerId,
        @NotNull CreditType type,
        @NotNull @DecimalMin("0.01") BigDecimal amount,
        @NotNull @Min(1) Integer installments
) {
}
