package com.finance.repository;

import com.finance.model.Transaction;

/** Persistence boundary for transaction storage. */
public interface TransactionRepository {
    Transaction save(Transaction transaction);
}
