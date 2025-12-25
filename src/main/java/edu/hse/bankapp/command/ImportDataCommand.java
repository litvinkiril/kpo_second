package edu.hse.bankapp.command;

import edu.hse.bankapp.importer.ImportTemplate;
import edu.hse.bankapp.service.ImportService;

import java.nio.file.Path;

public class ImportDataCommand implements Command {
    private final ImportService importService;
    private final ImportTemplate template;
    private final Path path;

    public ImportDataCommand(ImportService importService, ImportTemplate template, Path path) {
        this.importService = importService;
        this.template = template;
        this.path = path;
    }

    @Override
    public void execute() {
        importService.importFrom(path, template);
    }
}
