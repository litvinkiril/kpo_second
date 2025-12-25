package edu.hse.bankapp.command;

import edu.hse.bankapp.domain.Category;
import edu.hse.bankapp.domain.OperationType;
import edu.hse.bankapp.facade.CategoryFacade;

public class CreateCategoryCommand implements Command {
    private final CategoryFacade facade;
    private final OperationType type;
    private final String name;
    private Category created;

    public CreateCategoryCommand(CategoryFacade facade, OperationType type, String name) {
        this.facade = facade;
        this.type = type;
        this.name = name;
    }

    @Override
    public void execute() {
        created = facade.createCategory(type, name);
    }

    public Category getCreated() {
        return created;
    }
}
