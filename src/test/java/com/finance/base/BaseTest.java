package com.finance.base;

import com.finance.repository.TransactionRepository;
import com.finance.service.TransactionService;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.extension.ExtendWith;

/** Shared setup and Mockito configuration for transaction service tests. */
@ExtendWith(MockitoExtension.class)
public abstract class BaseTest {
    @Mock
    protected TransactionRepository transactionRepository;

    protected TransactionService transactionService;

    @BeforeEach
    void setUpBaseTest() {
        transactionService = new TransactionService(transactionRepository);
    }
}
