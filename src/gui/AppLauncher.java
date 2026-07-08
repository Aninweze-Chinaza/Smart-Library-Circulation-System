package gui;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import controller.ApplicationContext;

/**
 * Application entry point.
 */
public class AppLauncher {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            setModernLookAndFeel();

            ApplicationContext context =
                    new ApplicationContext();

            MainWindow window =
                    new MainWindow(context);

            window.setVisible(true);

        });

    }

    private static void setModernLookAndFeel() {

        try {
            UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ex) {
            System.err.println("Using default Java look and feel.");
        }

        UIManager.put("Button.font",
                new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        UIManager.put("Label.font",
                new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        UIManager.put("Table.font",
                new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        UIManager.put("TableHeader.font",
                new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));

    }

}
