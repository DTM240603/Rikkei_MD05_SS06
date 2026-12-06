package com.rikkei.banking.account.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record CreateAccountRequest(
        @NotBlank(message = "ownerName không được để trống")
        @Size(max = 100, message = "ownerName tối đa 100 ký tự")
        String ownerName,

        @NotBlank(message = "email không được để trống")
        @Email(message = "email không hợp lệ")
        String email,

        @Pattern(regexp = "^0\\d{9,10}$", message = "phoneNumber phải bắt đầu bằng 0 và có 10-11 chữ số")
        String phoneNumber,

        @DecimalMin(value = "0", message = "initialBalance không được âm")
        BigDecimal initialBalance
) {
}
