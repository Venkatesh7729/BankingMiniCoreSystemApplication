package com.banking.service;

import java.util.List;

import com.banking.dto.DepositDto;
import com.banking.dto.TransferDto;
import com.banking.dto.TransactionDto;
import com.banking.dto.WithdrawalDto;

public interface TransactionService {

    String deposit(
            DepositDto depositDto);

    String withdraw(
            WithdrawalDto withdrawalDto);

    String transfer(
            TransferDto transferDto);

    List<TransactionDto> getTransactionHistory(
            Long accountId);
}