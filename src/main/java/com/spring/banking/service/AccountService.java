package com.spring.banking.service;

import com.spring.banking.dto.AccountDto;
import java.util.List;

public interface AccountService {
    AccountDto createAccount(AccountDto accountDto, String userEmail);
    AccountDto getAccountDetails(String accountNumber);
    List<AccountDto> getMyAccounts(String userEmail);
    AccountDto updateAccount(String accountNumber, AccountDto accountDto);
    void closeAccount(String accountNumber);
    List<AccountDto> getAllAccounts();
}
