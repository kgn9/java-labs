package com.kgn.dao;

import java.util.Collection;

public interface Dao<T> {
    T save(T entity);
    void deleteById(long id);
    void deleteByEntity(T entity);
    void deleteAll();
    T update(T entity);
    T getById(long id);
    Collection<T> getAll();
}