package CGPA;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Scanner;

// Student class holding placement registration details
class Student {
    private String usn;
    private String name;
    private String branch;
    private double cgpa;

    public Student(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    public String getUsn() {
        return usn;
    }

    public void display() {
        System.out.printf("USN: %-12s | Name: %-18s | Branch: %-8s | CGPA: %.2f\n",
                usn, name, branch, cgpa);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ArrayList to store all registered student records
        ArrayList<Student> studentList = new ArrayList<>();

        // HashMap with USN (uppercase) as key and Student object as value for fast
        // lookup
        HashMap<String, Student> studentMap = new HashMap<>();

        int choice;
        do {
            System.out.println("\n========= COLLEGE PLACEMENT REGISTRATION SYSTEM =========");
            System.out.println("1. Register a Student");
            System.out.println("2. Search Student by USN");
            System.out.println("3. Remove Student Record by USN");
            System.out.println("4. Display All Registered Students (using Iterator)");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // Clear newline buffer

            switch (choice) {
                case 1:
                    System.out.print("Enter USN: ");
                    String usn = sc.nextLine().trim().toUpperCase();

                    // Prevent duplicate USN registration using HashMap
                    if (studentMap.containsKey(usn)) {
                        System.out.println("Error: Student with USN " + usn + " is already registered!");
                        break;
                    }

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine().trim();

                    System.out.print("Enter Branch (e.g., CSE, ISE, ECE): ");
                    String branch = sc.nextLine().trim().toUpperCase();

                    System.out.print("Enter CGPA: ");
                    double cgpa = sc.nextDouble();
                    sc.nextLine(); // Clear newline buffer

                    Student newStudent = new Student(usn, name, branch, cgpa);
                    studentList.add(newStudent);
                    studentMap.put(usn, newStudent);

                    System.out.println("Success: Student " + name + " (" + usn + ") registered for placement!");
                    break;

                case 2:
                    System.out.print("Enter USN to search: ");
                    String searchUsn = sc.nextLine().trim().toUpperCase();

                    // O(1) fast lookup using HashMap
                    Student found = studentMap.get(searchUsn);
                    if (found != null) {
                        System.out.println("\n--- Student Record Found ---");
                        found.display();
                    } else {
                        System.out.println("Not Found: No student registered with USN " + searchUsn + ".");
                    }
                    break;

                case 3:
                    System.out.print("Enter USN to remove: ");
                    String removeUsn = sc.nextLine().trim().toUpperCase();

                    if (studentMap.containsKey(removeUsn)) {
                        // Remove from HashMap
                        studentMap.remove(removeUsn);

                        // Remove matching record from ArrayList using Iterator
                        Iterator<Student> remIt = studentList.iterator();
                        while (remIt.hasNext()) {
                            if (remIt.next().getUsn().equals(removeUsn)) {
                                remIt.remove();
                                break;
                            }
                        }
                        System.out.println("Success: Record for USN " + removeUsn + " has been removed.");
                    } else {
                        System.out.println("Not Found: No student registered with USN " + removeUsn + ".");
                    }
                    break;

                case 4:
                    if (studentList.isEmpty()) {
                        System.out.println("No students are currently registered for placement.");
                    } else {
                        System.out.println("\n--- Registered Students (" + studentList.size() + ") ---");
                        Iterator<Student> it = studentList.iterator();
                        while (it.hasNext()) {
                            Student s = it.next();
                            s.display();
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting College Placement Registration System...");
                    break;

                default:
                    System.out.println("Invalid choice! Please select between 1 and 5.");
            }
        } while (choice != 5);

        sc.close();
    }
}
