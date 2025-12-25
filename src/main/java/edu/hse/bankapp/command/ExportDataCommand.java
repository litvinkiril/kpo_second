package edu.hse.bankapp.command;

import edu.hse.bankapp.export.ExportVisitor;
import edu.hse.bankapp.service.ExportService;

import java.nio.file.Path;

public class ExportDataCommand implements Command {
    private final ExportService exportService;
    private final ExportVisitor visitor;
    private final Path path;

    public ExportDataCommand(ExportService exportService, ExportVisitor visitor, Path path) {
        this.exportService = exportService;
        this.visitor = visitor;
        this.path = path;
    }

    @Override
    public void execute() {
        exportService.exportTo(path, visitor);
    }
}
