import java.util.ArrayList;

class CartItem {
    private String itemName;
    private double price;
    private int quantity;

    public CartItem(String itemName, double price, int quantity) {
        this.itemName = itemName;
        this.price = price;
        this.quantity = quantity;
    }

    // Getters and setters
    public String getItemName() {
        return itemName;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        return price * quantity;
    }
}

class ShoppingCart {
    private ArrayList<CartItem> items;

    public ShoppingCart() {
        items = new ArrayList<>();
    }

    // Add item to cart
    public void addItem(String itemName, double price, int quantity) {
        // Check if item already exists in cart
        for (CartItem item : items) {
            if (item.getItemName().equalsIgnoreCase(itemName)) {
                item.setQuantity(item.getQuantity() + quantity);
                System.out.println(quantity + " more " + itemName + "(s) added to cart.");
                return;
            }
        }
        
        // If item doesn't exist, add new item
        items.add(new CartItem(itemName, price, quantity));
        System.out.println(quantity + " " + itemName + "(s) added to cart.");
    }

    // Remove item from cart
    public void removeItem(String itemName, int quantityToRemove) {
        for (int i = 0; i < items.size(); i++) {
            CartItem item = items.get(i);
            if (item.getItemName().equalsIgnoreCase(itemName)) {
                if (quantityToRemove >= item.getQuantity()) {
                    items.remove(i);
                    System.out.println("All " + itemName + "(s) removed from cart.");
                } else {
                    item.setQuantity(item.getQuantity() - quantityToRemove);
                    System.out.println(quantityToRemove + " " + itemName + "(s) removed from cart.");
                }
                return;
            }
        }
        System.out.println(itemName + " not found in cart.");
    }

    // Calculate total cost
    public double calculateTotalCost() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getTotalPrice();
        }
        return total;
    }

    // Display cart contents
    public void displayCart() {
        if (items.isEmpty()) {
            System.out.println("Your shopping cart is empty.");
            return;
        }

        System.out.println("\nShopping Cart Contents:");
        System.out.println("-----------------------");
        for (CartItem item : items) {
            System.out.printf("%-20s %5d x $%-8.2f = $%.2f\n",
                            item.getItemName(),
                            item.getQuantity(),
                            item.getPrice(),
                            item.getTotalPrice());
        }
        System.out.println("-----------------------");
        System.out.printf("TOTAL: $%.2f\n\n", calculateTotalCost());
    }

    // Clear the entire cart
    public void clearCart() {
        items.clear();
        System.out.println("Shopping cart cleared.");
    }

    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();

        // Test the shopping cart
        cart.addItem("Laptop", 999.99, 1);
        cart.addItem("Mouse", 24.99, 2);
        cart.addItem("Keyboard", 49.99, 1);
        cart.displayCart();

        cart.addItem("Mouse", 24.99, 1); // Add more of existing item
        cart.displayCart();

        cart.removeItem("Mouse", 1); // Remove some quantity
        cart.displayCart();

        cart.removeItem("Keyboard", 1); // Remove all of one item
        cart.displayCart();

        cart.removeItem("Monitor", 1); // Try to remove non-existent item
        cart.displayCart();

        cart.clearCart();
        cart.displayCart();
    }
}







//OUTPUT ->
// 1 Laptop(s) added to cart.
// 2 Mouse(s) added to cart.
// 1 Keyboard(s) added to cart.

// Shopping Cart Contents:
// -----------------------
// Laptop                   1 x $999.99   = $999.99
// Mouse                    2 x $24.99    = $49.98
// Keyboard                 1 x $49.99    = $49.99
// -----------------------
// TOTAL: $1099.96

// 1 more Mouse(s) added to cart.

// Shopping Cart Contents:
// -----------------------
// Laptop                   1 x $999.99   = $999.99
// Mouse                    3 x $24.99    = $74.97
// Keyboard                 1 x $49.99    = $49.99
// -----------------------
// TOTAL: $1124.95

// 1 Mouse(s) removed from cart.

// Shopping Cart Contents:
// -----------------------
// Laptop                   1 x $999.99   = $999.99
// Mouse                    2 x $24.99    = $49.98
// Keyboard                 1 x $49.99    = $49.99
// -----------------------
// TOTAL: $1099.96

// All Keyboard(s) removed from cart.

// Shopping Cart Contents:
// -----------------------
// Laptop                   1 x $999.99   = $999.99
// Mouse                    2 x $24.99    = $49.98
// -----------------------
// TOTAL: $1049.97

// Monitor not found in cart.

// Shopping Cart Contents:
// -----------------------
// Laptop                   1 x $999.99   = $999.99
// Mouse                    2 x $24.99    = $49.98
// -----------------------
// TOTAL: $1049.97

// Shopping cart cleared.
// Your shopping cart is empty.
