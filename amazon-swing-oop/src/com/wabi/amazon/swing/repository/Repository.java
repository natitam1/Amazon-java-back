package com.wabi.amazon.swing.repository;

import com.wabi.amazon.swing.model.Identifiable;
import java.util.List;
import java.util.Optional;

public interface Repository<T extends Identifiable> {
    T save(T entity);

    Optional<T> findById(String id);

    List<T> findAll();

    boolean deleteById(String id);
}
