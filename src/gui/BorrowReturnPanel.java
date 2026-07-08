package gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import controller.ApplicationContext;
import model.LibraryItem;
import model.Reservation;
import model.UserAccount;

/**
 * Handles user registration, borrowing, returning and reservations.
 */
public class BorrowReturnPanel extends JPanel {

    private final ApplicationContext context;
    private final LibraryTableModel tableModel;

    private JTextField itemIdField;
    private JTextField userIdField;
    private JTextField fullNameField;
    private JTextField emailField;
    private JTextField phoneField;

    private JTextArea infoArea;
    private JLabel availabilityLabel;

    public BorrowReturnPanel(ApplicationContext context,
                             LibraryTableModel tableModel) {

        this.context = context;
        this.tableModel = tableModel;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(createTopPanel(), BorderLayout.NORTH);

        infoArea = new JTextArea();
        infoArea.setEditable(false);
        infoArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        add(new JScrollPane(infoArea), BorderLayout.CENTER);

        availabilityLabel = new JLabel("Availability: -");
        availabilityLabel.setBorder(
                BorderFactory.createEmptyBorder(5, 10, 5, 10));
        add(availabilityLabel, BorderLayout.SOUTH);

        registerEvents();
    }

    private JPanel createTopPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        itemIdField = new JTextField(12);
        userIdField = new JTextField(12);
        fullNameField = new JTextField(16);
        emailField = new JTextField(16);
        phoneField = new JTextField(12);

        itemIdField.setToolTipText("Enter the library item ID");
        userIdField.setToolTipText("Enter the user's library ID");
        fullNameField.setToolTipText("Enter full name when registering a user");
        emailField.setToolTipText("Enter email address when registering a user");
        phoneField.setToolTipText("Enter phone number when registering a user");

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("Item ID:"), gbc);

        gbc.gridx = 1;
        panel.add(itemIdField, gbc);

        gbc.gridx = 2;
        panel.add(new JLabel("User ID:"), gbc);

        gbc.gridx = 3;
        panel.add(userIdField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Full Name:"), gbc);

        gbc.gridx = 1;
        panel.add(fullNameField, gbc);

        gbc.gridx = 2;
        panel.add(new JLabel("Email:"), gbc);

        gbc.gridx = 3;
        panel.add(emailField, gbc);

        gbc.gridx = 4;
        panel.add(new JLabel("Phone:"), gbc);

        gbc.gridx = 5;
        panel.add(phoneField, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));

        JButton registerButton = new JButton("Register User");
        JButton borrowButton = new JButton("Borrow");
        JButton returnButton = new JButton("Return");
        JButton reserveButton = new JButton("Reserve");
        JButton cancelReservationButton = new JButton("Cancel Reservation");

        registerButton.setToolTipText("Register or update a library user");
        borrowButton.setToolTipText("Borrow the item for the selected user");
        returnButton.setToolTipText("Return the item for the selected user");
        reserveButton.setToolTipText("Reserve an unavailable item");
        cancelReservationButton.setToolTipText("Cancel this user's reservation");

        registerButton.setMnemonic('G');
        borrowButton.setMnemonic('B');
        returnButton.setMnemonic('R');
        reserveButton.setMnemonic('V');
        cancelReservationButton.setMnemonic('C');

        registerButton.addActionListener(e -> registerUser());
        borrowButton.addActionListener(e -> borrowItem());
        returnButton.addActionListener(e -> returnItem());
        reserveButton.addActionListener(e -> reserveItem());
        cancelReservationButton.addActionListener(e -> cancelReservation());

        buttonPanel.add(registerButton);
        buttonPanel.add(borrowButton);
        buttonPanel.add(returnButton);
        buttonPanel.add(reserveButton);
        buttonPanel.add(cancelReservationButton);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 6;
        panel.add(buttonPanel, gbc);

        return panel;
    }

    private void registerEvents() {
        itemIdField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                updateAvailabilityFromField();
            }
        });

        userIdField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                loadExistingUser();
            }
        });
    }

    private void registerUser() {
        String userId = userIdField.getText().trim();
        String fullName = fullNameField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();

        if (userId.isEmpty() || fullName.isEmpty()
                || email.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "User ID, full name, email and phone are required.",
                    "Register User",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        UserAccount existingUser = context.getLibraryManager().findUser(userId);

        if (existingUser == null) {
            UserAccount user = new UserAccount(userId, fullName, email, phone);
            context.getLibraryManager().registerUser(user);
            appendInfo("Registered user: " + user);
        } else {
            existingUser.setFullName(fullName);
            existingUser.setEmail(email);
            existingUser.setPhoneNumber(phone);
            appendInfo("Updated user: " + existingUser);
        }

        JOptionPane.showMessageDialog(this, "User saved successfully.");
    }

    private void borrowItem() {
        LibraryItem item = findItemFromField();
        UserAccount user = findUserFromField();

        if (item == null || user == null) {
            return;
        }

        boolean borrowed = context.getBorrowController()
                .borrowItem(user, item);

        if (borrowed) {
            appendInfo(user.getFullName() + " borrowed " + item.getTitle());
            tableModel.refreshTable();
            updateAvailability(item);
            return;
        }

        int option = JOptionPane.showConfirmDialog(
                this,
                "Item is unavailable. Reserve it for this user?",
                "Reserve Item",
                JOptionPane.YES_NO_OPTION);

        if (option == JOptionPane.YES_OPTION) {
            context.getBorrowController().reserveItem(user, item);
            appendInfo(user.getFullName() + " reserved " + item.getTitle());
        }
    }

    private void returnItem() {
        LibraryItem item = findItemFromField();
        UserAccount user = findUserFromField();

        if (item == null || user == null) {
            return;
        }

        boolean returned = context.getBorrowController()
                .returnItem(user, item);

        if (!returned) {
            JOptionPane.showMessageDialog(
                    this,
                    "No active borrow record was found for this user and item.",
                    "Return Item",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        appendInfo(user.getFullName() + " returned " + item.getTitle());
        tableModel.refreshTable();
        updateAvailability(item);

        Reservation reservation = context.getBorrowController()
                .processNextReservationForItem(item);

        if (reservation != null) {
            String message = "Reservation available for "
                    + reservation.getUser().getFullName()
                    + ": " + item.getTitle();
            appendInfo(message);
            JOptionPane.showMessageDialog(
                    this,
                    message,
                    "Reservation Notification",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void reserveItem() {
        LibraryItem item = findItemFromField();
        UserAccount user = findUserFromField();

        if (item == null || user == null) {
            return;
        }

        if (item.isAvailable()) {
            JOptionPane.showMessageDialog(
                    this,
                    "This item is available. Borrow it instead of reserving it.",
                    "Reserve Item",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        context.getBorrowController().reserveItem(user, item);
        appendInfo(user.getFullName() + " reserved " + item.getTitle());
    }

    private void cancelReservation() {
        LibraryItem item = findItemFromField();
        UserAccount user = findUserFromField();

        if (item == null || user == null) {
            return;
        }

        boolean cancelled = context.getBorrowController()
                .cancelReservation(user, item);

        if (cancelled) {
            appendInfo(user.getFullName()
                    + " cancelled reservation for "
                    + item.getTitle());
            JOptionPane.showMessageDialog(
                    this,
                    "Reservation cancelled.");
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "No matching reservation was found.",
                    "Cancel Reservation",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private LibraryItem findItemFromField() {
        String itemId = itemIdField.getText().trim();

        if (itemId.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Enter an Item ID.",
                    "Library Item",
                    JOptionPane.WARNING_MESSAGE);
            return null;
        }

        LibraryItem item = context.getDatabase().findItemById(itemId);

        if (item == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Item not found.",
                    "Library Item",
                    JOptionPane.ERROR_MESSAGE);
            availabilityLabel.setText("Availability: Item Not Found");
            return null;
        }

        return item;
    }

    private UserAccount findUserFromField() {
        String userId = userIdField.getText().trim();

        if (userId.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Enter a User ID.",
                    "Library User",
                    JOptionPane.WARNING_MESSAGE);
            return null;
        }

        UserAccount user = context.getLibraryManager().findUser(userId);

        if (user == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "User not found. Register the user first.",
                    "Library User",
                    JOptionPane.ERROR_MESSAGE);
            return null;
        }

        return user;
    }

    private void loadExistingUser() {
        String userId = userIdField.getText().trim();

        if (userId.isEmpty()) {
            return;
        }

        UserAccount user = context.getLibraryManager().findUser(userId);

        if (user != null) {
            fullNameField.setText(user.getFullName());
            emailField.setText(user.getEmail());
            phoneField.setText(user.getPhoneNumber());
        }
    }

    private void updateAvailabilityFromField() {
        String itemId = itemIdField.getText().trim();

        if (itemId.isEmpty()) {
            availabilityLabel.setText("Availability: -");
            return;
        }

        LibraryItem item = context.getDatabase().findItemById(itemId);

        if (item == null) {
            availabilityLabel.setText("Availability: Item Not Found");
        } else {
            updateAvailability(item);
        }
    }

    private void updateAvailability(LibraryItem item) {
        availabilityLabel.setText(
                "Availability: "
                        + (item.isAvailable() ? "Available" : "Borrowed"));
    }

    private void appendInfo(String message) {
        infoArea.append(message + "\n");
        infoArea.setCaretPosition(infoArea.getDocument().getLength());
    }
}
