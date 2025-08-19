
public class Course {
    // Instance variables
    private String courseName;
    private int duration; // in months
    private double fee;
    
    // Class variable
    private static String instituteName = "Default Institute";
    
    // Constructor
    public Course(String courseName, int duration, double fee) {
        this.courseName = courseName;
        this.duration = duration;
        this.fee = fee;
    }
    
    // Instance method to display course details
    public void displayCourseDetails() {
        System.out.println("Course Name: " + courseName);
        System.out.println("Duration: " + duration + " months");
        System.out.println("Fee: $" + fee);
        System.out.println("Institute: " + instituteName);
    }
    
    // Class method to update institute name
    public static void updateInstituteName(String newName) {
        instituteName = newName;
        System.out.println("Institute name updated to: " + instituteName);
    }
    
    // Main method for testing
    public static void main(String[] args) {
        // Create some courses
        Course c1 = new Course("Java Programming", 6, 499.99);
        Course c2 = new Course("Web Development", 4, 399.99);
        Course c3 = new Course("Data Science", 8, 799.99);
        
        // Display initial course details
        System.out.println("Initial Course Details:");
        System.out.println("-----------------------");
        c1.displayCourseDetails();
        System.out.println();
        c2.displayCourseDetails();
        System.out.println();
        c3.displayCourseDetails();
        
        // Update the institute name
        Course.updateInstituteName("Tech Learning Academy");
        
        // Display course details after update
        System.out.println("\nCourse Details After Institute Name Update:");
        System.out.println("-------------------------------------------");
        c1.displayCourseDetails();
        System.out.println();
        c2.displayCourseDetails();
        System.out.println();
        c3.displayCourseDetails();
    }
}








//OUTPUT ->

// Initial Course Details:
// -----------------------
// Course Name: Java Programming
// Duration: 6 months
// Fee: $499.99
// Institute: Default Institute

// Course Name: Web Development
// Duration: 4 months
// Fee: $399.99
// Institute: Default Institute

// Course Name: Data Science
// Duration: 8 months
// Fee: $799.99
// Institute: Default Institute
// Institute name updated to: Tech Learning Academy

// Course Details After Institute Name Update:
// -------------------------------------------
// Course Name: Java Programming
// Duration: 6 months
// Fee: $499.99
// Institute: Tech Learning Academy

// Course Name: Web Development
// Duration: 4 months
// Fee: $399.99
// Institute: Tech Learning Academy

// Course Name: Data Science
// Duration: 8 months
// Fee: $799.99
// Institute: Tech Learning Academy

