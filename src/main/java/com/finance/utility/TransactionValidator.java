package com.finance.utility;

import com.finance.constants.TransactionConstants;
import com.finance.exception.ValidationException;
import com.finance.model.Transaction;

/** Centralizes reusable transaction business validation rules. */
public final class TransactionValidator {
    private TransactionValidator() {
        // Utility class.
    }

    public static void validate(Transaction transaction, boolean authenticated) {
        if (!authenticated) {
            throw new ValidationException(TransactionConstants.AUTH_ERROR);
        }
        if (transaction == null) {
            throw new ValidationException("Transaction cannot be null");
        }
        if (transaction.getAmount() == null || transaction.getAmount().signum() <= 0) {
            throw new ValidationException(TransactionConstants.AMOUNT_ZERO_ERROR);
        }
        if (transaction.getAmount().compareTo(TransactionConstants.MAX_AMOUNT) > 0) {
            throw new ValidationException(TransactionConstants.AMOUNT_LIMIT_ERROR);
        }
        if (transaction.getCategory() == null) {
            throw new ValidationException(TransactionConstants.CATEGORY_NULL_ERROR);
        }
        if (transaction.getCategory().trim().isEmpty()) {
            throw new ValidationException(TransactionConstants.CATEGORY_BLANK_ERROR);
        }
        if (transaction.getDescription() != null
                && transaction.getDescription().length() > TransactionConstants.MAX_DESCRIPTION_LENGTH) {
            throw new ValidationException(TransactionConstants.DESCRIPTION_LENGTH_ERROR);
        }
    }
}
