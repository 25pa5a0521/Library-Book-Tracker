import java.io.*;
import java.util.*;

public class BookManagement {
    private static final String FILE_NAME = "books.txt";

    public static List<Book> loadBooks() {
        List<Book> books = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) return books;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                Book b = Book.fromString(line);
                if (b != null) books.add(b);
            }
        } catch (IOException e) {
            System.out.println("Error reading books: " + e.getMessage());
        }
        return books;
    }

    public static void saveBooks(List<Book> books) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Book b : books) {
                pw.println(b.toString());
            }
        } catch (IOException e) {
            System.out.println("Error saving books: " + e.getMessage());
        }
    }

    public static void addBook(String id, String title, String author) {
        List<Book> books = loadBooks();
        books.add(new Book(id, title, author, "Available", "None", "N/A"));
        saveBooks(books);
        System.out.println("Book added successfully.");
    }

    public static void displayAllBooks() {
        List<Book> books = loadBooks();
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }
        System.out.println("\n--- Library Catalog ---");
        for (Book b : books) {
            System.out.printf("ID: %s | Title: %s | Author: %s | Status: %s | Borrowed By: %s | Due: %s%n",
                    b.id, b.title, b.author, b.status, b.borrowedBy, b.dueDate);
        }
    }

    public static void updateBookStatus(String id, String newStatus) {
        List<Book> books = loadBooks();
        for (Book b : books) {
            if (b.id.equals(id)) {
                b.status = newStatus;
                saveBooks(books);
                System.out.println("Book status updated to " + newStatus + ".");
                return;
            }
        }
        System.out.println("Book ID not found.");
    }
}