package controller;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Queue;
import java.util.Stack;
import java.io.Serializable;

import model.LibraryItem;
import model.Reservation;
import model.UserAccount;

/**
 * Central in-memory database for the Smart Library System.
 */
public class LibraryDatabase implements Serializable {

    private static final long serialVersionUID = 1L;

    // ===============================
    // DATA STRUCTURES
    // ===============================

    /**
     * Stores every library item.
     */
    private final ArrayList<LibraryItem> libraryItems;

    /**
     * Stores all registered users.
     */
    private final HashMap<String, UserAccount> users;

    /**
     * Reservation waiting queue.
     */
    private final Queue<Reservation> reservationQueue;

    /**
     * Undo delete stack.
     */
    private final Stack<LibraryItem> deletedItems;

    /**
     * Fixed-size cache for frequently accessed items.
     */
    private final LibraryItem[] frequentlyAccessedItems;

    private int cacheIndex;

    // ===============================
    // CONSTRUCTOR
    // ===============================

    public LibraryDatabase() {

        libraryItems = new ArrayList<>();

        users = new HashMap<>();

        reservationQueue = new ArrayDeque<>();

        deletedItems = new Stack<>();

        frequentlyAccessedItems = new LibraryItem[10];

        cacheIndex = 0;

    }

    // ===============================
    // LIBRARY ITEMS
    // ===============================

    public void addItem(LibraryItem item) {

        libraryItems.add(item);

    }

    public boolean deleteItem(LibraryItem item) {

        if (libraryItems.remove(item)) {

            deletedItems.push(item);

            return true;

        }

        return false;

    }

    public boolean undoDelete() {

        if (deletedItems.isEmpty()) {

            return false;

        }

        libraryItems.add(deletedItems.pop());

        return true;

    }

    public ArrayList<LibraryItem> getLibraryItems() {

        return libraryItems;

    }

    /**
     * Replaces this database content with loaded database content.
     *
     * @param other loaded database
     */
    public void replaceWith(LibraryDatabase other) {

        libraryItems.clear();
        libraryItems.addAll(other.libraryItems);

        users.clear();
        users.putAll(other.users);

        reservationQueue.clear();
        reservationQueue.addAll(other.reservationQueue);

        deletedItems.clear();
        deletedItems.addAll(other.deletedItems);

        for (int i = 0; i < frequentlyAccessedItems.length; i++) {
            frequentlyAccessedItems[i] = other.frequentlyAccessedItems[i];
        }

        cacheIndex = other.cacheIndex;

    }

    // ===============================
    // USERS
    // ===============================

    public void addUser(UserAccount user) {

        users.put(user.getUserId(), user);

    }

    public UserAccount getUser(String userId) {

        return users.get(userId);

    }

    public HashMap<String, UserAccount> getUsers() {

        return users;

    }

    // ===============================
    // RESERVATIONS
    // ===============================

    public void addReservation(Reservation reservation) {

        reservationQueue.offer(reservation);

    }

    public Reservation nextReservation() {

        return reservationQueue.poll();

    }

    public Reservation nextReservationForItem(String itemId) {

        for (Reservation reservation : reservationQueue) {

            if (reservation.getItem().getId().equalsIgnoreCase(itemId)) {

                reservationQueue.remove(reservation);

                return reservation;

            }

        }

        return null;

    }

    public boolean cancelReservation(String userId, String itemId) {

        for (Reservation reservation : reservationQueue) {

            boolean sameUser = reservation.getUser().getUserId()
                    .equalsIgnoreCase(userId);

            boolean sameItem = reservation.getItem().getId()
                    .equalsIgnoreCase(itemId);

            if (sameUser && sameItem) {

                reservationQueue.remove(reservation);

                return true;

            }

        }

        return false;

    }

    public Queue<Reservation> getReservationQueue() {

        return reservationQueue;

    }

    // ===============================
    // CACHE
    // ===============================

    public void addFrequentlyAccessedItem(LibraryItem item) {

        frequentlyAccessedItems[cacheIndex] = item;

        cacheIndex++;

        if (cacheIndex >= frequentlyAccessedItems.length) {

            cacheIndex = 0;

        }

    }

    public LibraryItem[] getFrequentlyAccessedItems() {

        return frequentlyAccessedItems;

    }

    public LibraryItem findItemById(String id) {

    for (LibraryItem item : libraryItems) {

        if (item.getId().equalsIgnoreCase(id)) {

            return item;

        }

    }

    return null;

}
public boolean deleteItemById(String id) {

    LibraryItem item = findItemById(id);

    if (item == null) {

        return false;

    }

    return deleteItem(item);

}
}
