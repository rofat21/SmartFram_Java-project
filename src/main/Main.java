package main;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import ui.FarmManagementGUI;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(() -> new FarmManagementGUI());
    }
}
