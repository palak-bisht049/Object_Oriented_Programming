class HotelBooking {
    private String guestName;
    private String roomType;
    private int nights;

    // Default constructor
    public HotelBooking() {
        this.guestName = "Unknown Guest";
        this.roomType = "Standard";
        this.nights = 1;
    }

    // Parameterized constructor
    public HotelBooking(String guestName, String roomType, int nights) {
        this.guestName = guestName;
        this.roomType = roomType;
        this.nights = nights;
    }

    // Copy constructor
    public HotelBooking(HotelBooking other) {
        this.guestName = other.guestName;
        this.roomType = other.roomType;
        this.nights = other.nights;
    }

    // Display booking details
    public void displayBooking() {
        System.out.println("Guest: " + guestName + 
                           ", Room Type: " + roomType + 
                           ", Nights: " + nights);
    }

    // Main method to test
    public static void main(String[] args) {
        // Using default constructor
        HotelBooking b1 = new HotelBooking();

        // Using parameterized constructor
        HotelBooking b2 = new HotelBooking("Alice", "Deluxe", 3);

        // Using copy constructor
        HotelBooking b3 = new HotelBooking(b2);

        System.out.println("Booking 1 (Default):");
        b1.displayBooking();

        System.out.println("\nBooking 2 (Parameterized):");
        b2.displayBooking();

        System.out.println("\nBooking 3 (Copied from Booking 2):");
        b3.displayBooking();
    }
}







//OUTPUT ->

// Booking 1 (Default):
// Guest: Unknown Guest, Room Type: Standard, Nights: 1

// Booking 2 (Parameterized):
// Guest: Alice, Room Type: Deluxe, Nights: 3

// Booking 3 (Copied from Booking 2):
// Guest: Alice, Room Type: Deluxe, Nights: 3