package edu.hse.bankapp.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface Repository<T> {
    void add(T entity);

    void update(T entity);

    void delete(UUID id);

    Optional<T> findById(UUID id);

    List<T> findAll();
}
