package com.bookstore.dao;

import com.bookstore.config.DatabaseConnection;
import com.bookstore.model.Sale;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MySQLSaleDAO implements SaleDAO {
    @Override
    public void recordSale(String isbn, int quantity) throws SQLException {
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be greater than zero.");
        String findSql = "SELECT title, price, stock_quantity FROM books WHERE isbn=? FOR UPDATE";
        String updateSql = "UPDATE books SET stock_quantity=stock_quantity-? WHERE isbn=?";
        String insertSql = "INSERT INTO sales(isbn,book_title,quantity,unit_price,total_amount) VALUES(?,?,?,?,?)";

        try (Connection con = DatabaseConnection.getConnection()) {
            con.setAutoCommit(false);
            try {
                String title;
                java.math.BigDecimal price;
                int stock;
                try (PreparedStatement ps = con.prepareStatement(findSql)) {
                    ps.setString(1, isbn);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) throw new SQLException("Book ISBN was not found.");
                        title = rs.getString("title");
                        price = rs.getBigDecimal("price");
                        stock = rs.getInt("stock_quantity");
                    }
                }
                if (stock < quantity) throw new SQLException("Insufficient stock. Available quantity: " + stock);

                try (PreparedStatement ps = con.prepareStatement(updateSql)) {
                    ps.setInt(1, quantity);
                    ps.setString(2, isbn);
                    ps.executeUpdate();
                }
                java.math.BigDecimal total = price.multiply(java.math.BigDecimal.valueOf(quantity));
                try (PreparedStatement ps = con.prepareStatement(insertSql)) {
                    ps.setString(1, isbn);
                    ps.setString(2, title);
                    ps.setInt(3, quantity);
                    ps.setBigDecimal(4, price);
                    ps.setBigDecimal(5, total);
                    ps.executeUpdate();
                }
                con.commit();
            } catch (Exception e) {
                con.rollback();
                if (e instanceof SQLException sqlException) throw sqlException;
                throw new SQLException("Could not complete sale: " + e.getMessage(), e);
            } finally {
                con.setAutoCommit(true);
            }
        }
    }

    @Override
    public List<Sale> findAll() throws SQLException {
        List<Sale> sales = new ArrayList<>();
        String sql = "SELECT * FROM sales ORDER BY sale_date DESC";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Timestamp timestamp = rs.getTimestamp("sale_date");
                sales.add(new Sale(rs.getInt("sale_id"), rs.getString("isbn"),
                        rs.getString("book_title"), rs.getInt("quantity"),
                        rs.getBigDecimal("unit_price"), rs.getBigDecimal("total_amount"),
                        timestamp == null ? null : timestamp.toLocalDateTime()));
            }
        }
        return sales;
    }
}
