package controller;

import java.time.LocalDate;

import model.BorrowRecord;
import model.LibraryItem;
import model.Reservation;
import model.UserAccount;

/**
 * Handles borrowing, returning and reservations.
 */
public class BorrowController {

    private final LibraryDatabase database;

    public BorrowController(LibraryDatabase database) {
        this.database = database;
    }

    /**
     * Borrow a library item.
     *
     * @return true if successful.
     */
    public boolean borrowItem(UserAccount user, LibraryItem item) {

        if (user == null || item == null) {
            return false;
        }

        if (!item.borrowItem()) {
            return false;
        }

        BorrowRecord record = new BorrowRecord(
                item,
                user,
                LocalDate.now(),
                LocalDate.now().plusDays(14));

        user.addBorrowRecord(record);

        database.addFrequentlyAccessedItem(item);

        return true;
    }

    /**
     * Return a borrowed item.
     */
    public boolean returnItem(UserAccount user, LibraryItem item) {

        if (user == null || item == null) {
            return false;
        }

        for (BorrowRecord record : user.getBorrowHistory()) {

            if (record.getItem().equals(item)
                    && !record.isReturned()) {

                record.setReturnDate(LocalDate.now());

                item.returnItem();

                return true;
            }
        }

        return false;
    }

    /**
     * Add a reservation.
     */
    public void reserveItem(UserAccount user,
                            LibraryItem item) {

        Reservation reservation =
                new Reservation(item, user);

        database.addReservation(reservation);

    }

    /**
     * Process the next reservation.
     */
    public Reservation processNextReservation() {

        return database.nextReservation();

    }

    public Reservation processNextReservationForItem(LibraryItem item) {

        if (item == null) {
            return null;
        }

        return database.nextReservationForItem(item.getId());

    }

    public boolean cancelReservation(UserAccount user,
                                     LibraryItem item) {

        if (user == null || item == null) {
            return false;
        }

        return database.cancelReservation(
                user.getUserId(),
                item.getId());

    }

}
