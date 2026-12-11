package com.bookstore.dao;

import com.bookstore.config.DatabaseConnection;
import com.bookstore.model.Book;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MySQLBookDAO implements BookDAO {
    @Override
    public void add(Book book) throws SQLException {
        String sql = "INSERT INTO books(isbn,title,author,category,price,stock_quantity) VALUES(?,?,?,?,?,?)";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            bindBook(ps, book);
            ps.executeUpdate();
        }
    }

    @Override
    public void update(Book book) throws SQLException {
        String sql = "UPDATE books SET title=?,author=?,category=?,price=?,stock_quantity=? WHERE isbn=?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setString(3, book.getCategory());
            ps.setBigDecimal(4, book.getPrice());
            ps.setInt(5, book.getStockQuantity());
            ps.setString(6, book.getIsbn());
            if (ps.executeUpdate() == 0) throw new SQLException("No book found with this ISBN.");
        }
    }

    @Override
    public void deleteByIsbn(String isbn) throws SQLException {
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("DELETE FROM books WHERE isbn=?")) {
            ps.setString(1, isbn);
            if (ps.executeUpdate() == 0) throw new SQLException("No book found with this ISBN.");
        }
    }

    @Override
    public List<Book> findAll() throws SQLException {
        return queryBooks("SELECT * FROM books ORDER BY title", null);
    }

    @Override
    public List<Book> search(String keyword) throws SQLException {
        String pattern = "%" + keyword + "%";
        return queryBooks("SELECT * FROM books WHERE isbn LIKE ? OR title LIKE ? OR author LIKE ? OR category LIKE ? ORDER BY title",
                pattern);
    }

    @Override
    public Optional<Book> findByIsbn(String isbn) throws SQLException {
        List<Book> result = queryBooks("SELECT * FROM books WHERE isbn=?", isbn);
        return result.stream().findFirst();
    }

    private List<Book> queryBooks(String sql, String value) throws SQLException {
        List<Book> books = new ArrayList<>();
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            if (value != null) {
                if (sql.contains("LIKE")) {
                    for (int i = 1; i <= 4; i++) ps.setString(i, value);
                } else {
                    ps.setString(1, value);
                }
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    books.add(new Book(rs.getInt("book_id"), rs.getString("isbn"),
                            rs.getString("title"), rs.getString("author"),
                            rs.getString("category"), rs.getBigDecimal("price"),
                            rs.getInt("stock_quantity")));
                }
            }
        }
        return books;
    }

    private void bindBook(PreparedStatement ps, Book book) throws SQLException {
        ps.setString(1, book.getIsbn());
        ps.setString(2, book.getTitle());
        ps.setString(3, book.getAuthor());
        ps.setString(4, book.getCategory());
        ps.setBigDecimal(5, book.getPrice());
        ps.setInt(6, book.getStockQuantity());
    }
}
