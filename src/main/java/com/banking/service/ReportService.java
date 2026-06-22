package com.banking.service;

import java.util.List;

import com.banking.dto.StatementDto;
import com.banking.entity.AuditLog;

public interface ReportService {

    List<StatementDto> getMiniStatement(
            Long accountId);

    List<StatementDto> getDailyTransactions();

    List<AuditLog> getAuditLogs();
}