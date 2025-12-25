package edu.hse.bankapp.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class CachingRepositoryProxy<T> implements Repository<T> {
    private final Repository<T> delegate;
    private final IdExtractor<T> idExtractor;
    private final Map<UUID, T> cache = new ConcurrentHashMap<>();

    public CachingRepositoryProxy(Repository<T> delegate, IdExtractor<T> idExtractor) {
        this.delegate = delegate;
        this.idExtractor = idExtractor;
    }

    @Override
    public void add(T entity) {
        delegate.add(entity);
        cache.put(idExtractor.getId(entity), entity);
    }

    @Override
    public void update(T entity) {
        delegate.update(entity);
        cache.put(idExtractor.getId(entity), entity);
    }

    @Override
    public void delete(UUID id) {
        delegate.delete(id);
        cache.remove(id);
    }

    @Override
    public Optional<T> findById(UUID id) {
        T cached = cache.get(id);
        if (cached != null) {
            return Optional.of(cached);
        }
        Optional<T> found = delegate.findById(id);
        found.ifPresent(entity -> cache.put(idExtractor.getId(entity), entity));
        return found;
    }

    @Override
    public List<T> findAll() {
        List<T> all = delegate.findAll();
        all.forEach(entity -> cache.put(idExtractor.getId(entity), entity));
        return new ArrayList<>(all);
    }
}
