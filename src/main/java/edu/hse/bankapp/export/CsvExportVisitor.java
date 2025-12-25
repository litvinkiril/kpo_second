package edu.hse.bankapp.export;

import edu.hse.bankapp.domain.BankAccount;
import edu.hse.bankapp.domain.Category;
import edu.hse.bankapp.domain.Operation;

import java.util.ArrayList;
import java.util.List;

public class CsvExportVisitor implements ExportVisitor {
    private final List<String> accounts = new ArrayList<>();
    private final List<String> categories = new ArrayList<>();
    private final List<String> operations = new ArrayList<>();

    @Override
    public void visitBankAccount(BankAccount account) {
        accounts.add(String.join(",",
                account.getId().toString(),
                escape(account.getName()),
                account.getBalance().toString()
        ));
    }

    @Override
    public void visitCategory(Category category) {
        categories.add(String.join(",",
                category.getId().toString(),
                category.getType().toString(),
                escape(category.getName())
        ));
    }

    @Override
    public void visitOperation(Operation operation) {
        operations.add(String.join(",",
                operation.getId().toString(),
                operation.getType().toString(),
                operation.getBankAccountId().toString(),
                operation.getCategoryId().toString(),
                operation.getAmount().toString(),
                operation.getDate().toString(),
                escape(operation.getDescription() == null ? "" : operation.getDescription())
        ));
    }

    @Override
    public String getContent() {
        StringBuilder builder = new StringBuilder();
        builder.append("#accounts\n");
        builder.append("id,name,balance\n");
        accounts.forEach(line -> builder.append(line).append("\n"));
        builder.append("#categories\n");
        builder.append("id,type,name\n");
        categories.forEach(line -> builder.append(line).append("\n"));
        builder.append("#operations\n");
        builder.append("id,type,bank_account_id,category_id,amount,date,description\n");
        operations.forEach(line -> builder.append(line).append("\n"));
        return builder.toString();
    }

    private String escape(String value) {
        if (value.contains(",") || value.contains("\"")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }
}
