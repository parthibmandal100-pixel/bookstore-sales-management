package com.bookstore.ui;

import com.bookstore.model.Sale;
import com.bookstore.service.SaleService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.format.DateTimeFormatter;

public class SalesHistoryPanel extends JPanel {
    private final SaleService service;
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"Sale ID", "ISBN", "Book", "Quantity", "Unit Price", "Total", "Date"}, 0) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };

    public SalesHistoryPanel(SaleService service) {
        this.service = service;
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        JTable table = new JTable(model);
        JButton refresh = new JButton("Refresh Sales");
        add(refresh, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        refresh.addActionListener(e -> load());
        load();
    }

    private void load() {
        try {
            model.setRowCount(0);
            DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
            for (Sale sale : service.getSalesHistory()) {
                model.addRow(new Object[]{sale.getSaleId(), sale.getIsbn(), sale.getBookTitle(),
                        sale.getQuantity(), sale.getUnitPrice(), sale.getTotalAmount(),
                        sale.getSaleDate() == null ? "" : sale.getSaleDate().format(format)});
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Could not load sales",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
