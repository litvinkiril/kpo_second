package edu.hse.bankapp.repository;

import java.util.UUID;

@FunctionalInterface
public interface IdExtractor<T> {
    UUID getId(T entity);
}
