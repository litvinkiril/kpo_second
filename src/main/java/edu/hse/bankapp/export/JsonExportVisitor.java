package edu.hse.bankapp.export;

import edu.hse.bankapp.domain.BankAccount;
import edu.hse.bankapp.domain.Category;
import edu.hse.bankapp.domain.Operation;

import java.util.ArrayList;
import java.util.List;

public class JsonExportVisitor implements ExportVisitor {
    private final List<String> accounts = new ArrayList<>();
    private final List<String> categories = new ArrayList<>();
    private final List<String> operations = new ArrayList<>();

    @Override
    public void visitBankAccount(BankAccount account) {
        accounts.add(String.format(
                "{\"id\":\"%s\",\"name\":\"%s\",\"balance\":\"%s\"}",
                account.getId(),
                escape(account.getName()),
                account.getBalance()
        ));
    }

    @Override
    public void visitCategory(Category category) {
        categories.add(String.format(
                "{\"id\":\"%s\",\"type\":\"%s\",\"name\":\"%s\"}",
                category.getId(),
                category.getType(),
                escape(category.getName())
        ));
    }

    @Override
    public void visitOperation(Operation operation) {
        operations.add(String.format(
                "{\"id\":\"%s\",\"type\":\"%s\",\"bankAccountId\":\"%s\"," +
                        "\"categoryId\":\"%s\",\"amount\":\"%s\",\"date\":\"%s\",\"description\":\"%s\"}",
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
        return "{\n" +
                "  \"accounts\": [" + String.join(",", accounts) + "],\n" +
                "  \"categories\": [" + String.join(",", categories) + "],\n" +
                "  \"operations\": [" + String.join(",", operations) + "]\n" +
                "}";
    }

    private String escape(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
