package gui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import controller.ApplicationContext;
import model.Book;
import model.Journal;
import model.LibraryItem;
import model.LibraryItemFactory;
import model.Magazine;

/**
 * Administration panel for adding, editing, deleting and restoring items.
 */
public class AdminPanel extends JPanel {

    private final ApplicationContext context;
    private final LibraryTableModel tableModel;

    private JComboBox<String> typeCombo;
    private JTextField idField;
    private JTextField titleField;
    private JTextField authorField;
    private JTextField yearField;

    private CardLayout itemDetailsLayout;
    private JPanel itemDetailsPanel;

    private JTextField isbnField;
    private JTextField publisherField;
    private JTextField magazineIssueField;
    private JTextField monthField;
    private JTextField volumeField;
    private JTextField journalIssueField;

    public AdminPanel(ApplicationContext context,
                      LibraryTableModel tableModel) {

        this.context = context;
        this.tableModel = tableModel;

        setLayout(new BorderLayout());
        add(createFormPanel(), BorderLayout.CENTER);

        typeCombo.addActionListener(e -> showSelectedItemCard());
        showSelectedItemCard();
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        typeCombo = new JComboBox<>(new String[]{"Book", "Magazine", "Journal"});
        idField = new JTextField(20);
        titleField = new JTextField(20);
        authorField = new JTextField(20);
        yearField = new JTextField(20);

        idField.setToolTipText("Unique library item ID");
        titleField.setToolTipText("Library item title");
        authorField.setToolTipText("Author or contributor");
        yearField.setToolTipText("Publication year");

        addFormRow(panel, gbc, 0, "Item Type:", typeCombo);
        addFormRow(panel, gbc, 1, "ID:", idField);
        addFormRow(panel, gbc, 2, "Title:", titleField);
        addFormRow(panel, gbc, 3, "Author:", authorField);
        addFormRow(panel, gbc, 4, "Publication Year:", yearField);

        itemDetailsLayout = new CardLayout();
        itemDetailsPanel = new JPanel(itemDetailsLayout);
        itemDetailsPanel.add(createBookCard(), "Book");
        itemDetailsPanel.add(createMagazineCard(), "Magazine");
        itemDetailsPanel.add(createJournalCard(), "Journal");

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        panel.add(itemDetailsPanel, gbc);

        gbc.gridy = 6;
        panel.add(createButtonPanel(), gbc);

        return panel;
    }

    private JPanel createBookCard() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = createCardConstraints();

        isbnField = new JTextField(20);
        publisherField = new JTextField(20);

        addFormRow(panel, gbc, 0, "ISBN:", isbnField);
        addFormRow(panel, gbc, 1, "Publisher:", publisherField);

        return panel;
    }

    private JPanel createMagazineCard() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = createCardConstraints();

        magazineIssueField = new JTextField(20);
        monthField = new JTextField(20);

        addFormRow(panel, gbc, 0, "Issue Number:", magazineIssueField);
        addFormRow(panel, gbc, 1, "Month:", monthField);

        return panel;
    }

    private JPanel createJournalCard() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = createCardConstraints();

        volumeField = new JTextField(20);
        journalIssueField = new JTextField(20);

        addFormRow(panel, gbc, 0, "Volume:", volumeField);
        addFormRow(panel, gbc, 1, "Issue:", journalIssueField);

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));

        JButton addButton = new JButton("Add");
        JButton loadButton = new JButton("Load");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");
        JButton undoButton = new JButton("Undo Delete");
        JButton clearButton = new JButton("Clear");

        addButton.setMnemonic('A');
        loadButton.setMnemonic('L');
        updateButton.setMnemonic('U');
        deleteButton.setMnemonic('D');
        undoButton.setMnemonic('Z');
        clearButton.setMnemonic('C');

        addButton.setToolTipText("Add a new library item");
        loadButton.setToolTipText("Load an item into the form by ID");
        updateButton.setToolTipText("Update the loaded item");
        deleteButton.setToolTipText("Delete an item by ID");
        undoButton.setToolTipText("Restore the last deleted item");
        clearButton.setToolTipText("Clear all form fields");

        addButton.addActionListener(e -> addLibraryItem());
        loadButton.addActionListener(e -> loadLibraryItem());
        updateButton.addActionListener(e -> updateLibraryItem());
        deleteButton.addActionListener(e -> deleteLibraryItem());
        undoButton.addActionListener(e -> undoDelete());
        clearButton.addActionListener(e -> clearForm());

        buttonPanel.add(addButton);
        buttonPanel.add(loadButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(undoButton);
        buttonPanel.add(clearButton);

        return buttonPanel;
    }

    private GridBagConstraints createCardConstraints() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 0, 4, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        return gbc;
    }

    private void addFormRow(JPanel panel,
                            GridBagConstraints gbc,
                            int row,
                            String label,
                            java.awt.Component component) {

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 1;
        panel.add(new JLabel(label), gbc);

        gbc.gridx = 1;
        panel.add(component, gbc);
    }

    private void showSelectedItemCard() {
        itemDetailsLayout.show(
                itemDetailsPanel,
                (String) typeCombo.getSelectedItem());
    }

    private void addLibraryItem() {
        if (!validateInput()) {
            return;
        }

        String id = idField.getText().trim();

        if (context.getDatabase().findItemById(id) != null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Duplicate ID detected.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            LibraryItem item = LibraryItemFactory.createItem(
                    getSelectedType(),
                    id,
                    titleField.getText().trim(),
                    authorField.getText().trim(),
                    Integer.parseInt(yearField.getText().trim()),
                    getExtraValueOne(),
                    getExtraValueTwo());

            context.getLibraryManager().addLibraryItem(item);
            tableModel.refreshTable();

            JOptionPane.showMessageDialog(this, "Item added successfully.");
            clearForm();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateLibraryItem() {
        if (!validateInput()) {
            return;
        }

        LibraryItem item = context.getDatabase()
                .findItemById(idField.getText().trim());

        if (item == null) {
            JOptionPane.showMessageDialog(this, "Item not found.");
            return;
        }

        item.setTitle(titleField.getText().trim());
        item.setAuthor(authorField.getText().trim());
        item.setPublicationYear(Integer.parseInt(yearField.getText().trim()));

        if (item instanceof Book) {
            Book book = (Book) item;
            book.setIsbn(isbnField.getText().trim());
            book.setPublisher(publisherField.getText().trim());
        } else if (item instanceof Magazine) {
            Magazine magazine = (Magazine) item;
            magazine.setIssueNumber(
                    Integer.parseInt(magazineIssueField.getText().trim()));
            magazine.setMonth(monthField.getText().trim());
        } else if (item instanceof Journal) {
            Journal journal = (Journal) item;
            journal.setVolume(Integer.parseInt(volumeField.getText().trim()));
            journal.setIssue(Integer.parseInt(journalIssueField.getText().trim()));
        }

        tableModel.refreshTable();
        JOptionPane.showMessageDialog(this, "Item updated successfully.");
        clearForm();
    }

    private void deleteLibraryItem() {
        String id = idField.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Enter the ID of the item to delete.",
                    "Delete",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        boolean deleted = context.getLibraryManager().deleteLibraryItem(id);

        if (deleted) {
            tableModel.refreshTable();
            JOptionPane.showMessageDialog(this, "Item deleted successfully.");
            clearForm();
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Item not found.",
                    "Delete",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void undoDelete() {
        boolean restored = context.getLibraryManager().undoDelete();

        if (restored) {
            tableModel.refreshTable();
            JOptionPane.showMessageDialog(this, "Last deleted item restored.");
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Nothing to undo.",
                    "Undo Delete",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void loadLibraryItem() {
        String id = idField.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter an Item ID.");
            return;
        }

        LibraryItem item = context.getDatabase().findItemById(id);

        if (item == null) {
            JOptionPane.showMessageDialog(this, "Item not found.");
            return;
        }

        clearTypeFields();

        titleField.setText(item.getTitle());
        authorField.setText(item.getAuthor());
        yearField.setText(String.valueOf(item.getPublicationYear()));
        typeCombo.setSelectedItem(item.getItemType());
        showSelectedItemCard();

        if (item instanceof Book) {
            Book book = (Book) item;
            isbnField.setText(book.getIsbn());
            publisherField.setText(book.getPublisher());
        } else if (item instanceof Magazine) {
            Magazine magazine = (Magazine) item;
            magazineIssueField.setText(
                    String.valueOf(magazine.getIssueNumber()));
            monthField.setText(magazine.getMonth());
        } else if (item instanceof Journal) {
            Journal journal = (Journal) item;
            volumeField.setText(String.valueOf(journal.getVolume()));
            journalIssueField.setText(String.valueOf(journal.getIssue()));
        }
    }

    private boolean validateInput() {
        if (idField.getText().trim().isEmpty()
                || titleField.getText().trim().isEmpty()
                || authorField.getText().trim().isEmpty()
                || yearField.getText().trim().isEmpty()
                || getExtraValueOne().isEmpty()
                || getExtraValueTwo().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "All fields are required.",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }

        if (!isInteger(yearField.getText().trim())) {
            JOptionPane.showMessageDialog(
                    this,
                    "Publication year must be a number.",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }

        if ("Magazine".equals(getSelectedType())
                && !isInteger(magazineIssueField.getText().trim())) {
            JOptionPane.showMessageDialog(
                    this,
                    "Magazine issue number must be a number.",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }

        if ("Journal".equals(getSelectedType())
                && (!isInteger(volumeField.getText().trim())
                || !isInteger(journalIssueField.getText().trim()))) {
            JOptionPane.showMessageDialog(
                    this,
                    "Journal volume and issue must be numbers.",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }

        return true;
    }

    private boolean isInteger(String value) {
        try {
            Integer.parseInt(value);
            return true;
        } catch (NumberFormatException ex) {
            return false;
        }
    }

    private String getSelectedType() {
        return (String) typeCombo.getSelectedItem();
    }

    private String getExtraValueOne() {
        if ("Magazine".equals(getSelectedType())) {
            return magazineIssueField.getText().trim();
        }

        if ("Journal".equals(getSelectedType())) {
            return volumeField.getText().trim();
        }

        return isbnField.getText().trim();
    }

    private String getExtraValueTwo() {
        if ("Magazine".equals(getSelectedType())) {
            return monthField.getText().trim();
        }

        if ("Journal".equals(getSelectedType())) {
            return journalIssueField.getText().trim();
        }

        return publisherField.getText().trim();
    }

    private void clearForm() {
        idField.setText("");
        titleField.setText("");
        authorField.setText("");
        yearField.setText("");
        clearTypeFields();
        typeCombo.setSelectedIndex(0);
        showSelectedItemCard();
    }

    private void clearTypeFields() {
        isbnField.setText("");
        publisherField.setText("");
        magazineIssueField.setText("");
        monthField.setText("");
        volumeField.setText("");
        journalIssueField.setText("");
    }
}
