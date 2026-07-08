package model;

/**
 * Represents a magazine in the library.
 */
public class Magazine extends LibraryItem {

    private int issueNumber;
    private String month;

    public Magazine(String id,
                    String title,
                    String author,
                    int publicationYear,
                    int issueNumber,
                    String month) {

        super(id, title, author, publicationYear);

        this.issueNumber = issueNumber;
        this.month = month;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public String getMonth() {
        return month;
    }

    public void setIssueNumber(int issueNumber) {
        this.issueNumber = issueNumber;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    @Override
    public String getItemType() {
        return "Magazine";
    }

    @Override
    public String toString() {
        return super.toString()
                + String.format(" | Issue: %d | Month: %s",
                issueNumber,
                month);
    }
    private static final long serialVersionUID = 1L;
}