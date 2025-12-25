package edu.hse.bankapp.export;

import edu.hse.bankapp.domain.BankAccount;
import edu.hse.bankapp.domain.Category;
import edu.hse.bankapp.domain.Operation;

import java.util.ArrayList;
import java.util.List;

public class YamlExportVisitor implements ExportVisitor {
    private final List<String> accounts = new ArrayList<>();
    private final List<String> categories = new ArrayList<>();
    private final List<String> operations = new ArrayList<>();

    @Override
    public void visitBankAccount(BankAccount account) {
        accounts.add(String.format(
                "  - id: %s\n    name: %s\n    balance: %s",
                account.getId(),
                escape(account.getName()),
                account.getBalance()
        ));
    }

    @Override
    public void visitCategory(Category category) {
        categories.add(String.format(
                "  - id: %s\n    type: %s\n    name: %s",
                category.getId(),
                category.getType(),
                escape(category.getName())
        ));
    }

    @Override
    public void visitOperation(Operation operation) {
        operations.add(String.format(
                "  - id: %s\n    type: %s\n    bankAccountId: %s\n    categoryId: %s\n" +
                        "    amount: %s\n    date: %s\n    description: %s",
                operation.getId(),
                operation.getType(),
                operation.getBankAccountId(),
                operation.getCategoryId(),
                operation.getAmount(),
                operation.getDate(),
                escape(operation.getDescription() == null ? "" : operation.getDescription())
        ));
    }

    @Override
    public String getContent() {
        StringBuilder builder = new StringBuilder();
        builder.append("accounts:\n");
        accounts.forEach(entry -> builder.append(entry).append("\n"));
        builder.append("categories:\n");
        categories.forEach(entry -> builder.append(entry).append("\n"));
        builder.append("operations:\n");
        operations.forEach(entry -> builder.append(entry).append("\n"));
        return builder.toString();
    }

    private String escape(String value) {
        if (value.contains(":")) {
            return "\"" + value.replace("\"", "\\\"") + "\"";
        }
        return value;
    }
}
