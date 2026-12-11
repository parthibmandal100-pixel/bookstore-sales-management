package com.bookstore.dao;

import com.bookstore.model.Book;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface BookDAO {
    void add(Book book) throws SQLException;
    void update(Book book) throws SQLException;
    void deleteByIsbn(String isbn) throws SQLException;
    List<Book> findAll() throws SQLException;
    List<Book> search(String keyword) throws SQLException;
    Optional<Book> findByIsbn(String isbn) throws SQLException;
}
