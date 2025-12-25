package edu.hse.bankapp.export;

import edu.hse.bankapp.domain.BankAccount;
import edu.hse.bankapp.domain.Category;
import edu.hse.bankapp.domain.Operation;

public interface ExportVisitor {
    void visitBankAccount(BankAccount account);

    void visitCategory(Category category);

    void visitOperation(Operation operation);

    String getContent();
}
