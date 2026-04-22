package com.example.starsgallery.dao;

import java.util.List;

/**
 * Interface de base pour les opérations de données.
 * @param <T> Le type d'objet géré.
 */
public interface IRepository<T> {
    void add(T item);
    boolean edit(T item);
    void remove(T item);
    T getById(int id);
    List<T> getAll();
}
