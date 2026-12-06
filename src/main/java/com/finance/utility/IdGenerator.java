package com.finance.utility;

import java.util.UUID;

/** Generates unique transaction identifiers. */
public final class IdGenerator {
    private IdGenerator() {
        // Utility class.
    }

    public static String generateTransactionId() {
        return "TXN-" + UUID.randomUUID();
    }
}
