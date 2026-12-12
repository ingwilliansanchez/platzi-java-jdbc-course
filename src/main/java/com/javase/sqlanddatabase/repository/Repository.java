package com.javase.sqlanddatabase.repository;

import java.sql.SQLException;
import java.util.List;

public interface Repository <T> {

    List<T> findAll() throws SQLException; //Find all records in the database
    
    T findById(int id) throws SQLException; //Find a record by its ID in the database

    void save(T t) throws SQLException; //Insert and update a record in the database

    void delete(int id) throws SQLException; //Delete a record in the database
}
