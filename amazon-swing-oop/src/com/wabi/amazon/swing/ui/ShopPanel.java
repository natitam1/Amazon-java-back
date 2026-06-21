package com.wabi.amazon.swing.ui;

import com.wabi.amazon.swing.app.AppContext;
import com.wabi.amazon.swing.model.Product;
import com.wabi.amazon.swing.util.Money;
import java.awt.BorderLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.SpinnerNumberModel;
import javax.swing.table.DefaultTableModel;

public class ShopPanel extends JPanel implements Refreshable {
    private final AppContext context;
    private final DefaultTableModel model;
    private final JTable table;
    private final JSpinner quantitySpinner = new JSpinner(new SpinnerNumberModel(1, 1, 99, 1));
    private List<Product> products;

    public ShopPanel(AppContext context) {
        super(new BorderLayout());
        this.context = context;
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        model = new DefaultTableModel(new Object[]{"Title", "Description", "Price"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(model);
        table.setRowHeight(24);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel controls = new JPanel();
        controls.add(new JLabel("Quantity"));
        controls.add(quantitySpinner);
        JButton addButton = new JButton("Add to Cart");
        addButton.addActionListener(e -> addToCart());
        controls.add(addButton);
        add(controls, BorderLayout.SOUTH);

        refresh();
    }

    @Override
    public void refresh() {
        products = context.getProductService().list();
        model.setRowCount(0);
        for (Product product : products) {
            model.addRow(new Object[]{product.getTitle(), product.getDescription(), Money.format(product.getPrice())});
        }
    }

    private void addToCart() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select a product first");
            return;
        }
        Product product = products.get(row);
        int quantity = (Integer) quantitySpinner.getValue();
        context.getCartService().add(product, quantity);
        JOptionPane.showMessageDialog(this, quantity + " x " + product.getTitle() + " added to cart");
    }
}
