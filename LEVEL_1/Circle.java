class Circle {
    double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    public double calculateCircumference() {
        return 2 * Math.PI * radius;
    }

    public void displayDetails() {
        System.out.println("Circle with radius " + radius + ":");
        System.out.printf("Area: %.2f\n", calculateArea());
        System.out.printf("Circumference: %.2f\n", calculateCircumference());
    }

    public static void main(String[] args) {
        Circle circle1 = new Circle(5);
        circle1.displayDetails();
    }
}








//OUTPUT->
// Circle with radius 5.0:
// Area: 78.54
// Circumference: 31.42