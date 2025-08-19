class Book {
    String title;
    String author;
    double price;

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public void displayDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.printf("Price: $%.2f\n", price);
    }

    public static void main(String[] args) {
        Book book1 = new Book("Java Programming", "James Gosling", 39.99);
        book1.displayDetails();
    }
}







//OUTPUT->
// Title: Java Programming
// Author: James Gosling
// Price: $39.99