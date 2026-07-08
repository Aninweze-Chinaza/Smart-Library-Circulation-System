package gui;

import java.awt.BorderLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import javax.swing.*;

import controller.ApplicationContext;
import model.BorrowRecord;
import model.Reservation;
import model.UserAccount;
import utils.Constants;
import utils.FileHandler;

/**
 * Main application window.
 */
public class MainWindow extends JFrame {

   

    private final StatusBar statusBar;
    private final JTabbedPane tabbedPane;
    private final TableModel tableModel;
    private final ApplicationContext context;
    private Timer notificationTimer;
    private boolean overdueDialogShown;
    private boolean reservationDialogShown;

    public MainWindow(ApplicationContext context) {

    this.context = context;
    
    tableModel = new TableModel(
    context.getLibraryManager().getDatabase());

        setTitle(Constants.APP_TITLE);

        setSize(Constants.WINDOW_WIDTH,
                Constants.WINDOW_HEIGHT);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);

        setLayout(new BorderLayout());

        createMenuBar();

        createToolBar();

        tabbedPane = new JTabbedPane();

        tabbedPane.addTab(
        "View Items",
        new ViewItemsPanel(context, tableModel));

        tabbedPane.addTab(
        "Borrow / Return",
        new BorrowReturnPanel(
                context,
                tableModel));

        tabbedPane.addTab("Administration",
                new AdminPanel(context, tableModel));

        tabbedPane.addTab("Search & Sort",
                new SearchSortPanel(context, tableModel));

        tabbedPane.addTab("Reports",
                new ReportPanel(context));

        add(tabbedPane,
                BorderLayout.CENTER);

        statusBar = new StatusBar();

        add(statusBar,
                BorderLayout.SOUTH);

        addWindowListener(new WindowAdapter() {

            @Override
            public void windowClosing(WindowEvent e) {

                confirmExit();

            }

        });

        startNotificationTimer();

    }

    private void createMenuBar() {

        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        fileMenu.setMnemonic('F');

        JMenuItem save = new JMenuItem("Save");
        save.setToolTipText("Save library data");
        save.setMnemonic('S');
        save.setAccelerator(KeyStroke.getKeyStroke("control S"));

        JMenuItem load = new JMenuItem("Load");
        load.setToolTipText("Load library data");
        load.setMnemonic('L');
        load.setAccelerator(KeyStroke.getKeyStroke("control L"));

        JMenuItem exit = new JMenuItem("Exit");
        exit.setMnemonic('X');

        save.addActionListener(e -> saveDatabase());
        load.addActionListener(e -> loadDatabase());
        exit.addActionListener(e -> confirmExit());

        fileMenu.add(save);
        fileMenu.add(load);
        fileMenu.addSeparator();
        fileMenu.add(exit);

        menuBar.add(fileMenu);

        setJMenuBar(menuBar);

    }

    private void createToolBar() {

        JToolBar toolBar = new JToolBar();

        JButton addButton = new JButton("Add");

        JButton borrowButton = new JButton("Borrow");

        JButton returnButton = new JButton("Return");

        addButton.setToolTipText("Add new library item");
        borrowButton.setToolTipText("Borrow selected item");
        returnButton.setToolTipText("Return borrowed item");

        addButton.addActionListener(e -> tabbedPane.setSelectedIndex(2));
        borrowButton.addActionListener(e -> tabbedPane.setSelectedIndex(1));
        returnButton.addActionListener(e -> tabbedPane.setSelectedIndex(1));

        toolBar.add(addButton);
        toolBar.add(borrowButton);
        toolBar.add(returnButton);

        add(toolBar,
                BorderLayout.NORTH);

    }

    private void confirmExit() {

        int option = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to exit?",
                "Exit Confirmation",
                JOptionPane.YES_NO_OPTION);

        if (option == JOptionPane.YES_OPTION) {

            if (notificationTimer != null) {
                notificationTimer.stop();
            }

            dispose();

        }

    }

    private void saveDatabase() {

        try {

            FileHandler.saveDatabase(context.getDatabase());

            statusBar.setStatus("Saved to " + FileHandler.getSaveFilePath());

            JOptionPane.showMessageDialog(
                    this,
                    "Library data saved successfully.");

        } catch (IOException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to save data: " + ex.getMessage(),
                    "Save Error",
                    JOptionPane.ERROR_MESSAGE);

        }

    }

    private void loadDatabase() {

        if (!FileHandler.saveFileExists()) {

            JOptionPane.showMessageDialog(
                    this,
                    "No saved library data was found.",
                    "Load",
                    JOptionPane.INFORMATION_MESSAGE);

            return;

        }

        int option = JOptionPane.showConfirmDialog(
                this,
                "Load saved data and replace the current session?",
                "Load Confirmation",
                JOptionPane.YES_NO_OPTION);

        if (option != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            context.getDatabase().replaceWith(FileHandler.loadDatabase());

            tableModel.refreshTable();

            statusBar.setStatus("Loaded from " + FileHandler.getSaveFilePath());

            JOptionPane.showMessageDialog(
                    this,
                    "Library data loaded successfully.");

        } catch (IOException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load data: " + ex.getMessage(),
                    "Load Error",
                    JOptionPane.ERROR_MESSAGE);

        } catch (ClassNotFoundException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "The save file format is invalid.",
                    "Load Error",
                    JOptionPane.ERROR_MESSAGE);

        }

    }

    private void startNotificationTimer() {

        notificationTimer = new Timer(
                Constants.NOTIFICATION_TIMER_DELAY,
                e -> runNotificationCheck());

        notificationTimer.setInitialDelay(Constants.NOTIFICATION_TIMER_DELAY);
        notificationTimer.start();

    }

    private void runNotificationCheck() {

        statusBar.setStatus(
                "Ready | Items: "
                        + context.getDatabase().getLibraryItems().size()
                        + " | Users: "
                        + context.getDatabase().getUsers().size()
                        + " | "
                        + LocalTime.now().format(
                                DateTimeFormatter.ofPattern("HH:mm:ss")));

        int overdueCount = countOverdueRecords();

        if (overdueCount > 0 && !overdueDialogShown) {
            overdueDialogShown = true;
            JOptionPane.showMessageDialog(
                    this,
                    overdueCount + " overdue item(s) need attention.",
                    "Overdue Reminder",
                    JOptionPane.WARNING_MESSAGE);
        }

        int reservationCount = context.getDatabase()
                .getReservationQueue()
                .size();

        if (reservationCount > 0 && !reservationDialogShown) {
            reservationDialogShown = true;
            Reservation nextReservation = context.getDatabase()
                    .getReservationQueue()
                    .peek();
            JOptionPane.showMessageDialog(
                    this,
                    "Reservation waiting: " + nextReservation,
                    "Reservation Reminder",
                    JOptionPane.INFORMATION_MESSAGE);
        }

        if (reservationCount == 0) {
            reservationDialogShown = false;
        }

        if (overdueCount == 0) {
            overdueDialogShown = false;
        }

    }

    private int countOverdueRecords() {

        int count = 0;

        for (UserAccount user : context.getDatabase().getUsers().values()) {
            for (BorrowRecord record : user.getBorrowHistory()) {
                if (record.isOverdue()) {
                    count++;
                }
            }
        }

        return count;

    }

}
