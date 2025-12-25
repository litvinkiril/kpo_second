package edu.hse.bankapp.service;

import edu.hse.bankapp.domain.Exportable;
import edu.hse.bankapp.export.ExportVisitor;
import edu.hse.bankapp.repository.Repository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class ExportService {
    private final List<Repository<? extends Exportable>> repositories;

    @SafeVarargs
    public ExportService(Repository<? extends Exportable>... repositories) {
        this.repositories = List.of(repositories);
    }

    public void exportTo(Path path, ExportVisitor visitor) {
        repositories.forEach(repo -> repo.findAll().forEach(item -> item.accept(visitor)));
        try {
            Files.writeString(path, visitor.getContent());
        } catch (IOException e) {
            throw new IllegalStateException("Failed to export", e);
        }
    }
}
