package org.example.bai3.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

/**
 * DTO cho yêu cầu hoàn tiền.
 *
 * Bẫy bảo mật: transactionCode được validate bằng Regex để chặn
 * SQL Injection và XSS. Chỉ cho phép chữ cái, số và dấu gạch dưới.
 * Ví dụ chuỗi độc hại bị chặn: "TXN999' OR '1'='1", "<script>alert(1)</script>"
 */
public class RefundRequest {

    @NotNull(message = "Transaction code is required")
    @Pattern(
        regexp = "^[A-Za-z0-9_]{1,50}$",
        message = "Transaction code must contain only alphanumeric characters and underscores (max 50 chars). Special characters are not allowed."
    )
    private String transactionCode;

    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be positive")
    private Double amount;

    public RefundRequest() {}

    public String getTransactionCode() { return transactionCode; }
    public void setTransactionCode(String transactionCode) { this.transactionCode = transactionCode; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }
}
