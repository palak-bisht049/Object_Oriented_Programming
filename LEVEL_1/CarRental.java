class CarRental {
    private String customerName;
    private String carModel;
    private int rentalDays;

    // Default constructor
    public CarRental() {
        this.customerName = "Unknown Customer";
        this.carModel = "Standard";
        this.rentalDays = 1;
    }

    // Parameterized constructor
    public CarRental(String customerName, String carModel, int rentalDays) {
        this.customerName = customerName;
        this.carModel = carModel;
        this.rentalDays = rentalDays;
    }

    // Copy constructor
    public CarRental(CarRental other) {
        this.customerName = other.customerName;
        this.carModel = other.carModel;
        this.rentalDays = other.rentalDays;
    }

    // Method to calculate total cost
    public double calculateTotalCost() {
        double ratePerDay;

        // Setting rate based on car model
        switch (carModel.toLowerCase()) {
            case "suv":
                ratePerDay = 3000; // Rs per day
                break;
            case "sedan":
                ratePerDay = 2000;
                break;
            case "hatchback":
                ratePerDay = 1500;
                break;
            default:
                ratePerDay = 1000; // Standard/basic model
        }

        return ratePerDay * rentalDays;
    }

    // Display rental details
    public void displayRental() {
        System.out.println("Customer: " + customerName +
                           ", Car Model: " + carModel +
                           ", Rental Days: " + rentalDays +
                           ", Total Cost: Rs. " + calculateTotalCost());
    }

    // Main method to test
    public static void main(String[] args) {
        // Using default constructor
        CarRental r1 = new CarRental();

        // Using parameterized constructor
        CarRental r2 = new CarRental("Alice", "SUV", 5);

        // Using copy constructor
        CarRental r3 = new CarRental(r2);

        System.out.println("Rental 1 (Default):");
        r1.displayRental();

        System.out.println("\nRental 2 (Parameterized):");
        r2.displayRental();

        System.out.println("\nRental 3 (Copied from Rental 2):");
        r3.displayRental();
    }
}















//OUTPUT ->

// Rental 1 (Default):
// Customer: Unknown Customer, Car Model: Standard, Rental Days: 1, Total Cost: Rs. 1000.0

// Rental 2 (Parameterized):
// Customer: Alice, Car Model: SUV, Rental Days: 5, Total Cost: Rs. 15000.0

// Rental 3 (Copied from Rental 2):
// Customer: Alice, Car Model: SUV, Rental Days: 5, Total Cost: Rs. 15000.0
