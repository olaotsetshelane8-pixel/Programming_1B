/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package hospital;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author Student
 */

public class Main {
    private static final Scanner input = new Scanner(System.in);
    private static final HospitalSystem hospital = new HospitalSystem();

    public static void main(String[] args) {
        int choice;
        do {
            displayMenu();
            choice = readInt("Enter your choice: ");

            try {
            switch (choice) {
                case 1:
                    registerPatient();
                    break;
                case 2:
                    searchPatient();
                    break;
                case 3:
                    updatePatient();
                    break;
                case 4:
                    deletePatient();
                    break;
                case 5:
                    displayAllPatients();
                    break;
                case 6:
                    allocateBed();
                    break;
                case 7:
                    releaseBed();
                    break;
                case 8:
                    displayWardLayout();
                    break;
                case 9:
                    displayAvailableBeds();
                    break;
                case 10:
                    displayOccupiedBeds();
                    break;
                case 11:
                    reports();
                    break;
                case 12:
                    sortPatients();
                    break;
                case 0:
                    System.out.println("Thank you. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice.");
                    break;
}
            } catch (IllegalArgumentException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        } while (choice != 0);
    }

    private static void displayMenu() {
        System.out.println("\n==============================================");
        System.out.println("      MEDICARE HOSPITAL PATIENT SYSTEM");
        System.out.println("==============================================");
        System.out.println("1. Register a new patient");
        System.out.println("2. Search for a patient");
        System.out.println("3. Update patient details");
        System.out.println("4. Delete a patient");
        System.out.println("5. Display all registered patients");
        System.out.println("6. Allocate an available bed");
        System.out.println("7. Release a bed(when patient is discharged)");
        System.out.println("8. Display complete ward layout");
        System.out.println("9. Display available beds");
        System.out.println("10. Display occupied beds");
        System.out.println("11. Reports");
        System.out.println("12. Sort patients");
        System.out.println("0. Exit");
        System.out.println("==============================================");
    }

    private static void registerPatient() {
        System.out.println("\n--- Register Patient ---");
        String id = readText("Patient ID: ");
        if (hospital.findPatient(id) != null) {
            System.out.println("A patient with this ID already exists.");
            return;
        }

        String first = readText("First name: ");
        String last = readText("Last name: ");
        int age = readInt("Age: ");
        String gender = readText("Gender: ");
        String condition = readText("Medical condition: ");

        System.out.println("1. Inpatient");
        System.out.println("2. Outpatient");
        System.out.println("3. Emergency");
        int category = readInt("Select category: ");

        Patient patient;
        if (category == 1) {
            patient = new Inpatient(id, first, last, age, gender, condition, 1, "Not allocated");
        } else if (category == 2) {
            patient = new Patient(id, first, last, age, gender, condition, PatientCategory.OUTPATIENT);
        } else if (category == 3) {
            patient = new Patient(id, first, last, age, gender, condition, PatientCategory.EMERGENCY);
        } else {
            System.out.println("Invalid category.");
            return;
        }

        hospital.registerPatient(patient);
        System.out.println("Patient registered successfully.");
    }

private static void searchPatient() {
    String id = readText("Enter Patient ID: ");

    Patient patient = hospital.findPatient(id);

    if (patient == null) {
        System.out.println("Patient not found.");
    } else {
        System.out.println(patient.displayDetails());
    }
}

private static void updatePatient() {
    String id = readText("Enter Patient ID to update: ");

    Patient patient = hospital.findPatient(id);

    if (patient == null) {
        System.out.println("Patient not found.");
        return;
    }

    String firstName = readText("Enter new first name: ");
    String lastName = readText("Enter new last name: ");
    int age = readInt("Enter new age: ");
    String gender = readText("Enter new gender: ");
    String condition = readText("Enter new medical condition: ");

    hospital.updatePatient(id, firstName, lastName, age, gender, condition);

    System.out.println("Patient updated successfully.");
}

private static void deletePatient() {
    String id = readText("Enter Patient ID to delete: ");

    boolean deleted = hospital.deletePatient(id);

    if (deleted) {
        System.out.println("Patient deleted successfully.");
    } else {
        System.out.println("Patient not found.");
    }
}

private static void displayAllPatients() {
    List<Patient> patients = hospital.getPatients();

    if (patients.isEmpty()) {
        System.out.println("No patients registered.");
        return;
    }

    System.out.println("\n--- Registered Patients ---");

    for (Patient patient : patients) {
        System.out.println(patient.displayDetails());
    }
}

private static void allocateBed() {
    String id = readText("Enter Inpatient ID: ");

    if (!hospital.isBedAvailable()) {
        System.out.println("No beds are available.");
        return;
    }

    boolean allocated = hospital.allocateBed(id);

    if (allocated) {
        String bed = hospital.getBedForPatient(id);
        System.out.println("Bed allocated: " + bed);
    } else {
        System.out.println("Bed allocation failed.");
    }
}

private static void releaseBed() {
    String id = readText("Enter Patient ID: ");

    boolean released = hospital.releaseBed(id);

    if (released) {
        System.out.println("Bed released successfully.");
    } else {
        System.out.println("No occupied bed found for this patient.");
    }
}

private static void displayWardLayout() {
    System.out.println("\n--- Ward Layout ---");

    String[][] beds = hospital.getBeds();

    for (int row = 0; row < HospitalSystem.ROWS; row++) {

        for (int column = 0; column < HospitalSystem.COLS; column++) {

            int bedNumber = row * HospitalSystem.COLS + column + 1;

            String bedName = String.format("B%02d", bedNumber);

            if (beds[row][column] == null) {
                System.out.println(bedName + ": Available");
            } else {
                System.out.println(bedName + ": " + beds[row][column]);
            }
        }
    }
}

private static void displayAvailableBeds() {
        ArrayList<String> availableBeds = hospital.getAvailableBeds();

    System.out.println("\nAvailable beds: " + availableBeds);
}

private static void displayOccupiedBeds() {
    System.out.println("\nOccupied beds:");

    List<String> occupiedBeds = hospital.getOccupiedBeds();

    if (occupiedBeds.isEmpty()) {
        System.out.println("No occupied beds.");
    } else {
        for (String bed : occupiedBeds) {
            System.out.println(bed);
        }
    }
}

private static void reports() {
    System.out.println("\n--- Hospital Reports ---");

    System.out.println("\nAll registered patients:");
    displayAllPatients();

    int totalPatients = hospital.getPatients().size();
    int availableBeds = hospital.getAvailableBedCount();
    int occupiedBeds = hospital.getOccupiedBedCount();
    double occupancy = hospital.getOccupancyPercentage();

    System.out.println("\nTotal registered patients: " + totalPatients);
    System.out.println("Total available beds: " + availableBeds);
    System.out.println("Total occupied beds: " + occupiedBeds);

    System.out.printf("Ward occupancy percentage: %.2f%%%n", occupancy);

    displayAvailableBeds();
    displayOccupiedBeds();
}

private static void sortPatients() {
    System.out.println("\n1. Sort by surname");
    System.out.println("2. Sort by Patient ID");

    int choice = readInt("Choose sorting method: ");

    List<Patient> sortedPatients;

    if (choice == 1) {
        sortedPatients = hospital.sortedBySurname();
    } else if (choice == 2) {
        sortedPatients = hospital.sortedByPatientId();
    } else {
        System.out.println("Invalid choice.");
        return;
    }

    System.out.println("\n--- Sorted Patients ---");

    for (Patient patient : sortedPatients) {
        System.out.println(patient.displayDetails());
    }
}

private static int readInt(String prompt) {

    while (true) {
        System.out.print(prompt);

        String value = input.nextLine();

        try {
            int number = Integer.parseInt(value);
            return number;
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }
}

private static String readText(String prompt) {

    while (true) {
        System.out.print(prompt);

        String value = input.nextLine().trim();

        if (!value.isEmpty()) {
            return value;
        }

        System.out.println("This field cannot be empty.");
    }
}
}
