package edu.hse.bankapp.domain;

import edu.hse.bankapp.export.ExportVisitor;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

public class BankAccount implements Exportable {
    private final UUID id;
    private String name;
    private BigDecimal balance;

    public BankAccount(UUID id, String name, BigDecimal balance) {
        this.id = Objects.requireNonNull(id, "id");
        this.name = Objects.requireNonNull(name, "name");
        this.balance = Objects.requireNonNull(balance, "balance");
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = Objects.requireNonNull(name, "name");
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = Objects.requireNonNull(balance, "balance");
    }

    @Override
    public void accept(ExportVisitor visitor) {
        visitor.visitBankAccount(this);
    }
}
