package com.bookstore.dao;

import com.bookstore.model.Sale;
import java.sql.SQLException;
import java.util.List;

public interface SaleDAO {
    void recordSale(String isbn, int quantity) throws SQLException;
    List<Sale> findAll() throws SQLException;
}
