package model;

/**
 * Abstract parent class for all library materials.
 */
import java.io.Serializable;

public abstract class LibraryItem implements Borrowable, Serializable {

    private static final long serialVersionUID = 1L;

    private String id;
    private String title;
    private String author;
    private int publicationYear;
    private boolean available;
    private int borrowCount;

    /**
     * Constructor.
     *
     * @param id item ID
     * @param title item title
     * @param author item author
     * @param publicationYear publication year
     */
    public LibraryItem(String id, String title, String author, int publicationYear) {

        this.id = id;
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
        this.available = true;
        this.borrowCount = 0;
    }

    // --------------------
    // Getters
    // --------------------

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public int getBorrowCount() {
        return borrowCount;
    }

    @Override
    public boolean isAvailable() {
        return available;
    }

    // --------------------
    // Setters
    // --------------------

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    protected void setAvailable(boolean available) {
        this.available = available;
    }

    protected void incrementBorrowCount() {
        borrowCount++;
    }

    // --------------------
    // Borrowable Methods
    // --------------------

    @Override
    public boolean borrowItem() {

        if (!available) {
            return false;
        }

        available = false;
        borrowCount++;

        return true;
    }

    @Override
    public void returnItem() {
        available = true;
    }

    // --------------------
    // Abstract Method
    // --------------------

    /**
     * Returns the type of library item.
     *
     * @return item type
     */
    public abstract String getItemType();

    @Override
    public String toString() {
        return String.format(
                "[%s] %s | %s | %d | %s",
                id,
                title,
                author,
                publicationYear,
                available ? "Available" : "Borrowed");
    }
}