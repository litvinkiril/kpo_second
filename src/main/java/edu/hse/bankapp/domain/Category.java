package edu.hse.bankapp.domain;

import edu.hse.bankapp.export.ExportVisitor;

import java.util.Objects;
import java.util.UUID;

public class Category implements Exportable {
    private final UUID id;
    private final OperationType type;
    private String name;

    public Category(UUID id, OperationType type, String name) {
        this.id = Objects.requireNonNull(id, "id");
        this.type = Objects.requireNonNull(type, "type");
        this.name = Objects.requireNonNull(name, "name");
    }

    public UUID getId() {
        return id;
    }

    public OperationType getType() {
        return type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = Objects.requireNonNull(name, "name");
    }

    @Override
    public void accept(ExportVisitor visitor) {
        visitor.visitCategory(this);
    }
}
