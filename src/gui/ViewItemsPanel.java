package gui;

import controller.ApplicationContext;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

/**
 * Displays all library items.
 */
public class ViewItemsPanel extends JPanel {

    private final JTable table;

    private final LibraryTableModel tableModel;

    private final JLabel countLabel;

    public ViewItemsPanel(
        ApplicationContext context,
        LibraryTableModel tableModel) {

        setLayout(new BorderLayout(10,10));

        this.tableModel = tableModel;

        table = new JTable(tableModel);

        table.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        table.setRowHeight(25);

        table.setAutoCreateRowSorter(false);

        table.setDefaultRenderer(
                Object.class,
                new AvailabilityCellRenderer());

        JScrollPane scrollPane =
                new JScrollPane(table);

        add(scrollPane,
                BorderLayout.CENTER);

        JPanel bottom =
                new JPanel(new BorderLayout());

        JButton refresh =
                new JButton("Refresh");

        countLabel =
                new JLabel();

        refresh.addActionListener(e -> {

            tableModel.refreshTable();

            updateCount();

        });

        bottom.add(refresh,
                BorderLayout.WEST);

        bottom.add(countLabel,
                BorderLayout.EAST);

        add(bottom,
                BorderLayout.SOUTH);

        updateCount();

    }

    private void updateCount() {

        countLabel.setText(
                "Items : "
                        + tableModel.getRowCount());

    }

    public JTable getTable() {

        return table;

    }

    public LibraryTableModel getTableModel() {

        return tableModel;

    }

    /**
     * Custom renderer for professional table coloring.
     */
    private static class AvailabilityCellRenderer
            extends DefaultTableCellRenderer {

        @Override
        public Component getTableCellRendererComponent(
                JTable table,
                Object value,
                boolean isSelected,
                boolean hasFocus,
                int row,
                int column) {

            Component component =
                    super.getTableCellRendererComponent(
                            table,
                            value,
                            isSelected,
                            hasFocus,
                            row,
                            column);

            if (!isSelected) {
                component.setBackground(
                        row % 2 == 0
                                ? Color.WHITE
                                : new Color(245, 248, 250));
                component.setForeground(new Color(33, 37, 41));
            }

            if (column == 5 && !isSelected) {
                String available = String.valueOf(value);

                if ("Yes".equalsIgnoreCase(available)) {
                    component.setBackground(new Color(226, 246, 232));
                    component.setForeground(new Color(24, 106, 59));
                } else {
                    component.setBackground(new Color(255, 235, 238));
                    component.setForeground(new Color(176, 42, 55));
                }
            }

            return component;
        }
    }

}
