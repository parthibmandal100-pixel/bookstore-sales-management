package com.bookstore.service;

import com.bookstore.dao.SaleDAO;
import com.bookstore.model.Sale;
import java.sql.SQLException;
import java.util.List;

public class SaleService {
    private final SaleDAO saleDAO;

    public SaleService(SaleDAO saleDAO) {
        this.saleDAO = saleDAO;
    }

    public void sellBook(String isbn, int quantity) throws SQLException {
        if (isbn == null || isbn.isBlank()) throw new IllegalArgumentException("ISBN is required.");
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be greater than zero.");
        saleDAO.recordSale(isbn.trim(), quantity);
    }

    public List<Sale> getSalesHistory() throws SQLException {
        return saleDAO.findAll();
    }
}
