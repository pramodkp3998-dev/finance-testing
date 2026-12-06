package com.finance.service;

import com.finance.base.BaseTest;
import com.finance.constants.TransactionConstants;
import com.finance.exception.ValidationException;
import com.finance.model.Transaction;
import com.finance.data.TransactionTestDataFactory;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@DisplayName("Add Transaction service")
class TransactionServiceTest extends BaseTest {

    @Test
    @DisplayName("Valid transaction is saved successfully")
    void shouldAddValidTransaction() {
        // Arrange
        Transaction transaction = TransactionTestDataFactory.validTransaction();
        when(transactionRepository.save(transaction)).thenReturn(transaction);

        // Act
        Transaction saved = transactionService.addTransaction(transaction, true);

        // Assert
        assertThat(saved).isEqualTo(transaction);
        verify(transactionRepository).save(transaction);
    }

    @Test
    @DisplayName("Maximum valid amount is accepted")
    void shouldAddMaximumAmountTransaction() {
        // Arrange
        Transaction transaction = TransactionTestDataFactory.transaction(
                TransactionConstants.MAX_AMOUNT);
        when(transactionRepository.save(transaction)).thenReturn(transaction);

        // Act
        Transaction saved = transactionService.addTransaction(transaction, true);

        // Assert
        assertThat(saved.getAmount()).isEqualByComparingTo("1000000");
        verify(transactionRepository).save(transaction);
    }

    @ParameterizedTest(name = "Amount {0} is rejected with {1}")
    @CsvSource({
            "0, Amount must be greater than zero",
            "-1, Amount must be greater than zero",
            "1000001, 'Amount cannot exceed 1,000,000'"
    })
    @DisplayName("Invalid amounts are rejected")
    void shouldRejectInvalidAmounts(String amount, String message) {
        // Arrange
        Transaction transaction = TransactionTestDataFactory.transaction(new BigDecimal(amount));

        // Act / Assert
        assertThatThrownBy(() -> transactionService.addTransaction(transaction, true))
                .isInstanceOf(ValidationException.class)
                .hasMessage(message);
        verify(transactionRepository, never()).save(any());
    }

    @Test
    @DisplayName("Missing category is rejected")
    void shouldRejectNullCategory() {
        // Arrange
        Transaction transaction = TransactionTestDataFactory.transaction(
                new BigDecimal("100"), null, "Test description");

        // Act / Assert
        assertThatThrownBy(() -> transactionService.addTransaction(transaction, true))
                .isInstanceOf(ValidationException.class)
                .hasMessage(TransactionConstants.CATEGORY_NULL_ERROR);
        verify(transactionRepository, never()).save(any());
    }

    @ParameterizedTest
    @CsvSource({"'', '  '"})
    @DisplayName("Blank categories are rejected")
    void shouldRejectBlankCategory(String category) {
        // Arrange
        Transaction transaction = TransactionTestDataFactory.transaction(
                new BigDecimal("100"), category, "Test description");

        // Act / Assert
        assertThatThrownBy(() -> transactionService.addTransaction(transaction, true))
                .isInstanceOf(ValidationException.class)
                .hasMessage(TransactionConstants.CATEGORY_BLANK_ERROR);
        verify(transactionRepository, never()).save(any());
    }

    @Test
    @DisplayName("Unauthorized user cannot add a transaction")
    void shouldRejectUnauthorizedUser() {
        // Arrange
        Transaction transaction = TransactionTestDataFactory.validTransaction();

        // Act / Assert
        assertThatThrownBy(() -> transactionService.addTransaction(transaction, false))
                .isInstanceOf(ValidationException.class)
                .hasMessage(TransactionConstants.AUTH_ERROR);
        verify(transactionRepository, never()).save(any());
    }

    @Test
    @DisplayName("Description longer than 250 characters is rejected")
    void shouldRejectDescriptionOverMaximumLength() {
        // Arrange
        String tooLongDescription = "A".repeat(251);
        Transaction transaction = TransactionTestDataFactory.transaction(
                new BigDecimal("100"), "Groceries", tooLongDescription);

        // Act / Assert
        assertThatThrownBy(() -> transactionService.addTransaction(transaction, true))
                .isInstanceOf(ValidationException.class)
                .hasMessage(TransactionConstants.DESCRIPTION_LENGTH_ERROR);
        verify(transactionRepository, never()).save(any());
    }
}
