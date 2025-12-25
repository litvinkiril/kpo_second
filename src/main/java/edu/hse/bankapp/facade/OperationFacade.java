package edu.hse.bankapp.facade;

import edu.hse.bankapp.domain.Operation;
import edu.hse.bankapp.domain.OperationType;
import edu.hse.bankapp.service.OperationService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class OperationFacade {
    private final OperationService service;

    public OperationFacade(OperationService service) {
        this.service = service;
    }

    public Operation addOperation(OperationType type,
                                  UUID bankAccountId,
                                  UUID categoryId,
                                  BigDecimal amount,
                                  LocalDate date,
                                  String description) {
        return service.create(type, bankAccountId, categoryId, amount, date, description);
    }

    public void deleteOperation(UUID id) {
        service.delete(id);
    }

    public List<Operation> listOperations() {
        return service.findAll();
    }
}
