package com.rikkei.banking.account.dto;

import com.rikkei.banking.account.entity.Account;
import com.rikkei.banking.account.entity.AccountStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record AccountResponse(
        Long id,
        String accountNumber,
        String ownerName,
        String email,
        String phoneNumber,
        BigDecimal balance,
        AccountStatus status,
        LocalDateTime createdAt
) {
    public static AccountResponse from(Account a) {
        return new AccountResponse(a.getId(), a.getAccountNumber(), a.getOwnerName(), a.getEmail(),
                a.getPhoneNumber(), a.getBalance(), a.getStatus(), a.getCreatedAt());
    }
}
