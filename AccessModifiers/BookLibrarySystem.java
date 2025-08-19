// Base Class
class Book {
    public String ISBN;        // Public → accessible everywhere
    protected String title;    // Protected → accessible in same package & subclass
    private String author;     // Private → accessible only inside this class

    // Constructor
    public Book(String ISBN, String title, String author) {
        this.ISBN = ISBN;
        this.title = title;
        this.author = author;
    }

    // Getter for author (since private)
    public String getAuthor() {
        return author;
    }

    // Setter for author
    public void setAuthor(String author) {
        this.author = author;
    }

    // Display Book info
    public void displayBook() {
        System.out.println("ISBN: " + ISBN);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
    }
}

// Subclass
class EBook extends Book {
    private String fileFormat;

    // Constructor (call parent using super)
    public EBook(String ISBN, String title, String author, String fileFormat) {
        super(ISBN, title, author);
        this.fileFormat = fileFormat;
    }

    // Demonstrating access modifiers
    public void displayEBook() {
        // ISBN is public → accessible
        System.out.println("ISBN: " + ISBN);

        // title is protected → accessible in subclass
        System.out.println("Title: " + title);

        // author is private → cannot access directly, must use getter
        System.out.println("Author: " + getAuthor());

        System.out.println("File Format: " + fileFormat);
    }
}

// Main Class
public class BookLibrarySystem {
    public static void main(String[] args) {
        // Create normal Book
        Book b1 = new Book("978-1234567890", "Java Programming", "John Doe");
        b1.displayBook();

        // Update author using setter
        b1.setAuthor("Jane Smith");
        System.out.println("Updated Author: " + b1.getAuthor());

        System.out.println("----------------------");

        // Create EBook
        EBook eb = new EBook("978-0987654321", "Advanced Java", "Alice Brown", "PDF");
        eb.displayEBook();
    }
}







//OUTPUT ->

// ISBN: 978-1234567890
// Title: Java Programming
// Author: John Doe
// Updated Author: Jane Smith
// ----------------------
// ISBN: 978-0987654321
// Title: Advanced Java
// Author: Alice Brown
// File Format: PDF