package model;

import java.time.LocalDate;
import java.io.Serializable;

/**
 * Represents one borrowing transaction.
 */
public class BorrowRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    private LibraryItem item;
    private UserAccount user;

    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    public BorrowRecord(LibraryItem item,
                        UserAccount user,
                        LocalDate borrowDate,
                        LocalDate dueDate) {

        this.item = item;
        this.user = user;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    public LibraryItem getItem() {
        return item;
    }

    public UserAccount getUser() {
        return user;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public boolean isReturned() {
        return returnDate != null;
    }

    public boolean isOverdue() {
        return !isReturned() &&
               LocalDate.now().isAfter(dueDate);
    }

    @Override
    public String toString() {

        return item.getTitle()
                + " borrowed by "
                + user.getFullName();

    }
}