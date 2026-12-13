package Exam;

import java.util.Scanner;

// Enumeration representing examination result statuses
enum Result {
    PASS,
    FAIL,
    ABSENT
}

// Student class using Wrapper class (Integer) and Enum (Result)
class Student {
    private String usn;
    private String name;
    private Integer marks; // Wrapper object instead of primitive int
    private Result status;

    public Student(String usn, String name, int rawMarks) {
        this.usn = usn;
        this.name = name;

        // AUTOBOXING: Converting primitive int into Integer wrapper object
        this.marks = rawMarks;

        this.status = evaluateResult();
    }

    // Method to determine result status using unboxing
    private Result evaluateResult() {
        // UNBOXING: Converting Integer wrapper object back to primitive int for
        // comparison
        int score = this.marks;

        if (score == -1) {
            return Result.ABSENT;
        } else if (score >= 40) {
            return Result.PASS;
        } else {
            return Result.FAIL;
        }
    }

    // Method to display student details and result
    public void displayResult() {
        // UNBOXING happens automatically in arithmetic/conditional expressions
        String marksDisplay = (marks == -1) ? "N/A (Absent)" : marks + " / 100";

        System.out.println("USN           : " + usn);
        System.out.println("Name          : " + name);
        System.out.println("Marks         : " + marksDisplay);
        System.out.println("Result Status : " + status);
        System.out.println("----------------------------------------");
    }

    public Integer getMarks() {
        return marks;
    }

    public Result getStatus() {
        return status;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); // Clear newline buffer

        Student[] students = new Student[n];
        int totalPresentMarks = 0;
        int presentCount = 0;

        // Accept student details from user
        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Enter Details for Student " + (i + 1) + " ---");
            System.out.print("Enter USN: ");
            String usn = sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Marks (0-100, or -1 if Absent): ");
            int inputMarks = sc.nextInt();
            sc.nextLine(); // Clear newline buffer

            // Creates Student object (demonstrates autoboxing inside constructor)
            students[i] = new Student(usn, name, inputMarks);
        }

        // Display individual results and compute class average using unboxing
        System.out.println("\n========= ONLINE EXAMINATION RESULTS =========");
        for (Student s : students) {
            s.displayResult();

            // UNBOXING: Integer wrapper object unboxed to int for arithmetic addition
            if (s.getStatus() != Result.ABSENT) {
                totalPresentMarks += s.getMarks();
                presentCount++;
            }
        }

        if (presentCount > 0) {
            double average = (double) totalPresentMarks / presentCount;
            System.out.printf("Class Average (Present Students): %.2f\n", average);
        } else {
            System.out.println("Class Average: N/A (All students absent)");
        }

        sc.close();
    }
}
