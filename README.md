# SmartLibraryCirculationSystem

A desktop-based **Smart Library Circulation and Automation System** developed in Java Swing as part of the COS 202 (Object-Oriented Programming) laboratory project.

The application provides an integrated platform for managing library materials, user accounts, borrowing and returning of items, reservations, searching, sorting, reporting, notifications, and persistent storage. It demonstrates the practical application of Object-Oriented Programming concepts, efficient data structures, classic searching and sorting algorithms, and graphical user interface development.

---

## Features

### Library Management
- Add new library items
- Edit existing library items
- Delete library items
- Undo deleted items
- View all library resources

### User Management
- Register library users
- Update user information
- View registered users

### Circulation Management
- Borrow library items
- Return borrowed items
- Reserve unavailable items
- Track borrowing records

### Search
- Search by Item ID
- Search by Title
- Search by Author
- Search by Item Type

Supported search algorithms:

- Linear Search
- Binary Search
- Recursive Search

### Sorting

Sort library records using:

- Selection Sort
- Insertion Sort
- Merge Sort
- Quick Sort

Sorting can be performed using available item attributes such as title, author, and publication year.

### Reports

Generate reports for:

- Library inventory
- Borrowing activities
- User records

### Notifications

The system supports automated notifications and reminders for library activities.

### Data Persistence

The application stores library data using file handling so information can be saved and loaded between sessions.

---

# Technologies Used

| Technology | Description |
|------------|-------------|
| Language | Java |
| GUI Framework | Java Swing |
| Programming Paradigm | Object-Oriented Programming (OOP) |
| Collections | Java Collections Framework |
| IDE | Visual Studio Code / IntelliJ IDEA / NetBeans (Compatible) |

---

# Project Structure

```
SmartLibraryCirculationSystem/
│
├── src/
│   ├── controller/
│   ├── gui/
│   ├── model/
│   └── utils/
│
├── data/
│
├── README.md
└── TESTING_CHECKLIST.md
```

### Package Overview

#### model

Contains the application's core domain classes including:

- LibraryItem (Abstract)
- Book
- Magazine
- Journal
- UserAccount
- BorrowRecord
- Reservation
- Notification
- Borrowable Interface

#### controller

Contains business logic responsible for:

- Library management
- Borrowing operations
- Searching
- Sorting
- Report generation
- Database coordination

#### gui

Contains all Java Swing user interface components including:

- Main Window
- Administration Panel
- Borrow & Return Panel
- Search & Sort Panel
- Reports Panel
- Status Bar
- Table Model

#### utils

Contains helper classes including:

- File handling
- Date utilities
- Constants
- ID generation

---

# Object-Oriented Programming Concepts

The project demonstrates the following OOP principles:

- Classes and Objects
- Encapsulation
- Inheritance
- Abstraction
- Interfaces
- Polymorphism
- Composition
- Separation of Concerns

---

# Data Structures Used

| Data Structure | Purpose |
|---------------|---------|
| ArrayList | Store library items |
| HashMap | Manage user records |
| Queue | Reservation management |
| Stack | Undo deleted items |

---

# Algorithms Implemented

## Searching

- Linear Search
- Binary Search
- Recursive Search

## Sorting

- Selection Sort
- Insertion Sort
- Merge Sort
- Quick Sort

---

# Graphical User Interface

The application includes multiple Java Swing panels providing an intuitive desktop interface.

Main GUI modules include:

- Administration
- View Items
- Borrow & Return
- Search & Sort
- Reports
- Status Bar

---

# File Persistence

The application supports persistent storage using Java file handling.

Data can be:

- Saved
- Loaded
- Restored between application sessions

---

# How to Compile

## Windows PowerShell

```powershell
cd SmartLibraryCirculationSystem

javac -d out src\**\*.java
```

## Windows Command Prompt

```cmd
cd SmartLibraryCirculationSystem

javac -d out (Get-ChildItem -Recurse -Filter *.java src | Select-Object -ExpandProperty FullName)
```

> **Note:** If your Java version does not support the wildcard pattern shown above, compile the project using your IDE (VS Code, IntelliJ IDEA, or NetBeans), or compile all source files by listing them explicitly.

---

# How to Run

After successful compilation:

```cmd
java -cp out gui.AppLauncher
```



---

# COS 202 Requirements Covered

This project satisfies the major laboratory requirements by implementing:

- Java Object-Oriented Programming
- Abstract Classes
- Interfaces
- Inheritance
- Encapsulation
- Polymorphism
- Java Swing GUI
- File Handling
- Searching Algorithms
- Sorting Algorithms
- Java Collections Framework
- Reports
- Library Automation
- Borrow and Return Management

---

# Future Improvements

Possible future enhancements include:

- Database integration (MySQL/PostgreSQL)
- Barcode or QR code support
- Multi-user authentication
- Fine calculation for overdue items
- Email notification integration
- Advanced analytics dashboard
- PDF report export
- Dark mode user interface
- Online reservation portal

---

# Author

Developed as a COS 202 Object-Oriented Programming Laboratory Project.
