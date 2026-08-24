/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospital;

import java.util.ArrayList;

/**
 *
 * @author Student
 */

public class HospitalSystem {

    public static final int ROWS = 4;
    public static final int COLS = 5;

    // list of all patients that have been registered
    ArrayList<Patient> patients = new ArrayList<Patient>();

   
    String[][] beds = new String[ROWS][COLS];

    public HospitalSystem() {
        // make sure every bed starts off empty
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                beds[r][c] = null;
            }
        }
    }

    // returns a copy of the patient list so nobody outside can mess with the real one
    public ArrayList<Patient> getPatients() {
        ArrayList<Patient> copy = new ArrayList<Patient>();
        for (int i = 0; i < patients.size(); i++) {
            copy.add(patients.get(i));
        }
        return copy;
    }

    // loops through the patients and looks for one with a matching ID
    public Patient findPatient(String patientId) {
        for (int i = 0; i < patients.size(); i++) {
            Patient p = patients.get(i);
            if (p.getPatientId().equalsIgnoreCase(patientId.trim())) {
                return p;
            }
        }
        // not found
        return null;
    }

    public void registerPatient(Patient patient) {
        if (patient == null) {
            System.out.println("Error: patient is null, cannot register.");
            return;
        }

        // check the ID is not already used
        Patient existing = findPatient(patient.getPatientId());
        if (existing != null) {
            System.out.println("Error: a patient with this ID already exists: " + patient.getPatientId());
            return;
        }

        patients.add(patient);
    }

    public boolean updatePatient(String id, String firstName, String lastName, int age, String gender, String condition) {
        Patient p = findPatient(id);
        if (p == null) {
            return false;
        }

        p.setFirstName(firstName);
        p.setLastName(lastName);
        p.setAge(age);
        p.setGender(gender);
        p.setMedicalCondition(condition);
        return true;
    }

    public boolean deletePatient(String id) {
        Patient p = findPatient(id);
        if (p == null) {
            return false;
        }

        // free up their bed first, in case they had one
        releaseBed(id);
        patients.remove(p);
        return true;
    }

    // finds the first empty bed and puts the patient in it
    public boolean allocateBed(String patientId) {
        Patient p = findPatient(patientId);
        if (p == null) {
            System.out.println("Error: patient not found.");
            return false;
        }

        if (p.getCategory() != PatientCategory.INPATIENT) {
            System.out.println("Error: only inpatients can get a bed.");
            return false;
        }

        // check they don't already have one
        if (getBedForPatient(patientId) != null) {
            System.out.println("Error: this patient already has a bed.");
            return false;
        }

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (beds[r][c] == null) {
                    beds[r][c] = patientId;
                    Inpatient inpatient = (Inpatient) p;
                    inpatient.setBedNumber(bedName(r, c));
                    return true;
                }
            }
        }

        // if we got here, there was no space
        return false;
    }

    // goes through every bed until it finds the one with this patient in it, then clears it
    public boolean releaseBed(String patientId) {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (beds[r][c] != null && beds[r][c].equalsIgnoreCase(patientId)) {
                    beds[r][c] = null;

                    Patient p = findPatient(patientId);
                    if (p instanceof Inpatient) {
                        Inpatient inpatient = (Inpatient) p;
                        inpatient.setBedNumber("Not allocated");
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public String getBedForPatient(String patientId) {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (beds[r][c] != null && beds[r][c].equalsIgnoreCase(patientId)) {
                    return bedName(r, c);
                }
            }
        }
        return null;
    }

    // turns a row/col position into something like "B01", "B02" etc
    private String bedName(int r, int c) {
        int number = r * COLS + c + 1;
        if (number < 10) {
            return "B0" + number;
        } else {
            return "B" + number;
        }
    }

    public boolean isBedAvailable() {
        return getOccupiedBedCount() < (ROWS * COLS);
    }

    public int getOccupiedBedCount() {
        int count = 0;
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (beds[r][c] != null) {
                    count = count + 1;
                }
            }
        }
        return count;
    }

    public int getAvailableBedCount() {
        return (ROWS * COLS) - getOccupiedBedCount();
    }

    public String[][] getBeds() {
        // make a copy so the caller can't change the real beds array
        String[][] copy = new String[ROWS][COLS];
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                copy[r][c] = beds[r][c];
            }
        }
        return copy;
    }

    // simple bubble sort by last name (didn't want to use Comparator/streams stuff)
    public ArrayList<Patient> sortedBySurname() {
        ArrayList<Patient> result = getPatients();

        for (int i = 0; i < result.size(); i++) {
            for (int j = 0; j < result.size() - 1 - i; j++) {
                String name1 = result.get(j).getLastName().toLowerCase();
                String name2 = result.get(j + 1).getLastName().toLowerCase();
                if (name1.compareTo(name2) > 0) {
                    Patient temp = result.get(j);
                    result.set(j, result.get(j + 1));
                    result.set(j + 1, temp);
                }
            }
        }
        return result;
    }

    // same idea, but sorting by patient ID instead
    public ArrayList<Patient> sortedByPatientId() {
        ArrayList<Patient> result = getPatients();

        for (int i = 0; i < result.size(); i++) {
            for (int j = 0; j < result.size() - 1 - i; j++) {
                String id1 = result.get(j).getPatientId().toLowerCase();
                String id2 = result.get(j + 1).getPatientId().toLowerCase();
                if (id1.compareTo(id2) > 0) {
                    Patient temp = result.get(j);
                    result.set(j, result.get(j + 1));
                    result.set(j + 1, temp);
                }
            }
        }
        return result;
    }

    public double getOccupancyPercentage() {
        double occupied = getOccupiedBedCount();
        double total = ROWS * COLS; // 20 beds total
        return (occupied / total) * 100.0;
    }

    public ArrayList<String> getAvailableBeds() {
        ArrayList<String> result = new ArrayList<String>();
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (beds[r][c] == null) {
                    result.add(bedName(r, c));
                }
            }
        }
        return result;
    }

    public ArrayList<String> getOccupiedBeds() {
        ArrayList<String> result = new ArrayList<String>();
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (beds[r][c] != null) {
                    result.add(bedName(r, c) + " -> " + beds[r][c]);
                }
            }
        }
        return result;
    }
}
