package com.roshan.atm;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class MainApp {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) { /* ignore */ }
        SwingUtilities.invokeLater(() -> new ATMUI().setVisible(true));
    }
}
