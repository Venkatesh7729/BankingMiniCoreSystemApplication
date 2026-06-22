package com.banking.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class TransactionDto {

    private Long transactionId;

    private String transactionType;

    private BigDecimal amount;

    private String remarks;

    private LocalDateTime transactionDate;

    private Long accountId;
}