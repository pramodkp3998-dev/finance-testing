package com.finance.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

/** Immutable representation of a finance transaction. */
public final class Transaction {
    private final String transactionId;
    private final BigDecimal amount;
    private final String category;
    private final String description;
    private final LocalDate transactionDate;

    public Transaction(String transactionId, BigDecimal amount, String category,
                       String description, LocalDate transactionDate) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.category = category;
        this.description = description;
        this.transactionDate = transactionDate;
    }

    public String getTransactionId() { return transactionId; }
    public BigDecimal getAmount() { return amount; }
    public String getCategory() { return category; }
    public String getDescription() { return description; }
    public LocalDate getTransactionDate() { return transactionDate; }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Transaction that)) return false;
        return Objects.equals(transactionId, that.transactionId)
                && Objects.equals(amount, that.amount)
                && Objects.equals(category, that.category)
                && Objects.equals(description, that.description)
                && Objects.equals(transactionDate, that.transactionDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(transactionId, amount, category, description, transactionDate);
    }

    @Override
    public String toString() {
        return "Transaction{" + "transactionId='" + transactionId + '\''
                + ", amount=" + amount + ", category='" + category + '\''
                + ", description='" + description + '\''
                + ", transactionDate=" + transactionDate + '}';
    }
}
