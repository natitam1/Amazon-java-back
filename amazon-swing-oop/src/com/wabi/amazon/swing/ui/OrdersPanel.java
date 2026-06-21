package com.wabi.amazon.swing.ui;

import com.wabi.amazon.swing.app.AppContext;
import com.wabi.amazon.swing.auth.Session;
import com.wabi.amazon.swing.model.Order;
import com.wabi.amazon.swing.model.OrderItem;
import com.wabi.amazon.swing.util.Money;
import java.awt.BorderLayout;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.StringJoiner;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class OrdersPanel extends JPanel implements Refreshable {
    private final AppContext context;
    private final Session session;
    private final DefaultTableModel model;
    private final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm").withZone(ZoneId.systemDefault());

    public OrdersPanel(AppContext context, Session session) {
        super(new BorderLayout());
        this.context = context;
        this.session = session;
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        model = new DefaultTableModel(new Object[]{"Order", "Date", "Items", "Status", "Total"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(model);
        table.setRowHeight(24);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> refresh());
        JPanel south = new JPanel();
        south.add(refreshButton);
        add(south, BorderLayout.SOUTH);

        refresh();
    }

    @Override
    public void refresh() {
        List<Order> orders = context.getOrderService().ordersForUser(session.getUser().getId());
        model.setRowCount(0);
        for (Order order : orders) {
            model.addRow(new Object[]{
                    order.getId(),
                    order.getCreated() == null ? "" : formatter.format(order.getCreated()),
                    summarize(order),
                    order.getStatus(),
                    Money.format(order.getTotal())});
        }
    }

    private String summarize(Order order) {
        StringJoiner joiner = new StringJoiner(", ");
        for (OrderItem item : order.getItems()) {
            joiner.add(item.getQuantity() + "x " + item.getTitle());
        }
        return joiner.toString();
    }
}
