package com.wabi.amazon.swing.ui;

import com.wabi.amazon.swing.app.AppContext;
import com.wabi.amazon.swing.auth.Session;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.WindowConstants;

public class MainFrame extends JFrame {
    private final AppContext context;
    private final Session session;
    private final JTabbedPane tabs = new JTabbedPane();

    public MainFrame(AppContext context, Session session) {
        super("Amazon OOP Store");
        this.context = context;
        this.session = session;
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(820, 560);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        add(buildHeader(), BorderLayout.NORTH);
        add(buildTabs(), BorderLayout.CENTER);
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(35, 47, 62));
        header.setBorder(BorderFactory.createEmptyBorder(10, 16, 10, 16));

        JLabel welcome = new JLabel("Hello, " + session.getUser().getFirstName()
                + "  (" + session.getUser().getRole() + ")");
        welcome.setForeground(Color.WHITE);
        welcome.setFont(welcome.getFont().deriveFont(15f));
        header.add(welcome, BorderLayout.WEST);

        JButton logout = new JButton("Sign Out");
        logout.addActionListener(e -> logout());
        header.add(logout, BorderLayout.EAST);
        return header;
    }

    private JTabbedPane buildTabs() {
        ShopPanel shopPanel = new ShopPanel(context);
        CartPanel cartPanel = new CartPanel(context, session);
        OrdersPanel ordersPanel = new OrdersPanel(context, session);

        tabs.addTab("Shop", shopPanel);
        tabs.addTab("Cart", cartPanel);
        tabs.addTab("Orders", ordersPanel);
        if (session.isAdmin()) {
            tabs.addTab("Manage Products", new AdminPanel(context, shopPanel));
        }

        tabs.addChangeListener(e -> {
            Component selected = tabs.getSelectedComponent();
            if (selected instanceof Refreshable) {
                ((Refreshable) selected).refresh();
            }
        });
        return tabs;
    }

    private void logout() {
        context.getCartService().clear();
        dispose();
        new LoginFrame(context).setVisible(true);
    }
}
