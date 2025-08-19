class Person {
    private String name;
    private int age;

    // Default constructor
    public Person() {
        this.name = "Unknown";
        this.age = 0;
    }

    // Parameterized constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Copy constructor
    public Person(Person other) {
        this.name = other.name;
        this.age = other.age;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    // Display method
    public void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    // Main method to test
    public static void main(String[] args) {
        Person p1 = new Person("Alice", 25);   // Original person
        Person p2 = new Person(p1);           // Clone using copy constructor

        System.out.println("Original Person:");
        p1.display();

        System.out.println("Cloned Person:");
        p2.display();
    }
}





//OUTPUT ->

// Original Person:
// Name: Alice, Age: 25
// Cloned Person:
// Name: Alice, Age: 25