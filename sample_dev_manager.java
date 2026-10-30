// Abstract class Employee
abstract class Employee {
    protected int employeeId;
    protected String name;

    // Constructor
    public Employee(int employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    // Abstract method to be implemented by subclasses
    public abstract double calculatePerformanceScore();

    // Concrete method to display employee details
    public void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Performance Score: " + calculatePerformanceScore());
        System.out.println("-----------------------------------");
    }
}

// Subclass Developer
class Developer extends Employee {
    private int completedProjects;

    public Developer(int employeeId, String name, int completedProjects) {
        super(employeeId, name);
        this.completedProjects = completedProjects;
    }

    // Performance score calculated based on completed projects (e.g., 20 points per project)
    @Override
    public double calculatePerformanceScore() {
        return completedProjects * 20.0;
    }

    @Override
    public void displayDetails() {
        System.out.println("Role: Developer");
        System.out.println("Completed Projects: " + completedProjects);
        super.displayDetails();
    }
}

// Subclass Manager
class Manager extends Employee {
    private double teamPerformanceRating; // Rating out of 10.0

    public Manager(int employeeId, String name, double teamPerformanceRating) {
        super(employeeId, name);
        this.teamPerformanceRating = teamPerformanceRating;
    }

    // Performance score calculated based on team performance (e.g., rating multiplied by 10)
    @Override
    public double calculatePerformanceScore() {
        return teamPerformanceRating * 10.0;
    }

    @Override
    public void displayDetails() {
        System.out.println("Role: Manager");
        System.out.println("Team Performance Rating: " + teamPerformanceRating + "/10.0");
        super.displayDetails();
    }
}

// Main class to run the program
public class sample_dev_manager {
    public static void main(String[] args) {
        // Create an array of type Employee to demonstrate polymorphism
        Employee[] employees = new Employee[2];

        // Instantiate a Developer and a Manager
        employees[0] = new Developer(101, "Alice Smith", 5);
        employees[1] = new Manager(201, "Bob Jones", 8.5);

        // Display details and scores dynamically
        System.out.println("=== Employee Performance Details ===\n");
        for (Employee emp : employees) {
            emp.displayDetails();
        }
    }
}
