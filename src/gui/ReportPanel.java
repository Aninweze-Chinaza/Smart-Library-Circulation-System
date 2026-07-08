package gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import controller.ApplicationContext;

/**
 * Displays and exports required library reports.
 */
public class ReportPanel extends JPanel {

    private final ApplicationContext context;
    private final JTextArea reportArea;

    public ReportPanel(ApplicationContext context) {
        this.context = context;
        this.reportArea = new JTextArea();

        setLayout(new BorderLayout(10, 10));

        add(createButtonPanel(), BorderLayout.NORTH);

        reportArea.setEditable(false);
        reportArea.setLineWrap(false);
        reportArea.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 13));

        add(new JScrollPane(reportArea), BorderLayout.CENTER);

        showReport(context.getReportManager().generateFullReport());
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));

        JButton mostBorrowedButton = new JButton("Most Borrowed");
        JButton overdueButton = new JButton("Overdue Users");
        JButton categoryButton = new JButton("Categories");
        JButton statisticsButton = new JButton("Statistics");
        JButton availabilityButton = new JButton("Availability");
        JButton fullReportButton = new JButton("Full Report");
        JButton exportButton = new JButton("Export");

        mostBorrowedButton.setToolTipText("Show most borrowed library items");
        overdueButton.setToolTipText("Show users with overdue items");
        categoryButton.setToolTipText("Show item category distribution");
        statisticsButton.setToolTipText("Show borrowing statistics");
        availabilityButton.setToolTipText("Show available versus borrowed items");
        fullReportButton.setToolTipText("Show all reports together");
        exportButton.setToolTipText("Export the current report to a text file");

        mostBorrowedButton.addActionListener(e ->
                showReport(context.getReportManager().generateMostBorrowedItemsReport()));
        overdueButton.addActionListener(e ->
                showReport(context.getReportManager().generateOverdueUsersReport()));
        categoryButton.addActionListener(e ->
                showReport(context.getReportManager().generateCategoryDistributionReport()));
        statisticsButton.addActionListener(e ->
                showReport(context.getReportManager().generateBorrowingStatisticsReport()));
        availabilityButton.addActionListener(e ->
                showReport(context.getReportManager().generateAvailabilityReport()));
        fullReportButton.addActionListener(e ->
                showReport(context.getReportManager().generateFullReport()));
        exportButton.addActionListener(e -> exportCurrentReport());

        panel.add(mostBorrowedButton);
        panel.add(overdueButton);
        panel.add(categoryButton);
        panel.add(statisticsButton);
        panel.add(availabilityButton);
        panel.add(fullReportButton);
        panel.add(exportButton);

        return panel;
    }

    private void showReport(String report) {
        reportArea.setText(report);
        reportArea.setCaretPosition(0);
    }

    private void exportCurrentReport() {
        if (reportArea.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "There is no report to export.",
                    "Export Report",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Export Report");
        fileChooser.setSelectedFile(new File("library-report.txt"));

        int option = fileChooser.showSaveDialog(this);

        if (option != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File selectedFile = fileChooser.getSelectedFile();

        try (FileWriter writer = new FileWriter(selectedFile)) {
            writer.write(reportArea.getText());
            JOptionPane.showMessageDialog(
                    this,
                    "Report exported successfully.");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Unable to export report: " + ex.getMessage(),
                    "Export Error",
                    JOptionPane.ERROR_MESSAGE);
        }

    }

}
