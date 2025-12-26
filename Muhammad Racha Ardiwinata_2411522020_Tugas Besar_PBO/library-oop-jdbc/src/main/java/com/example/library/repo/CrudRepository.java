package com.example.library.repo;

import java.util.List;
import java.util.Optional;

public interface CrudRepository<T> {
    // Create
    T create(T entity) throws Exception;

    // Read all
    List<T> findAll() throws Exception;

    // Read by id
    Optional<T> findById(int id) throws Exception;

    // Update
    boolean update(T entity) throws Exception;

    // Delete
    boolean delete(int id) throws Exception;
}
