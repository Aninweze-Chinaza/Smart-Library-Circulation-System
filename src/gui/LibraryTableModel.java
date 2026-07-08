package gui;

import controller.LibraryDatabase;
import model.LibraryItem;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

/**
 * Table model for displaying library items.
 */
public class LibraryTableModel extends AbstractTableModel {

    private final LibraryDatabase database;

    /**
     * Items currently displayed.
     * This allows searching/filtering without
     * changing the database.
     */
    private List<LibraryItem> displayedItems;

    private final String[] columns = {
            "ID",
            "Title",
            "Author",
            "Type",
            "Year",
            "Available"
    };

    public LibraryTableModel(LibraryDatabase database) {

        this.database = database;

        displayedItems =
                new ArrayList<>(database.getLibraryItems());

    }

    @Override
    public int getRowCount() {

        return displayedItems.size();

    }

    @Override
    public int getColumnCount() {

        return columns.length;

    }

    @Override
    public String getColumnName(int column) {

        return columns[column];

    }

    @Override
    public Object getValueAt(int row, int column) {

        LibraryItem item = displayedItems.get(row);

        switch (column) {

            case 0:
                return item.getId();

            case 1:
                return item.getTitle();

            case 2:
                return item.getAuthor();

            case 3:
                return item.getItemType();

            case 4:
                return item.getPublicationYear();

            case 5:
                return item.isAvailable() ? "Yes" : "No";

            default:
                return "";

        }

    }

    /**
     * Refresh all items.
     */
    public void refreshTable() {

        displayedItems =
                new ArrayList<>(database.getLibraryItems());

        fireTableDataChanged();

    }

    /**
     * Display search results.
     */
    public void setDisplayedItems(List<LibraryItem> items) {

        displayedItems = items;

        fireTableDataChanged();

    }

    /**
     * Returns selected item.
     */
    public LibraryItem getItem(int row) {

        return displayedItems.get(row);

    }
    public List<LibraryItem> getDisplayedItems() {

    return displayedItems;

}
}