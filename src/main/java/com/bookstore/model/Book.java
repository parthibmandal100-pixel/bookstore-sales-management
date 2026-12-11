package com.bookstore.model;

import java.math.BigDecimal;

public class Book extends PersonRecord {
    private int bookId;
    private String isbn;
    private String title;
    private String author;
    private String category;
    private BigDecimal price;
    private int stockQuantity;

    public Book(int bookId, String isbn, String title, String author, String category,
                BigDecimal price, int stockQuantity) {
        super(title);
        this.bookId = bookId;
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.category = category;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public Book(String isbn, String title, String author, String category,
                BigDecimal price, int stockQuantity) {
        this(0, isbn, title, author, category, price, stockQuantity);
    }

    @Override
    public String getRecordType() {
        return "BOOK";
    }

    public int getBookId() { return bookId; }
    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public BigDecimal getPrice() { return price; }
    public int getStockQuantity() { return stockQuantity; }

    public void setBookId(int bookId) { this.bookId = bookId; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setCategory(String category) { this.category = category; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public void setStockQuantity(int stockQuantity) { this.stockQuantity = stockQuantity; }
}
