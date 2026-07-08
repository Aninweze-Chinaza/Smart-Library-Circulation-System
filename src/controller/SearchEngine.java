package controller;

import java.util.ArrayList;
import java.util.List;

import model.LibraryItem;

/**
 * Provides manual search algorithms for library items.
 */
public class SearchEngine {

    /**
     * Linear Search by ID.
     */
    public LibraryItem linearSearchById(List<LibraryItem> items, String id) {

        if (items == null || id == null) {
            return null;
        }

        for (LibraryItem item : items) {

            if (item.getId().equalsIgnoreCase(id)) {
                return item;
            }

        }

        return null;
    }

    /**
     * Linear Search by Title.
     */
    public List<LibraryItem> linearSearchByTitle(List<LibraryItem> items,
                                                 String title) {

        List<LibraryItem> results = new ArrayList<>();

        if (items == null || title == null) {
            return results;
        }

        for (LibraryItem item : items) {

            if (item.getTitle().toLowerCase()
                    .contains(title.toLowerCase())) {

                results.add(item);

            }

        }

        return results;
    }

    /**
     * Linear Search by Author.
     */
    public List<LibraryItem> linearSearchByAuthor(List<LibraryItem> items,
                                                  String author) {

        List<LibraryItem> results = new ArrayList<>();

        if (items == null || author == null) {
            return results;
        }

        for (LibraryItem item : items) {

            if (item.getAuthor().toLowerCase()
                    .contains(author.toLowerCase())) {

                results.add(item);

            }

        }

        return results;
    }

    /**
     * Linear Search by Item Type.
     */
    public List<LibraryItem> linearSearchByType(List<LibraryItem> items,
                                                String type) {

        List<LibraryItem> results = new ArrayList<>();

        if (items == null || type == null) {
            return results;
        }

        for (LibraryItem item : items) {

            if (item.getItemType()
                    .equalsIgnoreCase(type)) {

                results.add(item);

            }

        }

        return results;
    }

    /**
     * Binary Search by Title.
     *
     * NOTE:
     * The list MUST already be sorted alphabetically by title.
     */
    public LibraryItem binarySearchByTitle(List<LibraryItem> items,
                                           String title) {

        int left = 0;
        int right = items.size() - 1;

        while (left <= right) {

            int mid = (left + right) / 2;

            LibraryItem current = items.get(mid);

            int comparison =
                    current.getTitle()
                           .compareToIgnoreCase(title);

            if (comparison == 0) {
                return current;
            }

            if (comparison < 0) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }

        }

        return null;
    }

    /**
     * Recursive Search by Title.
     */
    public LibraryItem recursiveSearchByTitle(List<LibraryItem> items,
                                              String title) {

        return recursiveSearch(items,
                               title,
                               0);

    }

    /**
     * Helper method for recursive searching.
     */
    private LibraryItem recursiveSearch(List<LibraryItem> items,
                                        String title,
                                        int index) {

        if (index >= items.size()) {
            return null;
        }

        LibraryItem current = items.get(index);

        if (current.getTitle()
                   .equalsIgnoreCase(title)) {

            return current;

        }

        return recursiveSearch(items,
                               title,
                               index + 1);

    }

}