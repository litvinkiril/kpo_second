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

public class JsonImportTemplate extends ImportTemplate {
    @Override
    protected ImportPayload parse(String content) {
        ImportPayload payload = new ImportPayload();
        String accountsBlock = extractArray(content, "accounts");
        for (String object : splitObjects(accountsBlock)) {
            Map<String, String> fields = parseFields(object);
            payload.getAccounts().add(new BankAccount(
                    UUID.fromString(fields.get("id")),
                    fields.get("name"),
                    new BigDecimal(fields.get("balance"))
            ));
        }
        String categoriesBlock = extractArray(content, "categories");
        for (String object : splitObjects(categoriesBlock)) {
            Map<String, String> fields = parseFields(object);
            payload.getCategories().add(new Category(
                    UUID.fromString(fields.get("id")),
                    OperationType.valueOf(fields.get("type")),
                    fields.get("name")
            ));
        }
        String operationsBlock = extractArray(content, "operations");
        for (String object : splitObjects(operationsBlock)) {
            Map<String, String> fields = parseFields(object);
            payload.getOperations().add(new Operation(
                    UUID.fromString(fields.get("id")),
                    OperationType.valueOf(fields.get("type")),
                    UUID.fromString(fields.get("bankAccountId")),
                    UUID.fromString(fields.get("categoryId")),
                    new BigDecimal(fields.get("amount")),
                    LocalDate.parse(fields.get("date")),
                    fields.get("description")
            ));
        }
        return payload;
    }

    private String extractArray(String content, String key) {
        String marker = "\"" + key + "\"";
        int start = content.indexOf(marker);
        if (start < 0) {
            return "";
        }
        int bracketStart = content.indexOf('[', start);
        int bracketEnd = content.indexOf(']', bracketStart);
        if (bracketStart < 0 || bracketEnd < 0) {
            return "";
        }
        return content.substring(bracketStart + 1, bracketEnd).trim();
    }

    private String[] splitObjects(String block) {
        if (block.isEmpty()) {
            return new String[0];
        }
        String normalized = block.trim();
        if (normalized.startsWith("{")) {
            normalized = normalized.substring(1);
        }
        if (normalized.endsWith("}")) {
            normalized = normalized.substring(0, normalized.length() - 1);
        }
        return normalized.split("\\},\\{");
    }

    private Map<String, String> parseFields(String object) {
        Map<String, String> result = new HashMap<>();
        String[] pairs = object.split(",");
        for (String pair : pairs) {
            String[] parts = pair.split(":", 2);
            if (parts.length < 2) {
                continue;
            }
            String key = unquote(parts[0].trim());
            String value = unquote(parts[1].trim());
            result.put(key, value);
        }
        return result;
    }

    private String unquote(String value) {
        String cleaned = value.trim();
        if (cleaned.startsWith("\"")) {
            cleaned = cleaned.substring(1);
        }
        if (cleaned.endsWith("\"")) {
            cleaned = cleaned.substring(0, cleaned.length() - 1);
        }
        return cleaned.replace("\\\"", "\"");
    }
}
