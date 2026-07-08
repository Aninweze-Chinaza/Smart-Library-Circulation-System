package model;

/**
 * Represents a book in the library.
 */
public class Book extends LibraryItem {

    private static final long serialVersionUID = 1L;

    private String isbn;
    private String publisher;

    public Book(String id,
                String title,
                String author,
                int publicationYear,
                String isbn,
                String publisher) {

        super(id, title, author, publicationYear);

        this.isbn = isbn;
        this.publisher = publisher;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    @Override
    public String getItemType() {
        return "Book";
    }

    @Override
    public String toString() {
        return super.toString()
                + String.format(" | ISBN: %s | Publisher: %s",
                isbn,
                publisher);
    }
}