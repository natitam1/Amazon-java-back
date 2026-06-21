package com.wabi.amazon.swing.ui;

import com.wabi.amazon.swing.app.AppContext;
import com.wabi.amazon.swing.model.Product;
import com.wabi.amazon.swing.util.Money;
import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class AdminPanel extends JPanel implements Refreshable {
    private final AppContext context;
    private final ShopPanel shopPanel;
    private final DefaultTableModel model;
    private final JTable table;
    private final JTextField titleField = new JTextField(18);
    private final JTextField descriptionField = new JTextField(18);
    private final JTextField priceField = new JTextField(18);
    private List<Product> products;
    private String selectedId;

    public AdminPanel(AppContext context, ShopPanel shopPanel) {
        super(new BorderLayout());
        this.context = context;
        this.shopPanel = shopPanel;
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        model = new DefaultTableModel(new Object[]{"Id", "Title", "Description", "Price"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(model);
        table.setRowHeight(24);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                fillForm();
            }
        });
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(buildForm(), BorderLayout.SOUTH);

        refresh();
    }

    private JPanel buildForm() {
        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 4, 4, 4);
        c.fill = GridBagConstraints.HORIZONTAL;

        addRow(form, c, 0, "Title", titleField);
        addRow(form, c, 1, "Description", descriptionField);
        addRow(form, c, 2, "Price (e.g. 19.99)", priceField);

        JButton addButton = new JButton("Add New");
        addButton.addActionListener(e -> add());
        JButton updateButton = new JButton("Update Selected");
        updateButton.addActionListener(e -> update());
        JButton deleteButton = new JButton("Delete Selected");
        deleteButton.addActionListener(e -> delete());
        JButton clearButton = new JButton("Clear Form");
        clearButton.addActionListener(e -> clearForm());

        JPanel buttons = new JPanel();
        buttons.add(addButton);
        buttons.add(updateButton);
        buttons.add(deleteButton);
        buttons.add(clearButton);

        c.gridx = 0;
        c.gridy = 3;
        c.gridwidth = 2;
        form.add(buttons, c);
        return form;
    }

    private void addRow(JPanel form, GridBagConstraints c, int row, String label, JTextField field) {
        c.gridwidth = 1;
        c.gridx = 0;
        c.gridy = row;
        form.add(new JLabel(label), c);
        c.gridx = 1;
        form.add(field, c);
    }

    @Override
    public void refresh() {
        products = context.getProductService().list();
        model.setRowCount(0);
        for (Product product : products) {
            model.addRow(new Object[]{
                    product.getId(),
                    product.getTitle(),
                    product.getDescription(),
                    Money.format(product.getPrice())});
        }
    }

    private void fillForm() {
        int row = table.getSelectedRow();
        if (row < 0) {
            return;
        }
        Product product = products.get(row);
        selectedId = product.getId();
        titleField.setText(product.getTitle());
        descriptionField.setText(product.getDescription());
        priceField.setText(Money.format(product.getPrice()).replace("$", ""));
    }

    private void add() {
        try {
            context.getProductService().create(titleField.getText(), descriptionField.getText(), Money.parse(priceField.getText()));
            afterChange("Product added");
        } catch (RuntimeException ex) {
            showError(ex);
        }
    }

    private void update() {
        if (selectedId == null) {
            JOptionPane.showMessageDialog(this, "Select a product to update");
            return;
        }
        try {
            context.getProductService().update(selectedId, titleField.getText(), descriptionField.getText(), Money.parse(priceField.getText()));
            afterChange("Product updated");
        } catch (RuntimeException ex) {
            showError(ex);
        }
    }

    private void delete() {
        if (selectedId == null) {
            JOptionPane.showMessageDialog(this, "Select a product to delete");
            return;
        }
        context.getProductService().delete(selectedId);
        afterChange("Product deleted");
    }

    private void afterChange(String message) {
        clearForm();
        refresh();
        shopPanel.refresh();
        JOptionPane.showMessageDialog(this, message);
    }

    private void clearForm() {
        selectedId = null;
        table.clearSelection();
        titleField.setText("");
        descriptionField.setText("");
        priceField.setText("");
    }

    private void showError(RuntimeException ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Invalid input", JOptionPane.ERROR_MESSAGE);
    }
}
