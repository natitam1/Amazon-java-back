package com.wabi.amazon.swing.ui;

import com.wabi.amazon.swing.app.AppContext;
import com.wabi.amazon.swing.auth.Session;
import com.wabi.amazon.swing.model.CartItem;
import com.wabi.amazon.swing.model.Order;
import com.wabi.amazon.swing.util.Money;
import java.awt.BorderLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

public class CartPanel extends JPanel implements Refreshable {
    private final AppContext context;
    private final Session session;
    private final DefaultTableModel model;
    private final JTable table;
    private final JLabel totalLabel = new JLabel("Total: $0.00", SwingConstants.RIGHT);
    private List<CartItem> items;

    public CartPanel(AppContext context, Session session) {
        super(new BorderLayout());
        this.context = context;
        this.session = session;
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        model = new DefaultTableModel(new Object[]{"Title", "Unit Price", "Qty", "Line Total"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(model);
        table.setRowHeight(24);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton removeButton = new JButton("Remove Selected");
        removeButton.addActionListener(e -> removeSelected());
        JButton checkoutButton = new JButton("Pay Now");
        checkoutButton.addActionListener(e -> checkout());

        JPanel south = new JPanel(new BorderLayout());
        JPanel buttons = new JPanel();
        buttons.add(removeButton);
        buttons.add(checkoutButton);
        south.add(buttons, BorderLayout.WEST);
        totalLabel.setFont(totalLabel.getFont().deriveFont(15f));
        totalLabel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        south.add(totalLabel, BorderLayout.EAST);
        add(south, BorderLayout.SOUTH);

        refresh();
    }

    @Override
    public void refresh() {
        items = context.getCartService().items();
        model.setRowCount(0);
        for (CartItem item : items) {
            model.addRow(new Object[]{
                    item.getProduct().getTitle(),
                    Money.format(item.getProduct().getPrice()),
                    item.getQuantity(),
                    Money.format(item.getLineTotal())});
        }
        totalLabel.setText("Total: " + Money.format(context.getCartService().total()));
    }

    private void removeSelected() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select a cart row first");
            return;
        }
        context.getCartService().remove(items.get(row).getProduct().getId());
        refresh();
    }

    private void checkout() {
        if (context.getCartService().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Your cart is empty");
            return;
        }
        Order order = context.getOrderService().checkout(session.getUser().getId(), context.getCartService().items());
        context.getCartService().clear();
        refresh();
        JOptionPane.showMessageDialog(this,
                "Payment successful\nOrder " + order.getId() + "\nTotal " + Money.format(order.getTotal()));
    }
}
