package com.finance.repository;

import com.finance.model.Transaction;
import java.util.LinkedHashMap;
import java.util.Map;

/** Thread-safe in-memory implementation for standalone application use and tests. */
public class InMemoryTransactionRepository implements TransactionRepository {
    private final Map<String, Transaction> transactions = new LinkedHashMap<>();

    @Override
    public synchronized Transaction save(Transaction transaction) {
        if (transaction == null) {
            throw new IllegalArgumentException("Transaction cannot be null");
        }
        transactions.put(transaction.getTransactionId(), transaction);
        return transaction;
    }

    public synchronized int count() {
        return transactions.size();
    }
}
