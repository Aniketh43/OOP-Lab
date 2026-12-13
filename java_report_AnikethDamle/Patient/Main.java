package Patient;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

// Generic class with two type parameters: T1 (Patient ID) and T2 (Doctor Assigned)
class PatientRecord<T1, T2> {
    private T1 patientID;
    private T2 doctorAssigned;

    // Generic method to store patient details
    public void addRecord(T1 patientID, T2 doctorAssigned) {
        this.patientID = patientID;
        this.doctorAssigned = doctorAssigned;
    }

    // Method to display the stored record
    public void displayRecord() {
        System.out.println("Patient ID      : " + patientID);
        System.out.println("Doctor Assigned : " + doctorAssigned);
        System.out.println("----------------------------------------");
    }
}

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // 1. First PatientRecord<String, String> object for alphanumeric Patient ID
        PatientRecord<String, String> record1 = new PatientRecord<>();
        System.out.println("--- Enter Details for Patient 1 (Alphanumeric ID) ---");
        System.out.print("Enter Alphanumeric Patient ID (e.g., P101A): ");
        String alphaId = br.readLine();
        System.out.print("Enter Assigned Doctor Name: ");
        String doctor1 = br.readLine();
        record1.addRecord(alphaId, doctor1);

        // 2. Second PatientRecord<String, String> object for numeric Patient ID as
        // String
        PatientRecord<String, String> record2 = new PatientRecord<>();
        System.out.println("\n--- Enter Details for Patient 2 (Numeric ID as String) ---");
        System.out.print("Enter Numeric Patient ID (e.g., 2045): ");
        String numericId = br.readLine();
        System.out.print("Enter Assigned Doctor Name: ");
        String doctor2 = br.readLine();
        record2.addRecord(numericId, doctor2);

        // Display all stored patient records
        System.out.println("\n========= HOSPITAL PATIENT RECORDS =========");
        System.out.println("[Record 1 - Alphanumeric ID]");
        record1.displayRecord();

        System.out.println("[Record 2 - Numeric ID]");
        record2.displayRecord();

        br.close();
    }
}
