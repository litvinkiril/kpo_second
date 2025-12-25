package edu.hse.bankapp.domain;

import edu.hse.bankapp.export.ExportVisitor;

public interface Exportable {
    void accept(ExportVisitor visitor);
}
