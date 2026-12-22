public class Book {
    public String id;
    public String title;
    public String author;
    public String status;      // Available / Issued
    public String borrowedBy;  // Student name or "None"
    public String dueDate;     // Due date or "N/A"

    public Book(String id, String title, String author, String status, String borrowedBy, String dueDate) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.status = status;
        this.borrowedBy = borrowedBy;
        this.dueDate = dueDate;
    }

    @Override
    public String toString() {
        return id + "," + title + "," + author + "," + status + "," + borrowedBy + "," + dueDate;
    }

    public static Book fromString(String line) {
        String[] parts = line.split(",");
        if (parts.length < 6) return null;
        return new Book(parts[0], parts[1], parts[2], parts[3], parts[4], parts[5]);
    }
}