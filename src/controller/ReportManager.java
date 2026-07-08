package controller;

import java.time.LocalDate;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

import model.BorrowRecord;
import model.LibraryItem;
import model.UserAccount;

/**
 * Builds text reports from the current library database.
 */
public class ReportManager {

    private final LibraryDatabase database;

    public ReportManager(LibraryDatabase database) {
        this.database = database;
    }

    public String generateMostBorrowedItemsReport() {
        StringBuilder report = new StringBuilder();
        report.append("MOST BORROWED ITEMS\n");
        report.append("===================\n\n");

        boolean hasBorrowedItem = false;

        for (LibraryItem item : database.getLibraryItems()) {
            if (item.getBorrowCount() > 0) {
                hasBorrowedItem = true;
                report.append(item.getId())
                        .append(" | ")
                        .append(item.getTitle())
                        .append(" | Borrowed ")
                        .append(item.getBorrowCount())
                        .append(" time(s)\n");
            }
        }

        if (!hasBorrowedItem) {
            report.append("No items have been borrowed yet.\n");
        }

        return report.toString();
    }

    public String generateOverdueUsersReport() {
        StringBuilder report = new StringBuilder();
        report.append("USERS WITH OVERDUE ITEMS\n");
        report.append("========================\n\n");

        boolean hasOverdueUser = false;

        for (UserAccount user : database.getUsers().values()) {
            for (BorrowRecord record : user.getBorrowHistory()) {
                if (record.isOverdue()) {
                    hasOverdueUser = true;
                    report.append(user.getUserId())
                            .append(" | ")
                            .append(user.getFullName())
                            .append(" | ")
                            .append(record.getItem().getTitle())
                            .append(" | Due: ")
                            .append(record.getDueDate())
                            .append("\n");
                }
            }
        }

        if (!hasOverdueUser) {
            report.append("No overdue items found as of ")
                    .append(LocalDate.now())
                    .append(".\n");
        }

        return report.toString();
    }

    public String generateCategoryDistributionReport() {
        StringBuilder report = new StringBuilder();
        Map<String, Integer> categoryCounts =
                countCategoriesRecursively(database.getLibraryItems(), 0);

        report.append("CATEGORY DISTRIBUTION\n");
        report.append("=====================\n\n");

        if (categoryCounts.isEmpty()) {
            report.append("No library items available.\n");
            return report.toString();
        }

        for (Map.Entry<String, Integer> entry : categoryCounts.entrySet()) {
            report.append(entry.getKey())
                    .append(": ")
                    .append(entry.getValue())
                    .append("\n");
        }

        return report.toString();
    }

    private Map<String, Integer> countCategoriesRecursively(
            List<LibraryItem> items,
            int index) {

        Map<String, Integer> counts = new HashMap<>();

        if (index >= items.size()) {
            return counts;
        }

        LibraryItem currentItem = items.get(index);
        counts.put(currentItem.getItemType(), 1);

        Map<String, Integer> remainingCounts =
                countCategoriesRecursively(items, index + 1);

        for (Map.Entry<String, Integer> entry : remainingCounts.entrySet()) {
            counts.put(
                    entry.getKey(),
                    counts.getOrDefault(entry.getKey(), 0)
                            + entry.getValue());
        }

        return counts;
    }

    public String generateBorrowingStatisticsReport() {
        int totalBorrowRecords = 0;
        int activeBorrowings = 0;
        int returnedBorrowings = 0;

        for (UserAccount user : database.getUsers().values()) {
            for (BorrowRecord record : user.getBorrowHistory()) {
                totalBorrowRecords++;
                if (record.isReturned()) {
                    returnedBorrowings++;
                } else {
                    activeBorrowings++;
                }
            }
        }

        StringBuilder report = new StringBuilder();
        report.append("BORROWING STATISTICS\n");
        report.append("====================\n\n");
        report.append("Total borrow records: ").append(totalBorrowRecords).append("\n");
        report.append("Active borrowings: ").append(activeBorrowings).append("\n");
        report.append("Returned borrowings: ").append(returnedBorrowings).append("\n");
        report.append("Reservations waiting: ")
                .append(database.getReservationQueue().size())
                .append("\n");

        return report.toString();
    }

    public String generateAvailabilityReport() {
        int available = 0;
        int borrowed = 0;

        for (LibraryItem item : database.getLibraryItems()) {
            if (item.isAvailable()) {
                available++;
            } else {
                borrowed++;
            }
        }

        StringBuilder report = new StringBuilder();
        report.append("AVAILABLE VS BORROWED ITEMS\n");
        report.append("===========================\n\n");
        report.append("Available items: ").append(available).append("\n");
        report.append("Borrowed items: ").append(borrowed).append("\n");
        report.append("Total items: ").append(database.getLibraryItems().size()).append("\n");

        return report.toString();
    }

    public String generateFullReport() {
        return generateMostBorrowedItemsReport()
                + "\n"
                + generateOverdueUsersReport()
                + "\n"
                + generateCategoryDistributionReport()
                + "\n"
                + generateBorrowingStatisticsReport()
                + "\n"
                + generateAvailabilityReport();
    }
}
