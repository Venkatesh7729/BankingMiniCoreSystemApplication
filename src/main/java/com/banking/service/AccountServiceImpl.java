package com.banking.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.banking.exception.Constants;
import com.banking.dto.AccountDto;
import com.banking.entity.Account;
import com.banking.entity.Customer;
import com.banking.exception.ResourceNotFoundException;
import com.banking.repository.AccountRepository;
import com.banking.repository.CustomerRepository;
import com.banking.util.AccountNumberGenerator;

@Service
public class AccountServiceImpl
        implements AccountService {

    private static final Logger log =
            LoggerFactory.getLogger(
                    AccountServiceImpl.class);

    private final AccountRepository accountRepository;

    private final CustomerRepository customerRepository;

    public AccountServiceImpl(
            AccountRepository accountRepository,
            CustomerRepository customerRepository) {

        this.accountRepository = accountRepository;
        this.customerRepository = customerRepository;
    }

    @Override
    public AccountDto createAccount(
            AccountDto dto) {

        Customer customer =
                customerRepository.findById(
                        dto.getCustomerId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        Constants.CUSTOMER_NOT_FOUND));

        Account account =
                Account.builder()
                        .accountNumber(
                                AccountNumberGenerator
                                        .generateAccountNumber())
                        .accountType(
                                dto.getAccountType())
                        .balance(
                                BigDecimal.ZERO)
                        .status("ACTIVE")
                        .createdDate(
                                LocalDateTime.now())
                        .customer(customer)
                        .build();

        account = accountRepository.save(account);

        return mapToDto(account);
    }

    @Override
    public AccountDto getAccountById(
            Long accountId) {

        Account account =
                accountRepository.findById(accountId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        Constants.ACCOUNT_NOT_FOUND));

        return mapToDto(account);
    }

    @Override
    public List<AccountDto> getAccountsByCustomerId(
            Long customerId) {

        return accountRepository
                .findByCustomerCustomerId(
                        customerId)
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<AccountDto> getAllAccounts() {

        return accountRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    private AccountDto mapToDto(
            Account account) {

        AccountDto dto =
                new AccountDto();

        dto.setAccountId(
                account.getAccountId());

        dto.setAccountNumber(
                account.getAccountNumber());

        dto.setAccountType(
                account.getAccountType());

        dto.setBalance(
                account.getBalance());

        dto.setStatus(
                account.getStatus());

        dto.setCustomerId(
                account.getCustomer()
                        .getCustomerId());

        return dto;
    }
}