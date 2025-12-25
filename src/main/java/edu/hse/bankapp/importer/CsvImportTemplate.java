package edu.hse.bankapp.importer;

import edu.hse.bankapp.domain.BankAccount;
import edu.hse.bankapp.domain.Category;
import edu.hse.bankapp.domain.Operation;
import edu.hse.bankapp.domain.OperationType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class CsvImportTemplate extends ImportTemplate {
    @Override
    protected ImportPayload parse(String content) {
        ImportPayload payload = new ImportPayload();
        String[] lines = content.split("\r?\n");
        String section = "";
        for (String line : lines) {
            if (line.isBlank()) {
                continue;
            }
            if (line.startsWith("#")) {
                section = line.substring(1).trim();
                continue;
            }
            if (line.startsWith("id,")) {
                continue;
            }
            List<String> fields = splitCsv(line);
            switch (section) {
                case "accounts" -> payload.getAccounts().add(new BankAccount(
                        UUID.fromString(fields.get(0)),
                        fields.get(1),
                        new BigDecimal(fields.get(2))
                ));
                case "categories" -> payload.getCategories().add(new Category(
                        UUID.fromString(fields.get(0)),
                        OperationType.valueOf(fields.get(1)),
                        fields.get(2)
                ));
                case "operations" -> payload.getOperations().add(new Operation(
                        UUID.fromString(fields.get(0)),
                        OperationType.valueOf(fields.get(1)),
                        UUID.fromString(fields.get(2)),
                        UUID.fromString(fields.get(3)),
                        new BigDecimal(fields.get(4)),
                        LocalDate.parse(fields.get(5)),
                        fields.size() > 6 ? fields.get(6) : ""
                ));
                default -> {
                }
            }
        }
        return payload;
    }

    private List<String> splitCsv(String line) {
        List<String> fields = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;
        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);
            if (ch == '"') {
                inQuotes = !inQuotes;
                continue;
            }
            if (ch == ',' && !inQuotes) {
                fields.add(current.toString());
                current.setLength(0);
                continue;
            }
            current.append(ch);
        }
        fields.add(current.toString());
        return fields;
    }
}
