package edu.hse.bankapp.facade;

import edu.hse.bankapp.domain.Category;
import edu.hse.bankapp.domain.OperationType;
import edu.hse.bankapp.service.CategoryService;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class CategoryFacade {
    private final CategoryService service;

    public CategoryFacade(CategoryService service) {
        this.service = service;
    }

    public Category createCategory(OperationType type, String name) {
        return service.create(type, name);
    }

    public void renameCategory(UUID id, String name) {
        service.updateName(id, name);
    }

    public void deleteCategory(UUID id) {
        service.delete(id);
    }

    public Optional<Category> getCategory(UUID id) {
        return service.findById(id);
    }

    public List<Category> listCategories() {
        return service.findAll();
    }
}
