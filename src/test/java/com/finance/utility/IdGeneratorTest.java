package com.finance.utility;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Transaction ID generator")
class IdGeneratorTest {
    @Test
    @DisplayName("Should generate unique prefixed transaction identifiers")
    void shouldGenerateUniqueIds() {
        // Arrange

        // Act
        String first = IdGenerator.generateTransactionId();
        String second = IdGenerator.generateTransactionId();

        // Assert
        assertThat(first).startsWith("TXN-").isNotEqualTo(second);
    }
}
