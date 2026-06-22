package com.banking.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.banking.exception.Constants;
import com.banking.dto.DepositDto;
import com.banking.dto.TransferDto;
import com.banking.dto.TransactionDto;
import com.banking.dto.WithdrawalDto;
import com.banking.entity.Account;
import com.banking.entity.AuditLog;
import com.banking.entity.Transaction;
import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.ResourceNotFoundException;
import com.banking.repository.AccountRepository;
import com.banking.repository.AuditLogRepository;
import com.banking.repository.TransactionRepository;

@Service
public class TransactionServiceImpl
        implements TransactionService {

    private static final Logger log =
            LoggerFactory.getLogger(
                    TransactionServiceImpl.class);

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final AuditLogRepository auditLogRepository;

    public TransactionServiceImpl(
            AccountRepository accountRepository,
            TransactionRepository transactionRepository,
            AuditLogRepository auditLogRepository) {

        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
        this.auditLogRepository = auditLogRepository;
    }

    @Override
    @Transactional
    public String deposit(
            DepositDto dto) {

        Account account =
                accountRepository.findById(
                        dto.getAccountId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        Constants.ACCOUNT_NOT_FOUND));

        account.setBalance(
                account.getBalance()
                        .add(dto.getAmount()));

        accountRepository.save(account);

        saveTransaction(
                account,
                "DEPOSIT",
                dto.getAmount(),
                "Cash Deposit");

        saveAudit(
                "DEPOSIT",
                "Deposit Successful");

        log.info(
                "Amount {} deposited to account {}",
                dto.getAmount(),
                account.getAccountNumber());

        return Constants.DEPOSIT_SUCCESS;
    }

    @Override
    @Transactional
    public String withdraw(
            WithdrawalDto dto) {

        Account account =
                accountRepository.findById(
                        dto.getAccountId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        Constants.ACCOUNT_NOT_FOUND));

        if (account.getBalance()
                .compareTo(dto.getAmount()) < 0) {

            throw new InsufficientBalanceException(
                    Constants.INSUFFICIENT_BALANCE);
        }

        account.setBalance(
                account.getBalance()
                        .subtract(dto.getAmount()));

        accountRepository.save(account);

        saveTransaction(
                account,
                "WITHDRAW",
                dto.getAmount(),
                "Cash Withdrawal");

        saveAudit(
                "WITHDRAW",
                "Withdrawal Successful");

        return Constants.WITHDRAW_SUCCESS;
    }

    @Override
    @Transactional
    public String transfer(
            TransferDto dto) {

        Account sender =
                accountRepository.findById(
                        dto.getFromAccountId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        Constants.ACCOUNT_NOT_FOUND));

        Account receiver =
                accountRepository.findById(
                        dto.getToAccountId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        Constants.ACCOUNT_NOT_FOUND));

        if (sender.getBalance()
                .compareTo(dto.getAmount()) < 0) {

            throw new InsufficientBalanceException(
                    Constants.INSUFFICIENT_BALANCE);
        }

        sender.setBalance(
                sender.getBalance()
                        .subtract(dto.getAmount()));

        receiver.setBalance(
                receiver.getBalance()
                        .add(dto.getAmount()));

        accountRepository.save(sender);
        accountRepository.save(receiver);

        saveTransaction(
                sender,
                "TRANSFER_OUT",
                dto.getAmount(),
                "Transfer To "
                        + receiver.getAccountNumber());

        saveTransaction(
                receiver,
                "TRANSFER_IN",
                dto.getAmount(),
                "Transfer From "
                        + sender.getAccountNumber());

        saveAudit(
                "TRANSFER",
                "Fund Transfer Successful");

        return Constants.TRANSFER_SUCCESS;
    }

    @Override
    public List<TransactionDto>
    getTransactionHistory(
            Long accountId) {

        return transactionRepository
                .findByAccountAccountId(accountId)
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    private void saveTransaction(
            Account account,
            String type,
            java.math.BigDecimal amount,
            String remarks) {

        Transaction transaction =
                Transaction.builder()
                        .account(account)
                        .transactionType(type)
                        .amount(amount)
                        .remarks(remarks)
                        .transactionDate(
                                LocalDateTime.now())
                        .build();

        transactionRepository.save(
                transaction);
    }

    private void saveAudit(
            String action,
            String description) {

        AuditLog audit =
                AuditLog.builder()
                        .action(action)
                        .description(description)
                        .performedBy("SYSTEM")
                        .createdDate(
                                LocalDateTime.now())
                        .build();

        auditLogRepository.save(audit);
    }

    private TransactionDto mapToDto(
            Transaction transaction) {

        TransactionDto dto =
                new TransactionDto();

        dto.setTransactionId(
                transaction.getTransactionId());

        dto.setTransactionType(
                transaction.getTransactionType());

        dto.setAmount(
                transaction.getAmount());

        dto.setRemarks(
                transaction.getRemarks());

        dto.setTransactionDate(
                transaction.getTransactionDate());

        dto.setAccountId(
                transaction.getAccount()
                        .getAccountId());

        return dto;
    }
}