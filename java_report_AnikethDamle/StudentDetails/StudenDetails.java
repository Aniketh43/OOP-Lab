package StudentDetails;

import java.util.Scanner;

class Student {
    // Data members
    String usn;
    String name;

    // Method to accept student details
    void acceptDetails(Scanner sc) {
        System.out.print("Enter USN: ");
        usn = sc.nextLine();

        System.out.print("Enter Name: ");
        name = sc.nextLine();
    }

    // Method to display student details
    void displayDetails() {
        System.out.println("USN: " + usn + " | Name: " + name);
    }
}

public class StudenDetails {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); // Consume the leftover newline character

        // Create an array of Student objects
        Student[] students = new Student[n];

        // Accept details for each student
        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Enter details for Student " + (i + 1) + " ---");
            students[i] = new Student(); // Instantiate each object
            students[i].acceptDetails(sc);
        }

        // Display details of all students
        System.out.println("\n================ Student Details ================");
        for (int i = 0; i < n; i++) {
            students[i].displayDetails();
        }

        sc.close();
    }
}
