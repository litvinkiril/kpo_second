package edu.hse.bankapp.command;

import edu.hse.bankapp.service.BalanceRecalculator;

import java.util.UUID;

public class RecalculateBalanceCommand implements Command {
    private final BalanceRecalculator recalculator;
    private final UUID accountId;

    public RecalculateBalanceCommand(BalanceRecalculator recalculator, UUID accountId) {
        this.recalculator = recalculator;
        this.accountId = accountId;
    }

    @Override
    public void execute() {
        recalculator.recalculate(accountId);
    }
}
