package com.banking.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.banking.dto.AccountDto;
import com.banking.service.AccountService;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService service;

    public AccountController(
            AccountService service) {

        this.service = service;
    }

    @PostMapping
    public AccountDto createAccount(
            @RequestBody AccountDto dto) {

        return service.createAccount(dto);
    }

    @GetMapping("/{id}")
    public AccountDto getAccount(
            @PathVariable Long id) {

        return service.getAccountById(id);
    }

    @GetMapping
    public List<AccountDto> getAllAccounts() {

        return service.getAllAccounts();
    }

    @GetMapping("/customer/{customerId}")
    public List<AccountDto>
    getAccountsByCustomer(
            @PathVariable Long customerId) {

        return service.getAccountsByCustomerId(
                customerId);
    }
}