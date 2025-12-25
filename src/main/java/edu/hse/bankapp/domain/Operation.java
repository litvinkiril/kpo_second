package edu.hse.bankapp.domain;

import edu.hse.bankapp.export.ExportVisitor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

public class Operation implements Exportable {
    private final UUID id;
    private final OperationType type;
    private final UUID bankAccountId;
    private final UUID categoryId;
    private final BigDecimal amount;
    private final LocalDate date;
    private final String description;

    public Operation(UUID id,
                     OperationType type,
                     UUID bankAccountId,
                     UUID categoryId,
                     BigDecimal amount,
                     LocalDate date,
                     String description) {
        this.id = Objects.requireNonNull(id, "id");
        this.type = Objects.requireNonNull(type, "type");
        this.bankAccountId = Objects.requireNonNull(bankAccountId, "bankAccountId");
        this.categoryId = Objects.requireNonNull(categoryId, "categoryId");
        this.amount = Objects.requireNonNull(amount, "amount");
        this.date = Objects.requireNonNull(date, "date");
        this.description = description;
    }

    public UUID getId() {
        return id;
    }

    public OperationType getType() {
        return type;
    }

    public UUID getBankAccountId() {
        return bankAccountId;
    }

    public UUID getCategoryId() {
        return categoryId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public void accept(ExportVisitor visitor) {
        visitor.visitOperation(this);
    }
}
