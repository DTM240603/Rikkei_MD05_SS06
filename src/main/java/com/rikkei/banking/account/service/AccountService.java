package com.rikkei.banking.account.service;

import com.rikkei.banking.account.dto.AccountResponse;
import com.rikkei.banking.account.dto.CreateAccountRequest;
import com.rikkei.banking.account.entity.Account;
import com.rikkei.banking.account.repository.AccountRepository;
import com.rikkei.banking.common.ConflictException;
import com.rikkei.banking.common.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.security.SecureRandom;
import java.util.List;

@Service
public class AccountService {

    private static final SecureRandom RANDOM = new SecureRandom();

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Transactional
    public AccountResponse create(CreateAccountRequest request) {
        if (accountRepository.existsByEmail(request.email())) {
            throw new ConflictException("Email " + request.email() + " đã được sử dụng");
        }
        Account account = new Account();
        account.setAccountNumber(generateAccountNumber());
        account.setOwnerName(request.ownerName().trim());
        account.setEmail(request.email().trim());
        account.setPhoneNumber(request.phoneNumber());
        account.setBalance(request.initialBalance() != null ? request.initialBalance() : BigDecimal.ZERO);
        return AccountResponse.from(accountRepository.save(account));
    }

    @Transactional(readOnly = true)
    public List<AccountResponse> findAll() {
        return accountRepository.findAll().stream().map(AccountResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public AccountResponse findById(Long id) {
        return accountRepository.findById(id)
                .map(AccountResponse::from)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy tài khoản id = " + id));
    }

    @Transactional(readOnly = true)
    public AccountResponse findByAccountNumber(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber)
                .map(AccountResponse::from)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy tài khoản số " + accountNumber));
    }

    /** Sinh số tài khoản 12 chữ số, bắt đầu bằng 9704 */
    private String generateAccountNumber() {
        String number;
        do {
            number = "9704" + String.format("%08d", RANDOM.nextInt(100_000_000));
        } while (accountRepository.existsByAccountNumber(number));
        return number;
    }
}
