package utils;

import java.util.UUID;

/**
 * Generates unique IDs for library objects.
 */
public final class IDGenerator {

    private IDGenerator() {
    }

    /**
     * Generates an ID with the default random length.
     *
     * @param prefix readable ID prefix
     * @return generated ID
     */
    public static String generateID(String prefix) {
        return generateID(prefix, 8);
    }

    /**
     * Overloaded ID generator that allows a custom random length.
     *
     * @param prefix readable ID prefix
     * @param randomLength number of random characters to use
     * @return generated ID
     */
    public static String generateID(String prefix, int randomLength) {
        int safeLength = Math.max(1, Math.min(randomLength, 32));

        return prefix + "-"
                + UUID.randomUUID()
                        .toString()
                        .replace("-", "")
                        .substring(0, safeLength)
                        .toUpperCase();
    }

}
