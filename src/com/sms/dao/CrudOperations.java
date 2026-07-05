package com.sms.dao;

import java.util.List;

/**
 * Generic CRUD contract implemented by every DAO.
 * Using a generic interface means Main.java can treat every DAO
 * uniformly, and adding a new entity later just means implementing
 * this interface - a clean example of programming to an abstraction.
 *
 * @param <T> the model type (Student, Course, Enrollment...)
 */
public interface CrudOperations<T> {
    T create(T item);
    T getById(int id);
    List<T> getAll();
    boolean update(T item);
    boolean delete(int id);
}
