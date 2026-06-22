package com.banking.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class WithdrawalDto {

    @NotNull
    private Long accountId;

    @DecimalMin("1.0")
    private BigDecimal amount;
}