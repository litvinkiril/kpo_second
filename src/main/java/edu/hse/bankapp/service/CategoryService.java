package edu.hse.bankapp.service;

import edu.hse.bankapp.domain.Category;
import edu.hse.bankapp.domain.OperationType;
import edu.hse.bankapp.factory.DomainFactory;
import edu.hse.bankapp.repository.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class CategoryService {
    private final Repository<Category> repository;
    private final DomainFactory factory;

    public CategoryService(Repository<Category> repository, DomainFactory factory) {
        this.repository = repository;
        this.factory = factory;
    }

    public Category create(OperationType type, String name) {
        Category category = factory.createCategory(type, name);
        repository.add(category);
        return category;
    }

    public void updateName(UUID id, String name) {
        Category category = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));
        category.setName(name);
        repository.update(category);
    }

    public void delete(UUID id) {
        repository.delete(id);
    }

    public Optional<Category> findById(UUID id) {
        return repository.findById(id);
    }

    public List<Category> findAll() {
        return repository.findAll();
    }
}
