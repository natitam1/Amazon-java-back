package com.wabi.amazon.swing;

import com.wabi.amazon.swing.app.AppContext;
import com.wabi.amazon.swing.ui.LoginFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
            }
            AppContext context = new AppContext();
            new LoginFrame(context).setVisible(true);
        });
    }
}
