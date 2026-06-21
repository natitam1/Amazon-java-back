package com.wabi.amazon.swing.ui;

import com.wabi.amazon.swing.app.AppContext;
import com.wabi.amazon.swing.model.Role;
import com.wabi.amazon.swing.service.AuthException;
import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class RegisterDialog extends JDialog {
    private final AppContext context;
    private final JTextField emailField = new JTextField(18);
    private final JTextField firstNameField = new JTextField(18);
    private final JPasswordField passwordField = new JPasswordField(18);
    private final JComboBox<Role> roleBox = new JComboBox<>(Role.values());
    private final JLabel statusLabel = new JLabel(" ");
    private String registeredEmail;

    public RegisterDialog(JFrame owner, AppContext context) {
        super(owner, "Create Account", true);
        this.context = context;
        setSize(380, 300);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout());
        add(buildForm(), BorderLayout.CENTER);
    }

    public String getRegisteredEmail() {
        return registeredEmail;
    }

    private JPanel buildForm() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(16, 24, 16, 24));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.fill = GridBagConstraints.HORIZONTAL;

        addRow(form, c, 0, "Email", emailField);
        addRow(form, c, 1, "First Name", firstNameField);
        addRow(form, c, 2, "Password", passwordField);
        addRow(form, c, 3, "Role", roleBox);

        JButton createButton = new JButton("Create");
        createButton.addActionListener(e -> doRegister());
        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> dispose());

        JPanel buttons = new JPanel();
        buttons.add(createButton);
        buttons.add(cancelButton);

        c.gridx = 0;
        c.gridy = 4;
        c.gridwidth = 2;
        form.add(buttons, c);

        statusLabel.setForeground(new java.awt.Color(176, 0, 32));
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        c.gridy = 5;
        form.add(statusLabel, c);

        getRootPane().setDefaultButton(createButton);
        return form;
    }

    private void addRow(JPanel form, GridBagConstraints c, int row, String label, java.awt.Component field) {
        c.gridwidth = 1;
        c.gridx = 0;
        c.gridy = row;
        form.add(new JLabel(label), c);
        c.gridx = 1;
        form.add(field, c);
    }

    private void doRegister() {
        try {
            context.getAuthService().register(
                    emailField.getText(),
                    firstNameField.getText(),
                    new String(passwordField.getPassword()),
                    (Role) roleBox.getSelectedItem());
            registeredEmail = emailField.getText().trim().toLowerCase();
            dispose();
        } catch (AuthException ex) {
            statusLabel.setText(ex.getMessage());
        }
    }
}
