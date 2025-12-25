package edu.hse.bankapp.service;

import edu.hse.bankapp.domain.Category;
import edu.hse.bankapp.domain.Operation;
import edu.hse.bankapp.domain.OperationType;
import edu.hse.bankapp.repository.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class AnalyticsService {
    private final Repository<Operation> operationRepository;
    private final Repository<Category> categoryRepository;

    public AnalyticsService(Repository<Operation> operationRepository, Repository<Category> categoryRepository) {
        this.operationRepository = operationRepository;
        this.categoryRepository = categoryRepository;
    }

    public BigDecimal incomeExpenseDifference(LocalDate from, LocalDate to) {
        return operationRepository.findAll().stream()
                .filter(operation -> isWithin(operation.getDate(), from, to))
                .map(operation -> operation.getType() == OperationType.INCOME
                        ? operation.getAmount()
                        : operation.getAmount().negate())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Map<String, BigDecimal> groupByCategory(LocalDate from, LocalDate to) {
        Map<UUID, String> categoryNames = new LinkedHashMap<>();
        categoryRepository.findAll().forEach(category -> categoryNames.put(category.getId(), category.getName()));

        Map<String, BigDecimal> result = new LinkedHashMap<>();
        List<Operation> operations = operationRepository.findAll();
        for (Operation operation : operations) {
            if (!isWithin(operation.getDate(), from, to)) {
                continue;
            }
            String name = categoryNames.getOrDefault(operation.getCategoryId(), "Unknown");
            BigDecimal signed = operation.getType() == OperationType.INCOME
                    ? operation.getAmount()
                    : operation.getAmount().negate();
            result.merge(name, signed, BigDecimal::add);
        }
        return result;
    }

    private boolean isWithin(LocalDate date, LocalDate from, LocalDate to) {
        return (date.isEqual(from) || date.isAfter(from)) && (date.isEqual(to) || date.isBefore(to));
    }
}
