package com.wabi.amazon.swing.repository;

import com.wabi.amazon.swing.model.Identifiable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public abstract class InMemoryRepository<T extends Identifiable> implements Repository<T> {
    private final Map<String, T> store = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(1);

    protected abstract String prefix();

    @Override
    public T save(T entity) {
        if (entity.getId() == null || entity.getId().isBlank()) {
            entity.setId(prefix() + "-" + sequence.getAndIncrement());
        }
        store.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public Optional<T> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<T> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public boolean deleteById(String id) {
        return store.remove(id) != null;
    }

    protected List<T> snapshot() {
        return new ArrayList<>(store.values());
    }
}
