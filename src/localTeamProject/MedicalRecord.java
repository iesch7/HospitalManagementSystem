package localTeamProject;
import java.util.ArrayList;
import java.util.List;

/**
 * MedicalRecord class - COMPOSITION used in Patient class
 * PERSON 2 RESPONSIBILITY - IEsch
 */
public class MedicalRecord {
    private String patientID;
    private List<String> treatmentHistory;  // List of Treatmeants
    private List<String> medications;  // List of Medications
    private String allergies;  // Pateints Alleriges

    // This is a Contructor that runs we create a new medical record
    public MedicalRecord(String patientID) {
        this.patientID = patientID;
        this.treatmentHistory = new ArrayList<>();
        this.medications = new ArrayList<>();
        this.allergies = "None";
    }

    // These are the Getters, They return imformation
    public String getPatientID() {
        return patientID;
    }

    public List<String> getTreatmentHistory() {
        return treatmentHistory;
    }

    public List<String> getMedications() {
        return medications;
    }

    public String getAllergies() {
        return allergies;
    }

    // These are Setters, They Change Information
    public void setAllergies(String allergies) {
        this.allergies = allergies;
    }

    // This adds a new treatment to pateint History
    public void addTreatment(String treatment) {
        treatmentHistory.add(treatment);
    }

    // This adds new medication to pateint medications
    public void addMedication(String medication) {
        medications.add(medication);
    }

    // This removes medication from the pateient
    public void removeMedication(String medication) {
        medications.remove(medication);
    }


    // Returns Summary of the Record
    public String getRecordInfo() {
        StringBuilder info = new StringBuilder();
        info.append("Treatment History: ").append(treatmentHistory.size()).append(" treatments\n");
        info.append("Current Medications: ").append(medications.size()).append(" medications\n");
        info.append("Allergies: ").append(allergies);
        return info.toString();
    }

    // Shows the full medical record when printed
    @Override
    public String toString() {
        return "Medical Record for Patient " + patientID + "\n" +
               "Treatments: " + treatmentHistory + "\n" +
               "Medications: " + medications + "\n" +
               "Allergies: " + allergies;
    }
}
