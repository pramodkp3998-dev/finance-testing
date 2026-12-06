package com.finance.constants;

import java.math.BigDecimal;

/** Reusable limits and validation messages for transactions. */
public final class TransactionConstants {
    public static final BigDecimal MIN_AMOUNT = new BigDecimal("0.01");
    public static final BigDecimal MAX_AMOUNT = new BigDecimal("1000000");
    public static final int MAX_DESCRIPTION_LENGTH = 250;

    public static final String AMOUNT_ZERO_ERROR = "Amount must be greater than zero";
    public static final String AMOUNT_LIMIT_ERROR = "Amount cannot exceed 1,000,000";
    public static final String CATEGORY_NULL_ERROR = "Category cannot be null";
    public static final String CATEGORY_BLANK_ERROR = "Category cannot be blank";
    public static final String AUTH_ERROR = "User must be authenticated";
    public static final String DESCRIPTION_LENGTH_ERROR =
            "Description cannot exceed 250 characters";

    private TransactionConstants() {
        // Utility class.
    }
}
