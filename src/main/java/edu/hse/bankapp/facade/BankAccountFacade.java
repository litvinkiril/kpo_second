package edu.hse.bankapp.facade;

import edu.hse.bankapp.domain.BankAccount;
import edu.hse.bankapp.service.BankAccountService;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class BankAccountFacade {
    private final BankAccountService service;

    public BankAccountFacade(BankAccountService service) {
        this.service = service;
    }

    public BankAccount createAccount(String name, BigDecimal balance) {
        return service.create(name, balance);
    }

    public void renameAccount(UUID id, String name) {
        service.updateName(id, name);
    }

    public void deleteAccount(UUID id) {
        service.delete(id);
    }

    public Optional<BankAccount> getAccount(UUID id) {
        return service.findById(id);
    }

    public List<BankAccount> listAccounts() {
        return service.findAll();
    }
}
