package com.bookstore.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Sale {
    private final int saleId;
    private final String isbn;
    private final String bookTitle;
    private final int quantity;
    private final BigDecimal unitPrice;
    private final BigDecimal totalAmount;
    private final LocalDateTime saleDate;

    public Sale(int saleId, String isbn, String bookTitle, int quantity,
                BigDecimal unitPrice, BigDecimal totalAmount, LocalDateTime saleDate) {
        this.saleId = saleId;
        this.isbn = isbn;
        this.bookTitle = bookTitle;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.totalAmount = totalAmount;
        this.saleDate = saleDate;
    }

    public int getSaleId() { return saleId; }
    public String getIsbn() { return isbn; }
    public String getBookTitle() { return bookTitle; }
    public int getQuantity() { return quantity; }
    public BigDecimal getUnitPrice() { return unitPrice; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public LocalDateTime getSaleDate() { return saleDate; }
}
