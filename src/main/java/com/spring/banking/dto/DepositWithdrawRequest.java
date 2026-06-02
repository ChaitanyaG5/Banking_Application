package com.spring.banking.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class DepositWithdrawRequest {
    @NotBlank(message = "Account number is required")
    private String accountNumber;
    @Positive(message = "Amount must be positive")
    private Double amount;

    public DepositWithdrawRequest() {}
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }
}
