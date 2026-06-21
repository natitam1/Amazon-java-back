package com.wabi.amazon.swing.ui;

import com.wabi.amazon.swing.app.AppContext;
import com.wabi.amazon.swing.auth.Session;
import com.wabi.amazon.swing.service.AuthException;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.WindowConstants;

public class LoginFrame extends JFrame {
    private final AppContext context;
    private final JTextField emailField = new JTextField(18);
    private final JPasswordField passwordField = new JPasswordField(18);
    private final JLabel statusLabel = new JLabel(" ");

    public LoginFrame(AppContext context) {
        super("Amazon OOP - Sign In");
        this.context = context;
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(420, 320);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        add(buildHeader(), BorderLayout.NORTH);
        add(buildForm(), BorderLayout.CENTER);
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(35, 47, 62));
        JLabel title = new JLabel("Amazon OOP Store", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(title.getFont().deriveFont(20f));
        title.setBorder(BorderFactory.createEmptyBorder(16, 0, 16, 0));
        header.add(title, BorderLayout.CENTER);
        return header;
    }

    private JPanel buildForm() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(16, 24, 16, 24));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.fill = GridBagConstraints.HORIZONTAL;

        c.gridx = 0;
        c.gridy = 0;
        form.add(new JLabel("Email"), c);
        c.gridx = 1;
        form.add(emailField, c);

        c.gridx = 0;
        c.gridy = 1;
        form.add(new JLabel("Password"), c);
        c.gridx = 1;
        form.add(passwordField, c);

        JButton loginButton = new JButton("Sign In");
        loginButton.addActionListener(e -> doLogin());
        JButton registerButton = new JButton("Create Account");
        registerButton.addActionListener(e -> openRegister());

        JPanel buttons = new JPanel();
        buttons.add(loginButton);
        buttons.add(registerButton);

        c.gridx = 0;
        c.gridy = 2;
        c.gridwidth = 2;
        form.add(buttons, c);

        statusLabel.setForeground(new Color(176, 0, 32));
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        c.gridy = 3;
        form.add(statusLabel, c);

        JLabel hint = new JLabel("Demo: admin@amazon.com / admin123  |  user@amazon.com / user123");
        hint.setHorizontalAlignment(SwingConstants.CENTER);
        hint.setForeground(new Color(110, 110, 110));
        hint.setPreferredSize(new Dimension(360, 20));
        c.gridy = 4;
        form.add(hint, c);

        getRootPane().setDefaultButton(loginButton);
        return form;
    }

    private void doLogin() {
        String email = emailField.getText();
        String password = new String(passwordField.getPassword());
        try {
            Session session = context.getAuthService().login(email, password);
            context.getCartService().clear();
            dispose();
            new MainFrame(context, session).setVisible(true);
        } catch (AuthException ex) {
            statusLabel.setText(ex.getMessage());
        }
    }

    private void openRegister() {
        RegisterDialog dialog = new RegisterDialog(this, context);
        dialog.setVisible(true);
        if (dialog.getRegisteredEmail() != null) {
            emailField.setText(dialog.getRegisteredEmail());
            passwordField.setText("");
            statusLabel.setForeground(new Color(0, 120, 60));
            statusLabel.setText("Account created, please sign in");
        }
    }
}
