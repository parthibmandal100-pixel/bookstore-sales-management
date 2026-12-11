package com.bookstore.ui;

import com.bookstore.model.Book;
import com.bookstore.service.BookService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;

public class BookPanel extends JPanel {
    private final BookService service;
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ISBN", "Title", "Author", "Category", "Price", "Stock"}, 0) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };
    private final JTable table = new JTable(model);
    private final JTextField isbn = new JTextField(14);
    private final JTextField title = new JTextField(14);
    private final JTextField author = new JTextField(14);
    private final JTextField category = new JTextField(14);
    private final JTextField price = new JTextField(8);
    private final JTextField stock = new JTextField(6);
    private final JTextField search = new JTextField(18);

    public BookPanel(BookService service) {
        this.service = service;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JPanel form = new JPanel(new GridLayout(2, 6, 8, 6));
        form.add(new JLabel("ISBN")); form.add(new JLabel("Title")); form.add(new JLabel("Author"));
        form.add(new JLabel("Category")); form.add(new JLabel("Price")); form.add(new JLabel("Stock"));
        form.add(isbn); form.add(title); form.add(author); form.add(category); form.add(price); form.add(stock);

        JButton add = new JButton("Add Book");
        JButton update = new JButton("Update Selected");
        JButton delete = new JButton("Delete Selected");
        JButton clear = new JButton("Clear");
        JButton refresh = new JButton("Refresh");
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT));
        actions.add(add); actions.add(update); actions.add(delete); actions.add(clear); actions.add(refresh);

        JPanel top = new JPanel(new BorderLayout(6, 8));
        top.add(form, BorderLayout.NORTH);
        top.add(actions, BorderLayout.CENTER);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton find = new JButton("Search");
        searchPanel.add(new JLabel("Search ISBN / title / author / category:"));
        searchPanel.add(search); searchPanel.add(find);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(searchPanel, BorderLayout.SOUTH);

        add.addActionListener(e -> runAction(() -> {
            service.addBook(readForm());
            refreshTable();
            clearForm();
            info("Book added successfully.");
        }));
        update.addActionListener(e -> runAction(() -> {
            service.updateBook(readForm());
            refreshTable();
            info("Book updated successfully.");
        }));
        delete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { warn("Select a book row first."); return; }
            String selectedIsbn = model.getValueAt(row, 0).toString();
            if (JOptionPane.showConfirmDialog(this, "Delete book " + selectedIsbn + "?", "Confirm",
                    JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                runAction(() -> { service.deleteBook(selectedIsbn); refreshTable(); clearForm(); });
            }
        });
        clear.addActionListener(e -> clearForm());
        refresh.addActionListener(e -> runAction(this::refreshTable));
        find.addActionListener(e -> runAction(() -> loadRows(service.searchBooks(search.getText()))));
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
                int r = table.getSelectedRow();
                isbn.setText(model.getValueAt(r,0).toString());
                title.setText(model.getValueAt(r,1).toString());
                author.setText(model.getValueAt(r,2).toString());
                category.setText(model.getValueAt(r,3).toString());
                price.setText(model.getValueAt(r,4).toString());
                stock.setText(model.getValueAt(r,5).toString());
                isbn.setEditable(false);
            }
        });
        runAction(this::refreshTable);
    }

    private Book readForm() {
        try {
            return new Book(isbn.getText().trim(), title.getText().trim(), author.getText().trim(),
                    category.getText().trim(), new BigDecimal(price.getText().trim()),
                    Integer.parseInt(stock.getText().trim()));
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Enter a valid numeric price and stock quantity.");
        }
    }

    private void refreshTable() throws Exception { loadRows(service.getAllBooks()); }
    private void loadRows(java.util.List<Book> books) {
        model.setRowCount(0);
        for (Book b : books) model.addRow(new Object[]{b.getIsbn(), b.getTitle(), b.getAuthor(),
                b.getCategory(), b.getPrice(), b.getStockQuantity()});
    }
    private void clearForm() {
        isbn.setEditable(true);
        isbn.setText(""); title.setText(""); author.setText(""); category.setText(""); price.setText(""); stock.setText("");
        table.clearSelection();
    }
    private void runAction(CheckedAction action) {
        try { action.run(); } catch (Exception ex) { warn(ex.getMessage()); }
    }
    private void info(String message) { JOptionPane.showMessageDialog(this, message, "Success", JOptionPane.INFORMATION_MESSAGE); }
    private void warn(String message) { JOptionPane.showMessageDialog(this, message, "Notice", JOptionPane.WARNING_MESSAGE); }
    @FunctionalInterface private interface CheckedAction { void run() throws Exception; }
}
