class Books {
    private String title;
    private String author;
    private double price;
    private boolean available;

    // Constructor
    public Books(String title, String author, double price, boolean available) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.available = available;
    }

    // Method to borrow a book
    public void borrowBooks() {
        if (available) {
            available = false;
            System.out.println("You have successfully borrowed \"" + title + "\" by " + author + ".");
        } else {
            System.out.println("Sorry, \"" + title + "\" is not available right now.");
        }
    }

    // Method to display book details
    public void displayBooks() {
        System.out.println("Title: " + title + 
                           ", Author: " + author + 
                           ", Price: $" + price + 
                           ", Available: " + (available ? "Yes" : "No"));
    }

    // Main method to test
    public static void main(String[] args) {
        // Creating books
        Books b1 = new Books("Java Programming", "James Gosling", 499.99, true);
        Books b2 = new Books("Data Structures", "Mark Allen", 299.50, false);

        // Display details
        System.out.println("Before borrowing:");
        b1.displayBooks();
        b2.displayBooks();

        // Borrowing books
        System.out.println("\nBorrowing Books:");
        b1.borrowBooks();  // should succeed
        b2.borrowBooks();  // should fail

        // Display again
        System.out.println("\nAfter borrowing:");
        b1.displayBooks();
        b2.displayBooks();
    }
}











//OUTPUT ->

// Before borrowing:
// Title: Java Programming, Author: James Gosling, Price: $499.99, Available: Yes
// Title: Data Structures, Author: Mark Allen, Price: $299.5, Available: No

// Borrowing Books:
// You have successfully borrowed "Java Programming" by James Gosling.
// Sorry, "Data Structures" is not available right now.

// After borrowing:
// Title: Java Programming, Author: James Gosling, Price: $499.99, Available: No
// Title: Data Structures, Author: Mark Allen, Price: $299.5, Available: No