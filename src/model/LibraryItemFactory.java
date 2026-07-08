package model;

/**
 * Factory class for creating LibraryItem objects.
 */
public final class LibraryItemFactory {

    private LibraryItemFactory() {
        // Prevent instantiation
    }

    /**
     * Creates a LibraryItem based on its type.
     *
     * @param type The item type (Book, Magazine, Journal)
     * @param id Item ID
     * @param title Item title
     * @param author Item author
     * @param publicationYear Publication year
     * @param extra1 Type-specific field
     * @param extra2 Type-specific field
     * @return LibraryItem
     * @throws IllegalArgumentException if the type is invalid
     */
    public static LibraryItem createItem(
            String type,
            String id,
            String title,
            String author,
            int publicationYear,
            String extra1,
            String extra2) {

        switch (type.toLowerCase()) {

            case "book":

                return new Book(
                        id,
                        title,
                        author,
                        publicationYear,
                        extra1,          // ISBN
                        extra2);         // Publisher

            case "magazine":

                return new Magazine(
                        id,
                        title,
                        author,
                        publicationYear,
                        Integer.parseInt(extra1),   // Issue Number
                        extra2);                    // Month

            case "journal":

                return new Journal(
                        id,
                        title,
                        author,
                        publicationYear,
                        Integer.parseInt(extra1),   // Volume
                        Integer.parseInt(extra2));  // Issue

            default:

                throw new IllegalArgumentException(
                        "Unknown library item type: " + type);
        }

    }

}