public class Vehicle {
    // Instance variables
    private String ownerName;
    private String vehicleType;
    
    // Class variable
    private static double registrationFee = 100.0; // Default registration fee
    
    // Constructor
    public Vehicle(String ownerName, String vehicleType) {
        this.ownerName = ownerName;
        this.vehicleType = vehicleType;
    }
    
    // Instance method to display vehicle details
    public void displayVehicleDetails() {
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Registration Fee: $" + registrationFee);
    }
    
    // Class method to update registration fee
    public static void updateRegistrationFee(double newFee) {
        if (newFee >= 0) {
            registrationFee = newFee;
            System.out.println("Registration fee updated to: $" + registrationFee);
        } else {
            System.out.println("Error: Registration fee cannot be negative");
        }
    }
    
    // Main method for testing
    public static void main(String[] args) {
        // Create some vehicles
        Vehicle v1 = new Vehicle("John Doe", "Sedan");
        Vehicle v2 = new Vehicle("Jane Smith", "SUV");
        Vehicle v3 = new Vehicle("Bob Johnson", "Motorcycle");
        
        // Display initial vehicle details
        System.out.println("Initial Vehicle Details:");
        System.out.println("-----------------------");
        v1.displayVehicleDetails();
        System.out.println();
        v2.displayVehicleDetails();
        System.out.println();
        v3.displayVehicleDetails();
        
        // Update the registration fee
        System.out.println("\nUpdating registration fee...");
        Vehicle.updateRegistrationFee(125.50);
        
        // Display vehicle details after fee update
        System.out.println("\nVehicle Details After Fee Update:");
        System.out.println("---------------------------------");
        v1.displayVehicleDetails();
        System.out.println();
        v2.displayVehicleDetails();
        System.out.println();
        v3.displayVehicleDetails();
        
        // Try to set negative fee (should show error)
        System.out.println("\nAttempting to set negative fee...");
        Vehicle.updateRegistrationFee(-50.0);
    }
}







//OUTPUT ->

// Initial Vehicle Details:
// -----------------------
// Owner Name: John Doe
// Vehicle Type: Sedan
// Registration Fee: $100.0

// Owner Name: Jane Smith
// Vehicle Type: SUV
// Registration Fee: $100.0

// Owner Name: Bob Johnson
// Vehicle Type: Motorcycle
// Registration Fee: $100.0

// Updating registration fee...
// Registration fee updated to: $125.5

// Vehicle Details After Fee Update:
// ---------------------------------
// Owner Name: John Doe
// Vehicle Type: Sedan
// Registration Fee: $125.5

// Owner Name: Jane Smith
// Vehicle Type: SUV
// Registration Fee: $125.5

// Owner Name: Bob Johnson
// Vehicle Type: Motorcycle
// Registration Fee: $125.5

// Attempting to set negative fee...
// Error: Registration fee cannot be negative