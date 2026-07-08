package model;

/**
 * Defines borrowing operations for library items.
 */
public interface Borrowable {

    /**
     * Borrow the item.
     *
     * @return true if borrowing succeeds, otherwise false.
     */
    boolean borrowItem();

    /**
     * Return the item.
     */
    void returnItem();

    /**
     * Checks whether the item is available.
     *
     * @return true if available.
     */
    boolean isAvailable();
}