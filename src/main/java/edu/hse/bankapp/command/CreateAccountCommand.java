package edu.hse.bankapp.command;

import edu.hse.bankapp.domain.BankAccount;
import edu.hse.bankapp.facade.BankAccountFacade;

import java.math.BigDecimal;

public class CreateAccountCommand implements Command {
    private final BankAccountFacade facade;
    private final String name;
    private final BigDecimal balance;
    private BankAccount created;

    public CreateAccountCommand(BankAccountFacade facade, String name, BigDecimal balance) {
        this.facade = facade;
        this.name = name;
        this.balance = balance;
    }

    @Override
    public void execute() {
        created = facade.createAccount(name, balance);
    }

    public BankAccount getCreated() {
        return created;
    }
}
