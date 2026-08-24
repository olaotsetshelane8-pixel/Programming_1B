/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospital;

/**
 *
 * @author Student
 */

public class Patient {
    private String patientId;
    private String firstName;
    private String lastName;
    private int age;
    private String gender;
    private String medicalCondition;
    private PatientCategory category;

    public Patient(String patientId, String firstName, String lastName, int age,
                   String gender, String medicalCondition, PatientCategory category) {
        setPatientId(patientId);
        setFirstName(firstName);
        setLastName(lastName);
        setAge(age);
        setGender(gender);
        setMedicalCondition(medicalCondition);
        setCategory(category);
    }

    public String getPatientId() { return patientId; }
    public final void setPatientId(String patientId) {
        if (patientId == null || patientId.isBlank()) throw new IllegalArgumentException("Patient ID cannot be empty.");
        this.patientId = patientId.trim();
    }

    public String getFirstName() { return firstName; }
    public final void setFirstName(String firstName) {
        if (firstName == null || firstName.isBlank()) throw new IllegalArgumentException("First name cannot be empty.");
        this.firstName = firstName.trim();
    }

    public String getLastName() { return lastName; }
    public final void setLastName(String lastName) {
        if (lastName == null || lastName.isBlank()) throw new IllegalArgumentException("Last name cannot be empty.");
        this.lastName = lastName.trim();
    }

    public int getAge() { return age; }
    public final void setAge(int age) {
        if (age < 0 || age > 120) throw new IllegalArgumentException("Age must be between 0 and 120.");
        this.age = age;
    }

    public String getGender() { return gender; }
    public final void setGender(String gender) {
        if (gender == null || gender.isBlank()) throw new IllegalArgumentException("Gender cannot be empty.");
        this.gender = gender.trim();
    }

    public String getMedicalCondition() { return medicalCondition; }
    public final void setMedicalCondition(String medicalCondition) {
        if (medicalCondition == null || medicalCondition.isBlank()) throw new IllegalArgumentException("Medical condition cannot be empty.");
        this.medicalCondition = medicalCondition.trim();
    }

    public PatientCategory getCategory() { return category; }
    public final void setCategory(PatientCategory category) {
        if (category == null) throw new IllegalArgumentException("Patient category is required.");
        this.category = category;
    }

    public String displayDetails() {
    return "ID: " + patientId
            + " | Name: " + firstName + " " + lastName
            + " | Age: " + age
            + " | Gender: " + gender
            + " | Condition: " + medicalCondition
            + " | Category: " + category;
}

    @Override
    public String toString() {
        return displayDetails();
    }
}
