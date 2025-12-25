package edu.hse.bankapp.facade;

import edu.hse.bankapp.service.AnalyticsService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

public class AnalyticsFacade {
    private final AnalyticsService service;

    public AnalyticsFacade(AnalyticsService service) {
        this.service = service;
    }

    public BigDecimal incomeExpenseDifference(LocalDate from, LocalDate to) {
        return service.incomeExpenseDifference(from, to);
    }

    public Map<String, BigDecimal> groupByCategory(LocalDate from, LocalDate to) {
        return service.groupByCategory(from, to);
    }
}
