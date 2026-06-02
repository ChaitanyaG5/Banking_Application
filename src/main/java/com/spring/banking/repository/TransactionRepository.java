package com.spring.banking.repository;

import com.spring.banking.entity.Account;
import com.spring.banking.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findBySenderAccountOrReceiverAccountOrderByTransactionDateDesc(Account sender, Account receiver);
}
