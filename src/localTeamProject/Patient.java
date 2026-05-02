package localTeamProject;
/**
 * Patient class extending Person
 * INHERITANCE: Child of Person
 * COMPOSITION: Contains MedicalRecord
 * PERSON 1 RESPONSIBILITY
 */
public abstract class Patient extends Person {
    private String admissionDate;
    private String medicalCondition;
    private MedicalRecord medicalRecord;  // COMPOSITION

    public Patient(String id, String name, String phoneNumber, String email,
                   String admissionDate, String medicalCondition) {
        super(id, name, phoneNumber, email);
        this.admissionDate = admissionDate;
        this.medicalCondition = medicalCondition;
        this.medicalRecord = new MedicalRecord(id);  // COMPOSITION: Initialize medical record
    }

    public String getAdmissionDate() {
        return admissionDate;
    }

    public void setAdmissionDate(String admissionDate) {
        this.admissionDate = admissionDate;
    }

    public String getMedicalCondition() {
        return medicalCondition;
    }

    public void setMedicalCondition(String medicalCondition) {
        this.medicalCondition = medicalCondition;
    }

    public MedicalRecord getMedicalRecord() {
        return medicalRecord;
    }
    
    public void setMedicalRecord(MedicalRecord medicalRecord) {
        this.medicalRecord = medicalRecord;
    }

    /**
     * POLYMORPHISM: Overridden from Person
     */
    @Override
    public String getDetails() {
        return toString() + "\nAdmission Date: " + admissionDate +
                "\nMedical Condition: " + medicalCondition +
                "\n" + medicalRecord.getRecordInfo();
    }

    /**
     * POLYMORPHISM: Overridden from Person
     */
    @Override
    public String getRole() {
        return "Patient";
    }

    @Override
    public String toString() {
        return super.toString() + "\nRole: " + getRole();
    }
}
