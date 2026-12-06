package com.finance.service;

import com.finance.base.BaseTest;
import com.finance.data.TransactionTestDataFactory;
import com.finance.exception.ValidationException;
import com.finance.model.Transaction;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@DisplayName("Transaction amount boundary tests")
class TransactionBoundaryTest extends BaseTest {

    @ParameterizedTest(name = "Amount {0} should be accepted")
    @CsvSource({"1", "1000000"})
    @DisplayName("Valid boundary amounts are accepted")
    void shouldAcceptBoundaryAmounts(String amount) {
        // Arrange
        Transaction transaction = TransactionTestDataFactory.transaction(new BigDecimal(amount));
        when(transactionRepository.save(transaction)).thenReturn(transaction);

        // Act
        Transaction saved = transactionService.addTransaction(transaction, true);

        // Assert
        assertThat(saved).isEqualTo(transaction);
    }

    @ParameterizedTest(name = "Amount {0} should be rejected")
    @CsvSource({"0", "1000001"})
    @DisplayName("Invalid boundary amounts are rejected")
    void shouldRejectBoundaryAmounts(String amount) {
        // Arrange
        Transaction transaction = TransactionTestDataFactory.transaction(new BigDecimal(amount));

        // Act / Assert
        assertThatThrownBy(() -> transactionService.addTransaction(transaction, true))
                .isInstanceOf(ValidationException.class);
    }
}
