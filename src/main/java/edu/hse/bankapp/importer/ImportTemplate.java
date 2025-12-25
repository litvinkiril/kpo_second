package edu.hse.bankapp.importer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public abstract class ImportTemplate {
    public ImportPayload importFrom(Path path) {
        try {
            String content = Files.readString(path);
            return parse(content);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to read file", e);
        }
    }

    protected abstract ImportPayload parse(String content);
}
