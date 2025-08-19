public class Book {
    // Attributes
    private String title;
    private String author;
    private double price;

    // Default constructor
    public Book() {
        this.title = "Unknown";
        this.author = "Unknown";
        this.price = 0.0;
    }

    // Parameterized constructor
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // Getter methods
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    // Setter methods
    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Method to display book information
    public void displayInfo() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: $" + price);
    }

    // Main method for testing
    public static void main(String[] args) {
        // Create books using different constructors
        Book book1 = new Book(); // Default constructor
        Book book2 = new Book("Java Programming", "John Smith", 49.99); // Parameterized constructor

        // Display book information
        System.out.println("Book 1 (Default):");
        book1.displayInfo();
        
        System.out.println("\nBook 2 (Custom):");
        book2.displayInfo();

        // Modify book1 using setters
        book1.setTitle("Python Basics");
        book1.setAuthor("Alice Johnson");
        book1.setPrice(39.99);

        System.out.println("\nBook 1 (After Modification):");
        book1.displayInfo();
    }
}








//OUTPUT ->

// Book 1 (Default):
// Title: Unknown
// Author: Unknown
// Price: $0.0

// Book 2 (Custom):
// Title: Java Programming
// Author: John Smith
// Price: $49.99

// Book 1 (After Modification):
// Title: Python Basics
// Author: Alice Johnson
// Price: $39.99
