package model;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

/**
 * Represents a library user.
 */
public class UserAccount implements Serializable {

    private static final long serialVersionUID = 1L;

    private String userId;
    private String fullName;
    private String email;
    private String phoneNumber;

    // Composition: A user owns multiple borrow records.
    private List<BorrowRecord> borrowHistory;

    public UserAccount(String userId,
                       String fullName,
                       String email,
                       String phoneNumber) {

        this.userId = userId;
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.borrowHistory = new ArrayList<>();
    }

    public String getUserId() {
        return userId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public List<BorrowRecord> getBorrowHistory() {
        return borrowHistory;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void addBorrowRecord(BorrowRecord record) {
        borrowHistory.add(record);
    }

    @Override
    public String toString() {
        return userId + " - " + fullName;
    }
}