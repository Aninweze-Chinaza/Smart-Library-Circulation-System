package utils;

import controller.LibraryDatabase;

import java.io.*;

/**
 * Handles saving and loading of the Smart Library database.
 */
public final class FileHandler {

    /**
     * Default save location.
     */
    private static final String DATA_DIRECTORY = "resources/data";

    /**
     * Save file name.
     */
    private static final String SAVE_FILE =
            DATA_DIRECTORY + "/library_database.dat";

    private FileHandler() {
    }

    /**
     * Saves the entire database.
     *
     * @param database Library database
     * @throws IOException if saving fails
     */
    public static void saveDatabase(LibraryDatabase database)
            throws IOException {

        File directory = new File(DATA_DIRECTORY);

        if (!directory.exists()) {
            directory.mkdirs();
        }

        try (ObjectOutputStream output =
                     new ObjectOutputStream(
                             new FileOutputStream(SAVE_FILE))) {

            output.writeObject(database);

        }

    }

    /**
     * Loads the saved database.
     *
     * @return LibraryDatabase
     * @throws IOException
     * @throws ClassNotFoundException
     */
    public static LibraryDatabase loadDatabase()
            throws IOException, ClassNotFoundException {

        File file = new File(SAVE_FILE);

        if (!file.exists()) {

            return new LibraryDatabase();

        }

        try (ObjectInputStream input =
                     new ObjectInputStream(
                             new FileInputStream(file))) {

            return (LibraryDatabase) input.readObject();

        }

    }

    /**
     * Checks whether a save file exists.
     *
     * @return true if found
     */
    public static boolean saveFileExists() {

        return new File(SAVE_FILE).exists();

    }

    /**
     * Deletes the save file.
     *
     * @return true if successfully deleted
     */
    public static boolean deleteSaveFile() {

        File file = new File(SAVE_FILE);

        return file.exists() && file.delete();

    }

    /**
     * Returns the save file path.
     *
     * @return save file path
     */
    public static String getSaveFilePath() {

        return SAVE_FILE;

    }

}