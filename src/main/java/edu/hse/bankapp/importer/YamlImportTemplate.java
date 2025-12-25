package edu.hse.bankapp.importer;

import edu.hse.bankapp.domain.BankAccount;
import edu.hse.bankapp.domain.Category;
import edu.hse.bankapp.domain.Operation;
import edu.hse.bankapp.domain.OperationType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class YamlImportTemplate extends ImportTemplate {
    @Override
    protected ImportPayload parse(String content) {
        ImportPayload payload = new ImportPayload();
        String[] lines = content.split("\r?\n");
        String section = "";
        Map<String, String> current = new HashMap<>();
        for (String line : lines) {
            if (line.isBlank()) {
                continue;
            }
            if (!line.startsWith(" ") && line.endsWith(":")) {
                section = line.substring(0, line.length() - 1).trim();
                continue;
            }
            if (line.trim().startsWith("- ")) {
                if (!current.isEmpty()) {
                    flush(section, current, payload);
                    current.clear();
                }
                line = line.trim().substring(2);
                String[] parts = line.split(":", 2);
                current.put(parts[0].trim(), unquote(parts[1].trim()));
            } else if (line.contains(":")) {
                String[] parts = line.trim().split(":", 2);
                current.put(parts[0].trim(), unquote(parts[1].trim()));
            }
        }
        if (!current.isEmpty()) {
            flush(section, current, payload);
        }
        return payload;
    }

    private void flush(String section, Map<String, String> fields, ImportPayload payload) {
        switch (section) {
            case "accounts" -> payload.getAccounts().add(new BankAccount(
                    UUID.fromString(fields.get("id")),
                    fields.get("name"),
                    new BigDecimal(fields.get("balance"))
            ));
            case "categories" -> payload.getCategories().add(new Category(
                    UUID.fromString(fields.get("id")),
                    OperationType.valueOf(fields.get("type")),
                    fields.get("name")
            ));
            case "operations" -> payload.getOperations().add(new Operation(
                    UUID.fromString(fields.get("id")),
                    OperationType.valueOf(fields.get("type")),
                    UUID.fromString(fields.get("bankAccountId")),
                    UUID.fromString(fields.get("categoryId")),
                    new BigDecimal(fields.get("amount")),
                    LocalDate.parse(fields.get("date")),
                    fields.get("description")
            ));
            default -> {
            }
        }
    }

    private String unquote(String value) {
        if (value.startsWith("\"") && value.endsWith("\"")) {
            return value.substring(1, value.length() - 1).replace("\\\"", "\"");
        }
        return value;
    }
}
