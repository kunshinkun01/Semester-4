package com.stis.siakad.repository;

import java.util.List;

public interface IRepository<T> {
    void save(T item);
    void update(T item);
    void delete(String id);
    List<T> findAll();
}
