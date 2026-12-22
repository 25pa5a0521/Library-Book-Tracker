# Project Details: Library Book Tracker

## Overview
This project tracks library books and borrowing records using a simple menu-driven Java console application.

## Module Division
### Module 1: Book Management (`src/BookManagement.java`)
- Add new books (ID, title, author)
- Display all books in the library
- Update book availability status (`Available` / `Issued`)
- Save and load book records from `books.txt`

### Module 2: Book Borrowing (`src/BookBorrowing.java`)
- Issue an available book to a student with a due date
- Return a borrowed book
- Display all currently issued books

## Implementation Notes – Module 1 (Student 1)
- Implemented `loadBooks()` and `saveBooks()` using `BufferedReader` and `PrintWriter` to persist data in `books.txt`.
- Implemented `addBook()`, `displayAllBooks()`, and `updateBookStatus()`.