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
}