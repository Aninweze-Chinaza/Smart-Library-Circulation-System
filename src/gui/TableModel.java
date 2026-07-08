package gui;

import controller.LibraryDatabase;

/**
 * Required GUI table model class for the project specification.
 *
 * The implementation lives in LibraryTableModel; this class keeps the
 * assessment-facing class name while preserving the working code.
 */
public class TableModel extends LibraryTableModel {

    public TableModel(LibraryDatabase database) {
        super(database);
    }
}
