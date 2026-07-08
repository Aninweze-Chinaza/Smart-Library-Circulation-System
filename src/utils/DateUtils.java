package utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Utility methods for date handling.
 */
public final class DateUtils {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern(Constants.DATE_FORMAT);

    private DateUtils() {
    }

    public static String today() {
        return LocalDate.now().format(FORMATTER);
    }

}