package com.banking.service;

import java.util.List;

import com.banking.dto.AccountDto;

public interface AccountService {

    AccountDto createAccount(
            AccountDto accountDto);

    AccountDto getAccountById(
            Long accountId);

    List<AccountDto> getAccountsByCustomerId(
            Long customerId);

    List<AccountDto> getAllAccounts();
}