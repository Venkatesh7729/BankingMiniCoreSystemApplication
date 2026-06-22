package com.banking.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import com.banking.dto.DepositDto;
import com.banking.dto.TransferDto;
import com.banking.dto.TransactionDto;
import com.banking.dto.WithdrawalDto;
import com.banking.service.TransactionService;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(
            TransactionService service) {

        this.service = service;
    }

    @PostMapping("/deposit")
    public String deposit(
            @Valid @RequestBody
            DepositDto dto) {

        return service.deposit(dto);
    }

    @PostMapping("/withdraw")
    public String withdraw(
            @Valid @RequestBody
            WithdrawalDto dto) {

        return service.withdraw(dto);
    }

    @PostMapping("/transfer")
    public String transfer(
            @Valid @RequestBody
            TransferDto dto) {

        return service.transfer(dto);
    }

    @GetMapping("/account/{accountId}")
    public List<TransactionDto>
    getHistory(
            @PathVariable Long accountId) {

        return service.getTransactionHistory(
                accountId);
    }
}