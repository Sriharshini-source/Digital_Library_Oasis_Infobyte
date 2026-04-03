# Digital Library Management System

A Java Swing desktop application for managing a library's book inventory — add, view, search, issue, return, and delete books through a clean GUI.

---

## Overview

The Digital Library Management System provides a simple interface for librarians to maintain a collection of books in memory. Each book tracks its ID, title, author, and availability status. All operations are performed via on-screen buttons and dialog prompts, with results displayed instantly in the main text area.

---

## Features

- Add new books with a unique ID, title, and author
- View the full list of all books with their current status
- Search books by title (case-insensitive)
- Issue a book to a borrower (marks it as "Issued")
- Return a previously issued book (marks it as "Available")
- Delete a book from the collection by ID
- Colour-coded action buttons for quick navigation
- Scrollable display area for large collections
- Dark-themed header and button panel for a professional look

---

## Project Structure

```
LibraryGUI/
├── LibraryGUI.java    # Main GUI class (JFrame) — handles UI and all actions
└── Book.java          # Book model class (defined inside LibraryGUI.java)
```

> Both classes live in a single file — `Book` is a package-level class above `LibraryGUI`.

---

## Requirements

- Java Development Kit (JDK) 8 or higher
- Any OS that supports Java Swing (Windows, macOS, Linux)

---

## How to Run

### 1. Compile

```bash
javac LibraryGUI.java
```

### 2. Run

```bash
java LibraryGUI
```

The application window (700 × 500 px) opens centred on your screen.

> **Note:** The icon path `G:\Oasis_Infobyte projects\books.png` is hardcoded. Update this line in the constructor to point to a valid image on your machine, or remove it to use the default Java icon:
> ```java
> ImageIcon icon = new ImageIcon("path/to/your/books.png");
> ```

---

## How to Use

| Button | Action | Input Required |
|--------|--------|----------------|
| **Add Book** | Adds a new book to the library | Book ID (number), Title, Author |
| **View Books** | Displays all books and their status | None |
| **Search Book** | Finds a book by its title | Title (case-insensitive) |
| **Issue Book** | Marks a book as issued | Book ID |
| **Return Book** | Marks an issued book as available | Book ID |
| **Delete Book** | Removes a book from the list | Book ID |

---

## Class Structure

### `Book`

A plain data class representing a single library book.

| Field / Method | Type | Description |
|----------------|------|-------------|
| `id` | `int` | Unique identifier for the book |
| `title` | `String` | Title of the book |
| `author` | `String` | Author's name |
| `issued` | `boolean` | `true` if currently issued, `false` if available |
| `toString()` | `String` | Returns a formatted summary: `ID \| Title \| Author \| Status` |

### `LibraryGUI`

Main application class extending `JFrame`.

| Method | Description |
|--------|-------------|
| `LibraryGUI()` | Builds the full UI — header, display area, and button panel |
| `createButton(text, color)` | Factory method for styled, coloured buttons |
| `addBook()` | Prompts for book details and adds to the `ArrayList` |
| `viewBooks()` | Iterates the list and prints all books to the display area |
| `searchBook()` | Searches by title using case-insensitive comparison |
| `issueBook()` | Finds a book by ID and sets `issued = true` |
| `returnBook()` | Finds a book by ID and sets `issued = false` |
| `deleteBook()` | Removes a book from the list using `removeIf` by ID |

---

## UI Layout

```
┌─────────────────────────────────────────┐
│       DIGITAL LIBRARY MANAGEMENT        │  ← Dark header (JLabel)
├─────────────────────────────────────────┤
│                                         │
│   [Display Area — JTextArea]            │  ← Scrollable output panel
│                                         │
├─────────────────────────────────────────┤
│  Add Book  │ View Books │ Search Book   │
│  Issue Book│ Return Book│ Delete Book   │  ← 2×3 button grid
└─────────────────────────────────────────┘
```

---

## Data Storage

Book data is stored in an **in-memory `ArrayList<Book>`**. All records are lost when the application is closed. To persist data across sessions, consider integrating a file-based store (CSV / JSON) or a database (SQLite via JDBC).

---

## Known Limitations

- No duplicate ID validation when adding a book
- `issueBook()`, `returnBook()`, and `deleteBook()` will throw a `NumberFormatException` if a non-numeric ID is entered (no try-catch guard)
- Data is not saved to disk — all records are lost on exit
- Icon path is hardcoded to an absolute Windows path and must be updated before running on other machines

---

## Built With

- **Java Swing** — UI framework (`JFrame`, `JPanel`, `JTextArea`, `JButton`, `JScrollPane`)
- **`java.util.ArrayList`** — in-memory book storage
- **`javax.swing.JOptionPane`** — dialog-based user input

---

## Author

Developed as part of the **Oasis Infobyte** internship project series.
