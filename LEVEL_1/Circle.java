public class Circle {
    private double radius;
    
    // Default constructor (chains to parameterized constructor)
    public Circle() {
        this(1.0);  // Default radius of 1.0
    }
    
    // Parameterized constructor
    public Circle(double radius) {
        // Validate radius is positive
        if (radius <= 0) {
            throw new IllegalArgumentException("Radius must be positive");
        }
        this.radius = radius;
    }
    
    // Getter method
    public double getRadius() {
        return radius;
    }
    
    // Setter method with validation
    public void setRadius(double radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException("Radius must be positive");
        }
        this.radius = radius;
    }
    
    // Calculate area
    public double getArea() {
        return Math.PI * radius * radius;
    }
    
    // Calculate circumference
    public double getCircumference() {
        return 2 * Math.PI * radius;
    }
    
    // Main method for testing
    public static void main(String[] args) {
        // Create circles using different constructors
        Circle defaultCircle = new Circle();  // Uses default radius (1.0)
        Circle customCircle = new Circle(2.5);  // Uses provided radius
        
        System.out.println("Default Circle:");
        System.out.println("Radius: " + defaultCircle.getRadius());
        System.out.println("Area: " + defaultCircle.getArea());
        System.out.println("Circumference: " + defaultCircle.getCircumference());
        
        System.out.println("\nCustom Circle:");
        System.out.println("Radius: " + customCircle.getRadius());
        System.out.println("Area: " + customCircle.getArea());
        System.out.println("Circumference: " + customCircle.getCircumference());
        
        // Modify radius using setter
        defaultCircle.setRadius(3.0);
        System.out.println("\nModified Default Circle:");
        System.out.println("New Radius: " + defaultCircle.getRadius());
        System.out.println("New Area: " + defaultCircle.getArea());
    }
}







//OUTPUT ->

// Default Circle:
// Radius: 1.0
// Area: 3.141592653589793
// Circumference: 6.283185307179586

// Custom Circle:
// Radius: 2.5
// Area: 19.634954084936208
// Circumference: 15.707963267948966

// Modified Default Circle:
// New Radius: 3.0
// New Area: 28.274333882308138