package model;

import java.time.LocalDateTime;
import java.io.Serializable;

/**
 * Represents a system notification.
 */
public class Notification implements Serializable {

    private static final long serialVersionUID = 1L;
    private String title;
    private String message;
    private LocalDateTime createdAt;
    private boolean read;

    public Notification(String title,
                        String message) {

        this.title = title;
        this.message = message;
        this.createdAt = LocalDateTime.now();
        this.read = false;

    }

    public String getTitle() {
        return title;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public boolean isRead() {
        return read;
    }

    public void markAsRead() {
        read = true;
    }

    @Override
    public String toString() {

        return title + " : " + message;

    }

}