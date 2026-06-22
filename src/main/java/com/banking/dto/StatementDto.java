package com.banking.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class StatementDto {

    private Long transactionId;

    private String transactionType;

    private BigDecimal amount;

    private String remarks;

    private LocalDateTime transactionDate;
}