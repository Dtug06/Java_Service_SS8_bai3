package org.example.bai3.entity;

/**
 * Entity đại diện cho một giao dịch thanh toán.
 */
public class Transaction {

    private Long id;
    private String transactionCode;
    private Double amount;
    private String currency;
    private String type;

    public Transaction() {}

    public Transaction(Long id, String transactionCode, Double amount, String currency, String type) {
        this.id = id;
        this.transactionCode = transactionCode;
        this.amount = amount;
        this.currency = currency;
        this.type = type;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTransactionCode() { return transactionCode; }
    public void setTransactionCode(String transactionCode) { this.transactionCode = transactionCode; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    @Override
    public String toString() {
        return "Transaction{id=" + id + ", code='" + transactionCode + "', amount=" + amount
                + ", currency='" + currency + "', type='" + type + "'}";
    }
}
