
public class Product {
    // Instance variables
    private String productName;
    private double price;
    
    // Class variable
    private static int totalProducts = 0;
    
    // Constructor
    public Product(String productName, double price) {
        this.productName = productName;
        this.price = price;
        totalProducts++; // Increment the total products count when a new product is created
    }
    
    // Instance method to display product details
    public void displayProductDetails() {
        System.out.println("Product Name: " + productName);
        System.out.println("Price: $" + price);
    }
    
    // Class method to display total number of products
    public static void displayTotalProducts() {
        System.out.println("Total Products: " + totalProducts);
    }
    
    // Main method for testing
    public static void main(String[] args) {
        // Create some products
        Product p1 = new Product("Laptop", 999.99);
        Product p2 = new Product("Smartphone", 699.99);
        Product p3 = new Product("Headphones", 149.99);
        
        // Display product details
        System.out.println("Product 1 Details:");
        p1.displayProductDetails();
        System.out.println("\nProduct 2 Details:");
        p2.displayProductDetails();
        System.out.println("\nProduct 3 Details:");
        p3.displayProductDetails();
        
        // Display total number of products
        System.out.println();
        Product.displayTotalProducts();
    }
}








// OUTPUT ->

// Product 1 Details:
// Product Name: Laptop
// Price: $999.99

// Product 2 Details:
// Product Name: Smartphone
// Price: $699.99

// Product 3 Details:
// Product Name: Headphones
// Price: $149.99

// Total Products: 3