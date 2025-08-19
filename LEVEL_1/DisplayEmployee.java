class DisplayEmployee {
    String name;
    String id;
    double salary;

    public DisplayEmployee(String name, String id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    public void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + id);
        System.out.printf("Employee Salary: $%.2f\n", salary);
    }

    public static void main(String[] args) {
        DisplayEmployee emp1 = new DisplayEmployee("John Doe", "E1001", 75000);
        emp1.displayDetails();
    }
}






//OUTPUT->
// Employee Name: John Doe
// Employee ID: E1001
// Employee Salary: $75000.00


