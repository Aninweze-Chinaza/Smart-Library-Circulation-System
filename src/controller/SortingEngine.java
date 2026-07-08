package controller;

import java.util.ArrayList;
import java.util.List;

import model.LibraryItem;

/**
 * Provides manual sorting algorithms for library items.
 */
public class SortingEngine {

    public enum SortField {
        TITLE,
        AUTHOR,
        YEAR
    }

    // ======================================================
    // SELECTION SORT
    // ======================================================

    public void selectionSort(List<LibraryItem> items, SortField field) {

        int n = items.size();

        for (int i = 0; i < n - 1; i++) {

            int minIndex = i;

            for (int j = i + 1; j < n; j++) {

                if (compare(items.get(j), items.get(minIndex), field) < 0) {

                    minIndex = j;

                }

            }

            swap(items, i, minIndex);

        }

    }

    // ======================================================
    // INSERTION SORT
    // ======================================================

    public void insertionSort(List<LibraryItem> items, SortField field) {

        for (int i = 1; i < items.size(); i++) {

            LibraryItem key = items.get(i);

            int j = i - 1;

            while (j >= 0 &&
                    compare(items.get(j), key, field) > 0) {

                items.set(j + 1, items.get(j));

                j--;

            }

            items.set(j + 1, key);

        }

    }

    // ======================================================
    // MERGE SORT
    // ======================================================

    public void mergeSort(List<LibraryItem> items,
                          SortField field) {

        if (items.size() <= 1) {
            return;
        }

        int middle = items.size() / 2;

        List<LibraryItem> left =
                new ArrayList<>(items.subList(0, middle));

        List<LibraryItem> right =
                new ArrayList<>(items.subList(middle, items.size()));

        mergeSort(left, field);

        mergeSort(right, field);

        merge(items, left, right, field);

    }

    private void merge(List<LibraryItem> items,
                       List<LibraryItem> left,
                       List<LibraryItem> right,
                       SortField field) {

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < left.size() && j < right.size()) {

            if (compare(left.get(i), right.get(j), field) <= 0) {

                items.set(k++, left.get(i++));

            } else {

                items.set(k++, right.get(j++));

            }

        }

        while (i < left.size()) {

            items.set(k++, left.get(i++));

        }

        while (j < right.size()) {

            items.set(k++, right.get(j++));

        }

    }

    // ======================================================
    // QUICK SORT
    // ======================================================

    public void quickSort(List<LibraryItem> items,
                          SortField field) {

        quickSort(items,
                0,
                items.size() - 1,
                field);

    }

    private void quickSort(List<LibraryItem> items,
                           int low,
                           int high,
                           SortField field) {

        if (low < high) {

            int pivot =
                    partition(items, low, high, field);

            quickSort(items,
                    low,
                    pivot - 1,
                    field);

            quickSort(items,
                    pivot + 1,
                    high,
                    field);

        }

    }

    private int partition(List<LibraryItem> items,
                          int low,
                          int high,
                          SortField field) {

        LibraryItem pivot = items.get(high);

        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (compare(items.get(j), pivot, field) <= 0) {

                i++;

                swap(items, i, j);

            }

        }

        swap(items, i + 1, high);

        return i + 1;

    }

    // ======================================================
    // HELPER METHODS
    // ======================================================

    private int compare(LibraryItem a,
                        LibraryItem b,
                        SortField field) {

        switch (field) {

            case TITLE:
                return a.getTitle()
                        .compareToIgnoreCase(b.getTitle());

            case AUTHOR:
                return a.getAuthor()
                        .compareToIgnoreCase(b.getAuthor());

            case YEAR:
                return Integer.compare(
                        a.getPublicationYear(),
                        b.getPublicationYear());

            default:
                return 0;

        }

    }

    private void swap(List<LibraryItem> items,
                      int first,
                      int second) {

        LibraryItem temp = items.get(first);

        items.set(first, items.get(second));

        items.set(second, temp);

    }

}