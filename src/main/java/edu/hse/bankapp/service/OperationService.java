package edu.hse.bankapp.service;

import edu.hse.bankapp.domain.BankAccount;
import edu.hse.bankapp.domain.Category;
import edu.hse.bankapp.domain.Operation;
import edu.hse.bankapp.domain.OperationType;
import edu.hse.bankapp.factory.DomainFactory;
import edu.hse.bankapp.repository.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class OperationService {
    private final Repository<Operation> operationRepository;
    private final Repository<BankAccount> accountRepository;
    private final Repository<Category> categoryRepository;
    private final DomainFactory factory;

    public OperationService(Repository<Operation> operationRepository,
                            Repository<BankAccount> accountRepository,
                            Repository<Category> categoryRepository,
                            DomainFactory factory) {
        this.operationRepository = operationRepository;
        this.accountRepository = accountRepository;
        this.categoryRepository = categoryRepository;
        this.factory = factory;
    }

    public Operation create(OperationType type,
                            UUID bankAccountId,
                            UUID categoryId,
                            BigDecimal amount,
                            LocalDate date,
                            String description) {
        BankAccount account = accountRepository.findById(bankAccountId)
                .orElseThrow(() -> new IllegalArgumentException("Account not found"));
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));
        if (category.getType() != type) {
            throw new IllegalArgumentException("Category type mismatch");
        }
        Operation operation = factory.createOperation(type, bankAccountId, categoryId, amount, date, description);
        operationRepository.add(operation);

        BigDecimal newBalance = type == OperationType.INCOME
                ? account.getBalance().add(amount)
                : account.getBalance().subtract(amount);
        account.setBalance(newBalance);
        accountRepository.update(account);
        return operation;
    }

    public void delete(UUID id) {
        operationRepository.delete(id);
    }

    public List<Operation> findAll() {
        return operationRepository.findAll();
    }
}
