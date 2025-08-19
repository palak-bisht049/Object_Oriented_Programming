class MovieTicket {
    String movieName;
    String seatNumber;
    double price;

    public MovieTicket(String movieName) {
        this.movieName = movieName;
        this.seatNumber = "Not assigned";
        this.price = 0.0;
    }

    public void bookTicket(String seatNumber, double price) {
        this.seatNumber = seatNumber;
        this.price = price;
        System.out.println("Ticket booked successfully!");
    }

    public void displayTicket() {
        System.out.println("Movie Ticket Details:");
        System.out.println("Movie: " + movieName);
        System.out.println("Seat: " + seatNumber);
        System.out.printf("Price: $%.2f\n", price);
    }

    public static void main(String[] args) {
        MovieTicket ticket1 = new MovieTicket("Avengers: Endgame");
        ticket1.bookTicket("A12", 15.99);
        ticket1.displayTicket();
    }
}







//OUTPUT ->
// Ticket booked successfully!
// Movie Ticket Details:
// Movie: Avengers: Endgame
// Seat: A12
// Price: $15.99\




