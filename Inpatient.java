/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospital;

/**
 *
 * @author Student
 */

public class Inpatient extends Patient {
    private int wardNumber;
    private String bedNumber;

    public Inpatient(String patientId, String firstName, String lastName, int age,
                     String gender, String medicalCondition, int wardNumber, String bedNumber) {
        super(patientId, firstName, lastName, age, gender, medicalCondition, PatientCategory.INPATIENT);
        if (wardNumber <= 0) throw new IllegalArgumentException("Ward number must be positive.");
        if (bedNumber == null || bedNumber.isBlank()) throw new IllegalArgumentException("Bed number is required.");
        this.wardNumber = wardNumber;
        this.bedNumber = bedNumber.trim();
    }

    public int getWardNumber() { return wardNumber; }
    public String getBedNumber() { return bedNumber; }

    public void setBedNumber(String bedNumber) {
        if (bedNumber == null || bedNumber.isBlank()) throw new IllegalArgumentException("Bed number is required.");
        this.bedNumber = bedNumber.trim();
    }

   @Override
public String displayDetails() {
    String details = super.displayDetails();

    details = details + " | Ward: " + wardNumber;
    details = details + " | Bed: " + bedNumber;

    return details;
}
}
