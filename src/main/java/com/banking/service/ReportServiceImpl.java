package com.banking.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.banking.dto.StatementDto;
import com.banking.entity.AuditLog;
import com.banking.entity.Transaction;
import com.banking.repository.AuditLogRepository;
import com.banking.repository.TransactionRepository;

@Service
public class ReportServiceImpl
        implements ReportService {

    private final TransactionRepository transactionRepository;

    private final AuditLogRepository auditLogRepository;

    public ReportServiceImpl(
            TransactionRepository transactionRepository,
            AuditLogRepository auditLogRepository) {

        this.transactionRepository = transactionRepository;
        this.auditLogRepository = auditLogRepository;
    }

    @Override
    public List<StatementDto> getMiniStatement(
            Long accountId) {

        return transactionRepository
                .findByAccountAccountId(accountId)
                .stream()
                .sorted((a, b) ->
                        b.getTransactionDate()
                                .compareTo(
                                        a.getTransactionDate()))
                .limit(10)
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<StatementDto> getDailyTransactions() {

        LocalDate today = LocalDate.now();

        LocalDateTime start =
                today.atStartOfDay();

        LocalDateTime end =
                today.atTime(23, 59, 59);

        return transactionRepository.findAll()
                .stream()
                .filter(t ->
                        t.getTransactionDate()
                                .isAfter(start)
                                &&
                                t.getTransactionDate()
                                        .isBefore(end))
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<AuditLog> getAuditLogs() {

        return auditLogRepository.findAll();
    }

    private StatementDto mapToDto(
            Transaction transaction) {

        StatementDto dto =
                new StatementDto();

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

        return dto;
    }
}