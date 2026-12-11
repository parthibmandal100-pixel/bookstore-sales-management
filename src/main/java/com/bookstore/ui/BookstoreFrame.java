package com.bookstore.ui;

import com.bookstore.dao.MySQLBookDAO;
import com.bookstore.dao.MySQLSaleDAO;
import com.bookstore.service.BookService;
import com.bookstore.service.SaleService;
import javax.swing.*;
import java.awt.*;

public class BookstoreFrame extends JFrame {
    public BookstoreFrame() {
        setTitle("Bookstore Sales Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1050, 680);
        setMinimumSize(new Dimension(850, 550));
        setLocationRelativeTo(null);

        BookService bookService = new BookService(new MySQLBookDAO());
        SaleService saleService = new SaleService(new MySQLSaleDAO());

        JLabel heading = new JLabel("BOOKSTORE SALES MANAGEMENT SYSTEM");
        heading.setFont(new Font("SansSerif", Font.BOLD, 22));
        heading.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Book Inventory", new BookPanel(bookService));
        tabs.addTab("Record a Sale", new SalesPanel(saleService));
        tabs.addTab("Sales History", new SalesHistoryPanel(saleService));

        add(heading, BorderLayout.NORTH);
        add(tabs, BorderLayout.CENTER);
    }
}
