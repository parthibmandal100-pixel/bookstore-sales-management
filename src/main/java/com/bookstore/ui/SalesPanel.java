package com.bookstore.ui;

import com.bookstore.service.SaleService;
import javax.swing.*;
import java.awt.*;

public class SalesPanel extends JPanel {
    private final SaleService service;
    private final JTextField isbn = new JTextField(22);
    private final JTextField quantity = new JTextField(8);

    public SalesPanel(SaleService service) {
        this.service = service;
        setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 8, 8, 8);
        c.anchor = GridBagConstraints.WEST;

        JLabel heading = new JLabel("Record Book Sale");
        heading.setFont(new Font("SansSerif", Font.BOLD, 20));
        c.gridx = 0; c.gridy = 0; c.gridwidth = 2; add(heading, c);
        c.gridwidth = 1;
        c.gridx = 0; c.gridy = 1; add(new JLabel("Book ISBN:"), c);
        c.gridx = 1; add(isbn, c);
        c.gridx = 0; c.gridy = 2; add(new JLabel("Quantity:"), c);
        c.gridx = 1; add(quantity, c);

        JButton sell = new JButton("Complete Sale");
        c.gridx = 1; c.gridy = 3; add(sell, c);
        JLabel note = new JLabel("Stock is checked and reduced automatically after a successful sale.");
        c.gridx = 0; c.gridy = 4; c.gridwidth = 2; add(note, c);

        sell.addActionListener(e -> {
            try {
                int qty = Integer.parseInt(quantity.getText().trim());
                service.sellBook(isbn.getText().trim(), qty);
                JOptionPane.showMessageDialog(this, "Sale recorded. Inventory has been updated.",
                        "Sale completed", JOptionPane.INFORMATION_MESSAGE);
                isbn.setText(""); quantity.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Quantity must be a whole number.",
                        "Invalid input", JOptionPane.WARNING_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Sale failed", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
