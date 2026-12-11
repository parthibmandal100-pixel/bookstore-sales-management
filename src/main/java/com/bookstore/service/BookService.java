package com.bookstore.service;

import com.bookstore.dao.BookDAO;
import com.bookstore.model.Book;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class BookService {
    private final BookDAO bookDAO;

    public BookService(BookDAO bookDAO) {
        this.bookDAO = bookDAO;
    }

    public void addBook(Book book) throws SQLException {
        validate(book);
        bookDAO.add(book);
    }

    public void updateBook(Book book) throws SQLException {
        validate(book);
        bookDAO.update(book);
    }

    public void deleteBook(String isbn) throws SQLException {
        if (isbn == null || isbn.isBlank()) throw new IllegalArgumentException("ISBN is required.");
        bookDAO.deleteByIsbn(isbn.trim());
    }

    public List<Book> getAllBooks() throws SQLException { return bookDAO.findAll(); }

    public List<Book> searchBooks(String keyword) throws SQLException {
        return bookDAO.search(keyword == null ? "" : keyword.trim());
    }

    public Optional<Book> getBook(String isbn) throws SQLException {
        return bookDAO.findByIsbn(isbn.trim());
    }

    private void validate(Book book) {
        if (book.getIsbn() == null || book.getIsbn().isBlank()) throw new IllegalArgumentException("ISBN is required.");
        if (book.getTitle() == null || book.getTitle().isBlank()) throw new IllegalArgumentException("Book title is required.");
        if (book.getAuthor() == null || book.getAuthor().isBlank()) throw new IllegalArgumentException("Author is required.");
        if (book.getPrice() == null || book.getPrice().signum() < 0) throw new IllegalArgumentException("Price cannot be negative.");
        if (book.getStockQuantity() < 0) throw new IllegalArgumentException("Stock cannot be negative.");
    }
}
