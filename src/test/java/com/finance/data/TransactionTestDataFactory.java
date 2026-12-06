package com.finance.data;

import com.finance.model.Transaction;
import com.finance.utility.IdGenerator;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Centralized creation of consistent test fixtures. */
public final class TransactionTestDataFactory {
    public static final LocalDate TEST_DATE = LocalDate.of(2026, 12, 6);

    private TransactionTestDataFactory() {
        // Utility class.
    }

    public static Transaction transaction(BigDecimal amount) {
        return transaction(amount, "Groceries", "Weekly grocery purchase");
    }

    public static Transaction transaction(BigDecimal amount, String category, String description) {
        return new Transaction(IdGenerator.generateTransactionId(), amount, category,
                description, TEST_DATE);
    }

    public static Transaction validTransaction() {
        return transaction(new BigDecimal("125.50"));
    }
}
