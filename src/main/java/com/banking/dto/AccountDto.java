package com.banking.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class AccountDto {

    private Long accountId;

    private String accountNumber;

    private String accountType;

    private BigDecimal balance;

    private String status;

    private Long customerId;
}