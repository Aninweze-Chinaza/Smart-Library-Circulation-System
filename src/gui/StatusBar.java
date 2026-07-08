package gui;

import java.awt.BorderLayout;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Displays application status messages.
 */
public class StatusBar extends JPanel {

    private final JLabel statusLabel;

    public StatusBar() {

        setLayout(new BorderLayout());

        setBorder(BorderFactory.createEtchedBorder());

        statusLabel = new JLabel(" Ready");

        add(statusLabel, BorderLayout.WEST);

    }

    public void setStatus(String message) {

        statusLabel.setText(" " + message);

    }

}