package edu.hse.bankapp.service;

import edu.hse.bankapp.domain.BankAccount;
import edu.hse.bankapp.factory.DomainFactory;
import edu.hse.bankapp.repository.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class BankAccountService {
    private final Repository<BankAccount> repository;
    private final DomainFactory factory;

    public BankAccountService(Repository<BankAccount> repository, DomainFactory factory) {
        this.repository = repository;
        this.factory = factory;
    }

    public BankAccount create(String name, BigDecimal balance) {
        BankAccount account = factory.createBankAccount(name, balance);
        repository.add(account);
        return account;
    }

    public void updateName(UUID id, String name) {
        BankAccount account = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Account not found"));
        account.setName(name);
        repository.update(account);
    }

    public void delete(UUID id) {
        repository.delete(id);
    }

    public Optional<BankAccount> findById(UUID id) {
        return repository.findById(id);
    }

    public List<BankAccount> findAll() {
        return repository.findAll();
    }

    public void updateBalance(UUID id, BigDecimal balance) {
        BankAccount account = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Account not found"));
        account.setBalance(balance);
        repository.update(account);
    }
}
