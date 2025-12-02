class Employee {
    String name;
    double salary;

    // Constructor
    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    // Method to display employee info
    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

class Manager extends Employee {
    String department;

    // Constructor
    Manager(String name, double salary, String department) {
        super(name, salary); // Call parent constructor
        this.department = department;
    }

    // Display manager info (including parent details)
    void displayManagerInfo() {
        displayInfo(); 
        System.out.println("Department: " + department);
    }
}

public class Main {
    public static void main(String[] args) {
        // Create Manager object
        Manager m = new Manager("John Doe", 75000, "IT");

        // Print all details
        m.displayManagerInfo();
    }
}
