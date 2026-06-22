package com.banking.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.banking.dto.StatementDto;
import com.banking.entity.AuditLog;
import com.banking.service.ReportService;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(
            ReportService reportService) {

        this.reportService = reportService;
    }

    @GetMapping("/statement/{accountId}")
    public List<StatementDto>
    getMiniStatement(
            @PathVariable Long accountId) {

        return reportService
                .getMiniStatement(accountId);
    }

    @GetMapping("/daily")
    public List<StatementDto>
    getDailyTransactions() {

        return reportService
                .getDailyTransactions();
    }

    @GetMapping("/audit")
    public List<AuditLog>
    getAuditLogs() {

        return reportService
                .getAuditLogs();
    }
}