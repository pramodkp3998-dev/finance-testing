package com.finance.service;

import com.finance.model.Transaction;
import com.finance.repository.TransactionRepository;
import com.finance.utility.TransactionValidator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Application service for creating finance transactions. */
public class TransactionService {
    private static final Logger LOGGER = LoggerFactory.getLogger(TransactionService.class);
    private final TransactionRepository transactionRepository;

    public TransactionService(TransactionRepository transactionRepository) {
        if (transactionRepository == null) {
            throw new IllegalArgumentException("TransactionRepository cannot be null");
        }
        this.transactionRepository = transactionRepository;
    }

    /**
     * Validates and persists a transaction for an authenticated user.
     *
     * @param transaction transaction to create
     * @param authenticated authentication state of the current user
     * @return the persisted transaction
     */
    public Transaction addTransaction(Transaction transaction, boolean authenticated) {
        LOGGER.debug("Validating transaction addition request");
        TransactionValidator.validate(transaction, authenticated);
        Transaction saved = transactionRepository.save(transaction);
        LOGGER.info("Transaction created successfully: {}", saved.getTransactionId());
        return saved;
    }
}
