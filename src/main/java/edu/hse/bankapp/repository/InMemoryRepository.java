package edu.hse.bankapp.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryRepository<T> implements Repository<T> {
    private final Map<UUID, T> storage = new ConcurrentHashMap<>();
    private final IdExtractor<T> idExtractor;

    public InMemoryRepository(IdExtractor<T> idExtractor) {
        this.idExtractor = idExtractor;
    }

    @Override
    public void add(T entity) {
        storage.put(idExtractor.getId(entity), entity);
    }

    @Override
    public void update(T entity) {
        storage.put(idExtractor.getId(entity), entity);
    }

    @Override
    public void delete(UUID id) {
        storage.remove(id);
    }

    @Override
    public Optional<T> findById(UUID id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<T> findAll() {
        return new ArrayList<>(storage.values());
    }
}
