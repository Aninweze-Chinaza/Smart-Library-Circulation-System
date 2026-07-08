package controller;

/**
 * Holds shared application objects.
 */
public class ApplicationContext {

    private final LibraryDatabase database;
    private final LibraryManager libraryManager;
    private final BorrowController borrowController;
    private final SearchEngine searchEngine;
    private final SortingEngine sortingEngine;
    private final ReportManager reportManager;

    public ApplicationContext() {

        database = new LibraryDatabase();

        libraryManager = new LibraryManager(database);

        borrowController = new BorrowController(database);

        searchEngine = new SearchEngine();

        sortingEngine = new SortingEngine();

        reportManager = new ReportManager(database);

    }

    public LibraryDatabase getDatabase() {
        return database;
    }

    public LibraryManager getLibraryManager() {
        return libraryManager;
    }

    public BorrowController getBorrowController() {
        return borrowController;
    }

    public SearchEngine getSearchEngine() {
        return searchEngine;
    }

    public SortingEngine getSortingEngine() {
        return sortingEngine;
    }

    public ReportManager getReportManager() {
        return reportManager;
    }

}
