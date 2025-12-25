package edu.hse.bankapp.service;

import edu.hse.bankapp.domain.BankAccount;
import edu.hse.bankapp.domain.Category;
import edu.hse.bankapp.domain.Operation;
import edu.hse.bankapp.importer.ImportPayload;
import edu.hse.bankapp.importer.ImportTemplate;
import edu.hse.bankapp.repository.Repository;

import java.nio.file.Path;

public class ImportService {
    private final Repository<BankAccount> accountRepository;
    private final Repository<Category> categoryRepository;
    private final Repository<Operation> operationRepository;

    public ImportService(Repository<BankAccount> accountRepository,
                         Repository<Category> categoryRepository,
                         Repository<Operation> operationRepository) {
        this.accountRepository = accountRepository;
        this.categoryRepository = categoryRepository;
        this.operationRepository = operationRepository;
    }

    public void importFrom(Path path, ImportTemplate template) {
        ImportPayload payload = template.importFrom(path);
        payload.getAccounts().forEach(accountRepository::add);
        payload.getCategories().forEach(categoryRepository::add);
        payload.getOperations().forEach(operationRepository::add);
    }
}
