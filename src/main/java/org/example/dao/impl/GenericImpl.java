package org.example.dao.impl;

import org.example.dao.GenericDAO;

import java.util.List;
import java.util.Optional;

public class GenericImpl<T,ID> implements GenericDAO<T, ID> {
    @Override
    public T save(T entity) {
        return null;
    }

    @Override
    public Optional<T> findById(ID id) {
        return Optional.empty();
    }

    @Override
    public List<T> findAll() {
        return List.of();
    }

    @Override
    public boolean update(T entity) {
        return false;
    }

    @Override
    public boolean deleteById(ID id) {
        return false;
    }
}
