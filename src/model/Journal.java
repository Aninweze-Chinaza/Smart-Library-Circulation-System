package model;

/**
 * Represents an academic journal.
 */
public class Journal extends LibraryItem {

    private int volume;
    private int issue;

    public Journal(String id,
                   String title,
                   String author,
                   int publicationYear,
                   int volume,
                   int issue) {

        super(id, title, author, publicationYear);

        this.volume = volume;
        this.issue = issue;
    }

    public int getVolume() {
        return volume;
    }

    public int getIssue() {
        return issue;
    }

    public void setVolume(int volume) {
        this.volume = volume;
    }

    public void setIssue(int issue) {
        this.issue = issue;
    }

    @Override
    public String getItemType() {
        return "Journal";
    }

    @Override
    public String toString() {
        return super.toString()
                + String.format(" | Volume: %d | Issue: %d",
                volume,
                issue);
    }
    private static final long serialVersionUID = 1L;
}