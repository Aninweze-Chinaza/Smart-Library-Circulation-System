package model;

import java.time.LocalDateTime;
import java.io.Serializable;

/**
 * Represents a reservation for a library item.
 */
public class Reservation implements Serializable {

    private static final long serialVersionUID = 1L;

    private LibraryItem item;
    private UserAccount user;
    private LocalDateTime reservationDate;

    public Reservation(LibraryItem item,
                       UserAccount user) {

        this.item = item;
        this.user = user;
        this.reservationDate = LocalDateTime.now();

    }

    public LibraryItem getItem() {
        return item;
    }

    public UserAccount getUser() {
        return user;
    }

    public LocalDateTime getReservationDate() {
        return reservationDate;
    }

    @Override
    public String toString() {

        return user.getFullName()
                + " reserved "
                + item.getTitle();

    }

}