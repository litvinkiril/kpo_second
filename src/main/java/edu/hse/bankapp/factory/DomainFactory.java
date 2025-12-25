package edu.hse.bankapp.factory;

import edu.hse.bankapp.domain.BankAccount;
import edu.hse.bankapp.domain.Category;
import edu.hse.bankapp.domain.Operation;
import edu.hse.bankapp.domain.OperationType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public class DomainFactory {
    public BankAccount createBankAccount(String name, BigDecimal balance) {
        validateAmount(balance);
        return new BankAccount(UUID.randomUUID(), name, balance);
    }

    public Category createCategory(OperationType type, String name) {
        return new Category(UUID.randomUUID(), type, name);
    }

    public Operation createOperation(OperationType type,
                                     UUID bankAccountId,
                                     UUID categoryId,
                                     BigDecimal amount,
                                     LocalDate date,
                                     String description) {
        validateAmount(amount);
        return new Operation(UUID.randomUUID(), type, bankAccountId, categoryId, amount, date, description);
    }

    private void validateAmount(BigDecimal amount) {
        if (amount.signum() < 0) {
            throw new IllegalArgumentException("Amount must be non-negative");
        }
    }
}
