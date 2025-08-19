// Base Class
class Student {
    public int rollNumber;       // Public → Accessible everywhere
    protected String name;       // Protected → Accessible in same package & subclass
    private double CGPA;         // Private → Only inside this class

    // Constructor
    public Student(int rollNumber, String name, double CGPA) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.CGPA = CGPA;
    }

    // Public Getter for CGPA (access private)
    public double getCGPA() {
        return CGPA;
    }

    // Public Setter for CGPA (modify private)
    public void setCGPA(double CGPA) {
        this.CGPA = CGPA;
    }

    // Display Student info
    public void displayStudent() {
        System.out.println("Roll No: " + rollNumber);
        System.out.println("Name: " + name);
        System.out.println("CGPA: " + CGPA);
    }
}

// Subclass
class PostgraduateStudent extends Student {

    private String researchTopic;

    // Constructor (calling parent constructor using super)
    public PostgraduateStudent(int rollNumber, String name, double CGPA, String researchTopic) {
        super(rollNumber, name, CGPA); 
        this.researchTopic = researchTopic;
    }

    // Method to demonstrate access of protected member
    public void displayPGStudent() {
        // rollNumber is public → accessible
        System.out.println("Roll No: " + rollNumber);

        // name is protected → accessible in subclass
        System.out.println("Name: " + name);

        // CGPA is private → cannot access directly, must use public getter
        System.out.println("CGPA: " + getCGPA());

        System.out.println("Research Topic: " + researchTopic);
    }
}

// Main Class
public class UniversityManagement {
    public static void main(String[] args) {
        // Creating normal student
        Student s1 = new Student(101, "Alice", 8.5);
        s1.displayStudent();

        // Updating CGPA using setter
        s1.setCGPA(9.0);
        System.out.println("Updated CGPA: " + s1.getCGPA());

        System.out.println("----------------------");

        // Creating postgraduate student
        PostgraduateStudent pg = new PostgraduateStudent(201, "Bob", 9.2, "Machine Learning");
        pg.displayPGStudent();
    }
}










//OUTPUT ->

// Roll No: 101
// Name: Alice
// CGPA: 8.5
// Updated CGPA: 9.0
// ----------------------
// Roll No: 201
// Name: Bob
// CGPA: 9.2
// Research Topic: Machine Learning