class Item {
    String itemCode;
    String itemName;
    double price;

    public Item(String itemCode, String itemName, double price) {
        this.itemCode = itemCode;
        this.itemName = itemName;
        this.price = price;
    }

    public void displayDetails() {
        System.out.println("Item Code: " + itemCode);
        System.out.println("Item Name: " + itemName);
        System.out.printf("Price per unit: $%.2f\n", price);
    }

    public double calculateTotalCost(int quantity) {
        double total = price * quantity;
        System.out.printf("Total cost for %d %s(s): $%.2f\n", quantity, itemName, total);
        return total;
    }

    public static void main(String[] args) {
        Item item1 = new Item("I1001", "Laptop", 899.99);
        item1.displayDetails();
        item1.calculateTotalCost(3);
    }
}








//OUTPUT->
// Item Code: I1001
// Item Name: Laptop
// Price per unit: $899.99
// Total cost for 3 Laptop(s): $2699.97


