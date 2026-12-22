import java.util.*;

public class BookBorrowing {

    public static void issueBook(String id, String studentName, String dueDate) {
        List<Book> books = BookManagement.loadBooks();
        for (Book b : books) {
            if (b.id.equals(id)) {
                if (b.status.equalsIgnoreCase("Issued")) {
                    System.out.println("This book is already issued to " + b.borrowedBy + ".");
                    return;
                }
                b.status = "Issued";
                b.borrowedBy = studentName;
                b.dueDate = dueDate;
                BookManagement.saveBooks(books);
                System.out.println("Book issued to " + studentName + " (Due: " + dueDate + ").");
                return;
            }
        }
        System.out.println("Book ID not found.");
    }

    public static void returnBook(String id) {
        List<Book> books = BookManagement.loadBooks();
        for (Book b : books) {
            if (b.id.equals(id)) {
                b.status = "Available";
                b.borrowedBy = "None";
                b.dueDate = "N/A";
                BookManagement.saveBooks(books);
                System.out.println("Book returned successfully.");
                return;
            }
        }
        System.out.println("Book ID not found.");
    }

    public static void displayIssuedBooks() {
        List<Book> books = BookManagement.loadBooks();
        System.out.println("\n--- Currently Issued Books ---");
        boolean found = false;
        for (Book b : books) {
            if (b.status.equalsIgnoreCase("Issued")) {
                System.out.printf("ID: %s | Title: %s | Borrowed By: %s | Due Date: %s%n",
                        b.id, b.title, b.borrowedBy, b.dueDate);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books are currently issued.");
        }
    }
}

