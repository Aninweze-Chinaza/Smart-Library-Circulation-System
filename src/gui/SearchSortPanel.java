package gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JOptionPane;

import controller.ApplicationContext;
import controller.SortingEngine.SortField;
import model.LibraryItem;

/**
 * GUI panel for student-implemented searching and sorting algorithms.
 */
public class SearchSortPanel extends JPanel {

    private final ApplicationContext context;
    private final LibraryTableModel tableModel;

    private JTextField keywordField;
    private JComboBox<String> searchFieldCombo;
    private JComboBox<String> searchAlgorithmCombo;
    private JComboBox<String> sortFieldCombo;
    private JComboBox<String> sortAlgorithmCombo;

    public SearchSortPanel(ApplicationContext context,
                           LibraryTableModel tableModel) {

        this.context = context;
        this.tableModel = tableModel;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(createControlPanel(), BorderLayout.NORTH);
        add(new JScrollPane(new JTable(tableModel)), BorderLayout.CENTER);
    }

    private JPanel createControlPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        keywordField = new JTextField(18);
        searchFieldCombo = new JComboBox<>(
                new String[]{"ID", "Title", "Author", "Type"});
        searchAlgorithmCombo = new JComboBox<>(
                new String[]{"Linear Search", "Binary Search", "Recursive Search"});

        sortFieldCombo = new JComboBox<>(
                new String[]{"Title", "Author", "Year"});
        sortAlgorithmCombo = new JComboBox<>(
                new String[]{"Selection Sort", "Insertion Sort", "Merge Sort", "Quick Sort"});

        JButton searchButton = new JButton("Search");
        JButton resetButton = new JButton("Show All");
        JButton sortButton = new JButton("Sort");

        keywordField.setToolTipText("Enter ID, title, author or type to search");
        searchFieldCombo.setToolTipText("Choose the library item field to search");
        searchAlgorithmCombo.setToolTipText("Choose the student-implemented search algorithm");
        sortFieldCombo.setToolTipText("Choose the field used for sorting");
        sortAlgorithmCombo.setToolTipText("Choose the student-implemented sorting algorithm");
        searchButton.setToolTipText("Run the selected search algorithm");
        resetButton.setToolTipText("Display all library items again");
        sortButton.setToolTipText("Run the selected sorting algorithm");

        searchButton.setMnemonic('S');
        resetButton.setMnemonic('A');
        sortButton.setMnemonic('O');

        searchButton.addActionListener(e -> performSearch());
        resetButton.addActionListener(e -> tableModel.refreshTable());
        sortButton.addActionListener(e -> performSort());

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new javax.swing.JLabel("Keyword:"), gbc);

        gbc.gridx = 1;
        panel.add(keywordField, gbc);

        gbc.gridx = 2;
        panel.add(searchFieldCombo, gbc);

        gbc.gridx = 3;
        panel.add(searchAlgorithmCombo, gbc);

        gbc.gridx = 4;
        panel.add(searchButton, gbc);

        gbc.gridx = 5;
        panel.add(resetButton, gbc);

        JPanel sortPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        sortPanel.add(new javax.swing.JLabel("Sort by:"));
        sortPanel.add(sortFieldCombo);
        sortPanel.add(sortAlgorithmCombo);
        sortPanel.add(sortButton);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 6;
        panel.add(sortPanel, gbc);

        return panel;
    }

    private void performSearch() {
        String keyword = keywordField.getText().trim();

        if (keyword.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Enter a search keyword.",
                    "Search",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String field = (String) searchFieldCombo.getSelectedItem();
        String algorithm = (String) searchAlgorithmCombo.getSelectedItem();
        List<LibraryItem> items = context.getLibraryManager().getAllItems();
        List<LibraryItem> results = new ArrayList<>();

        if ("Linear Search".equals(algorithm)) {
            results = linearSearch(field, keyword, items);
        } else if ("Binary Search".equals(algorithm)) {
            results = binarySearch(field, keyword, items);
        } else {
            results = recursiveSearch(field, keyword, items);
        }

        tableModel.setDisplayedItems(results);

        JOptionPane.showMessageDialog(
                this,
                results.size() + " result(s) found.",
                "Search Results",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private List<LibraryItem> linearSearch(String field,
                                           String keyword,
                                           List<LibraryItem> items) {
        List<LibraryItem> results = new ArrayList<>();

        if ("ID".equals(field)) {
            LibraryItem item = context.getSearchEngine()
                    .linearSearchById(items, keyword);
            if (item != null) {
                results.add(item);
            }
            return results;
        }

        if ("Title".equals(field)) {
            return context.getSearchEngine()
                    .linearSearchByTitle(items, keyword);
        }

        if ("Author".equals(field)) {
            return context.getSearchEngine()
                    .linearSearchByAuthor(items, keyword);
        }

        return context.getSearchEngine()
                .linearSearchByType(items, keyword);
    }

    private List<LibraryItem> binarySearch(String field,
                                           String keyword,
                                           List<LibraryItem> items) {
        List<LibraryItem> sortedItems = new ArrayList<>(items);
        List<LibraryItem> results = new ArrayList<>();

        if (!"Title".equals(field)) {
            JOptionPane.showMessageDialog(
                    this,
                    "Binary Search in this project is implemented for exact title search. "
                            + "Change the search field to Title.",
                    "Binary Search",
                    JOptionPane.WARNING_MESSAGE);
            return results;
        }

        context.getSortingEngine().mergeSort(sortedItems, SortField.TITLE);

        LibraryItem item = context.getSearchEngine()
                .binarySearchByTitle(sortedItems, keyword);

        if (item != null) {
            results.add(item);
        }

        return results;
    }

    private List<LibraryItem> recursiveSearch(String field,
                                              String keyword,
                                              List<LibraryItem> items) {
        List<LibraryItem> results = new ArrayList<>();

        if (!"Title".equals(field)) {
            JOptionPane.showMessageDialog(
                    this,
                    "Recursive Search in this project is implemented for exact title search. "
                            + "Change the search field to Title.",
                    "Recursive Search",
                    JOptionPane.WARNING_MESSAGE);
            return results;
        }

        LibraryItem item = context.getSearchEngine()
                .recursiveSearchByTitle(items, keyword);

        if (item != null) {
            results.add(item);
        }

        return results;
    }

    private void performSort() {
        List<LibraryItem> sortedItems = new ArrayList<>(
                context.getLibraryManager().getAllItems());

        SortField field = getSelectedSortField();
        String algorithm = (String) sortAlgorithmCombo.getSelectedItem();

        if ("Selection Sort".equals(algorithm)) {
            context.getSortingEngine().selectionSort(sortedItems, field);
        } else if ("Insertion Sort".equals(algorithm)) {
            context.getSortingEngine().insertionSort(sortedItems, field);
        } else if ("Merge Sort".equals(algorithm)) {
            context.getSortingEngine().mergeSort(sortedItems, field);
        } else {
            context.getSortingEngine().quickSort(sortedItems, field);
        }

        tableModel.setDisplayedItems(sortedItems);
    }

    private SortField getSelectedSortField() {
        String field = (String) sortFieldCombo.getSelectedItem();

        if ("Author".equals(field)) {
            return SortField.AUTHOR;
        }

        if ("Year".equals(field)) {
            return SortField.YEAR;
        }

        return SortField.TITLE;
    }

}
