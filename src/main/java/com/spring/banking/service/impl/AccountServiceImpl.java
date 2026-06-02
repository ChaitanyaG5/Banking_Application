package com.spring.banking.service.impl;

import com.spring.banking.dto.AccountDto;
import com.spring.banking.entity.Account;
import com.spring.banking.entity.User;
import com.spring.banking.exception.AccountNotFoundException;
import com.spring.banking.exception.UserNotFoundException;
import com.spring.banking.repository.AccountRepository;
import com.spring.banking.repository.UserRepository;
import com.spring.banking.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class AccountServiceImpl implements AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public AccountDto createAccount(AccountDto accountDto, String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        Account account = new Account(
                UUID.randomUUID().toString().substring(0, 10).toUpperCase(),
                accountDto.getAccountHolderName(),
                accountDto.getAccountType(),
                accountDto.getBalance() != null ? accountDto.getBalance() : 0.0,
                user
        );

        Account savedAccount = accountRepository.save(account);
        return mapToDto(savedAccount);
    }

    @Override
    public AccountDto getAccountDetails(String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));
        return mapToDto(account);
    }

    @Override
    public List<AccountDto> getMyAccounts(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new UserNotFoundException("User not found"));
        return accountRepository.findByUser(user).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public AccountDto updateAccount(String accountNumber, AccountDto accountDto) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));
        
        account.setAccountHolderName(accountDto.getAccountHolderName());
        account.setAccountType(accountDto.getAccountType());
        
        Account updatedAccount = accountRepository.save(account);
        return mapToDto(updatedAccount);
    }

    @Override
    public void closeAccount(String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));
        accountRepository.delete(account);
    }

    @Override
    public List<AccountDto> getAllAccounts() {
        return accountRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    private AccountDto mapToDto(Account account) {
        return new AccountDto(
                account.getId(),
                account.getAccountNumber(),
                account.getAccountHolderName(),
                account.getAccountType(),
                account.getBalance(),
                account.getCreatedAt()
        );
    }
}
