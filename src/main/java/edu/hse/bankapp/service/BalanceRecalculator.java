package edu.hse.bankapp.service;

import edu.hse.bankapp.domain.BankAccount;
import edu.hse.bankapp.domain.Operation;
import edu.hse.bankapp.domain.OperationType;
import edu.hse.bankapp.repository.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class BalanceRecalculator {
    private final Repository<BankAccount> accountRepository;
    private final Repository<Operation> operationRepository;

    public BalanceRecalculator(Repository<BankAccount> accountRepository, Repository<Operation> operationRepository) {
        this.accountRepository = accountRepository;
        this.operationRepository = operationRepository;
    }

    public void recalculate(UUID accountId) {
        BankAccount account = accountRepository.findById(accountId)
                .orElseThrow(() -> new IllegalArgumentException("Account not found"));
        List<Operation> operations = operationRepository.findAll();
        BigDecimal balance = BigDecimal.ZERO;
        for (Operation operation : operations) {
            if (!operation.getBankAccountId().equals(accountId)) {
                continue;
            }
            balance = operation.getType() == OperationType.INCOME
                    ? balance.add(operation.getAmount())
                    : balance.subtract(operation.getAmount());
        }
        account.setBalance(balance);
        accountRepository.update(account);
    }
}
