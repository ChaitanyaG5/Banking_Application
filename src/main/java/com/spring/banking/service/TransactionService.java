package com.spring.banking.service;

import com.spring.banking.dto.TransactionDto;
import java.util.List;

public interface TransactionService {
    TransactionDto deposit(String accountNumber, Double amount);
    TransactionDto withdraw(String accountNumber, Double amount);
    TransactionDto transfer(String senderAccountNumber, String receiverAccountNumber, Double amount);
    List<TransactionDto> getTransactionHistory(String accountNumber);
    TransactionDto getTransactionById(Long id);
}
