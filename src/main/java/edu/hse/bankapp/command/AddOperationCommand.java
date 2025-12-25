package edu.hse.bankapp.command;

import edu.hse.bankapp.domain.Operation;
import edu.hse.bankapp.domain.OperationType;
import edu.hse.bankapp.facade.OperationFacade;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public class AddOperationCommand implements Command {
    private final OperationFacade facade;
    private final OperationType type;
    private final UUID bankAccountId;
    private final UUID categoryId;
    private final BigDecimal amount;
    private final LocalDate date;
    private final String description;
    private Operation created;

    public AddOperationCommand(OperationFacade facade,
                               OperationType type,
                               UUID bankAccountId,
                               UUID categoryId,
                               BigDecimal amount,
                               LocalDate date,
                               String description) {
        this.facade = facade;
        this.type = type;
        this.bankAccountId = bankAccountId;
        this.categoryId = categoryId;
        this.amount = amount;
        this.date = date;
        this.description = description;
    }

    @Override
    public void execute() {
        created = facade.addOperation(type, bankAccountId, categoryId, amount, date, description);
    }

    public Operation getCreated() {
        return created;
    }
}
