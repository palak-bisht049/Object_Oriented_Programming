// Base Class
class Employee {
    public int employeeID;        // Public → accessible everywhere
    protected String department;  // Protected → accessible in same package & subclass
    private double salary;        // Private → only inside this class

    // Constructor
    public Employee(int employeeID, String department, double salary) {
        this.employeeID = employeeID;
        this.department = department;
        this.salary = salary;
    }

    // Public Getter for salary
    public double getSalary() {
        return salary;
    }

    // Public Setter to modify salary
    public void setSalary(double salary) {
        this.salary = salary;
    }

    // Display employee details
    public void displayEmployee() {
        System.out.println("Employee ID: " + employeeID);
        System.out.println("Department: " + department);
        System.out.println("Salary: " + salary);
    }
}

// Subclass
class Manager extends Employee {
    private String teamName;

    // Constructor
    public Manager(int employeeID, String department, double salary, String teamName) {
        super(employeeID, department, salary);
        this.teamName = teamName;
    }

    // Demonstrating access modifiers
    public void displayManager() {
        // employeeID is public → accessible
        System.out.println("Employee ID: " + employeeID);

        // department is protected → accessible in subclass
        System.out.println("Department: " + department);

        // salary is private → cannot access directly, must use getter
        System.out.println("Salary: " + getSalary());

        System.out.println("Team Name: " + teamName);
    }
}

// Main Class
public class EmployeeRecords {
    public static void main(String[] args) {
        // Create Employee
        Employee e1 = new Employee(101, "IT", 45000);
        e1.displayEmployee();

        // Modify salary using public setter
        e1.setSalary(50000);
        System.out.println("Updated Salary: " + e1.getSalary());

        System.out.println("----------------------");

        // Create Manager
        Manager m1 = new Manager(201, "HR", 70000, "Recruitment Team");
        m1.displayManager();
    }
}









//OUTPUT ->

// Employee ID: 101
// Department: IT
// Salary: 45000.0
// Updated Salary: 50000.0
// ----------------------
// Employee ID: 201
// Department: HR
// Salary: 70000.0
// Team Name: Recruitment Team