package controller;

import java.util.List;

import model.LibraryItem;
import model.UserAccount;

/**
 * Handles general library operations.
 */
public class LibraryManager {

    private final LibraryDatabase database;

    public LibraryManager(LibraryDatabase database) {
        this.database = database;
    }

    // ==========================
    // Library Items
    // ==========================

    public void addLibraryItem(LibraryItem item) {
        database.addItem(item);
    }

    public boolean deleteLibraryItem(LibraryItem item) {
        return database.deleteItem(item);
    }
    public boolean deleteLibraryItem(String id) {

    return database.deleteItemById(id);

}

    public boolean undoDelete() {
        return database.undoDelete();
    }

    public List<LibraryItem> getAllItems() {
        return database.getLibraryItems();
    }

    // ==========================
    // Users
    // ==========================

    public void registerUser(UserAccount user) {
        database.addUser(user);
    }

    public UserAccount findUser(String userId) {
        return database.getUser(userId);
    }

    // ==========================
    // Utility
    // ==========================

    public int getTotalItems() {
        return database.getLibraryItems().size();
    }

    public int getTotalUsers() {
        return database.getUsers().size();
    }
    public LibraryDatabase getDatabase() {

    return database;

}
}