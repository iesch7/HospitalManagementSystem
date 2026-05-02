package localTeamProject;
/**
 * UrgentPatient class extending Patient
 * INHERITANCE: Child of Patient (3-level inheritance)
 * POLYMORPHISM: Overrides getRole() and getDetails()
 * PERSON 1 RESPONSIBILITY
 */
public class UrgentPatient extends Patient {
    private int priorityLevel;  // 1-5 scale (5 is highest priority)
    private String assignedICU;

    public UrgentPatient(String id, String name, String phoneNumber, String email,
                         String admissionDate, String medicalCondition, 
                         int priorityLevel, String assignedICU) {
        super(id, name, phoneNumber, email, admissionDate, medicalCondition);
        this.priorityLevel = priorityLevel;
        this.assignedICU = assignedICU;
    }

    public int getPriorityLevel() {
        return priorityLevel;
    }

    public String getAssignedICU() {
        return assignedICU;
    }
    
    public void setAssignedICU(String assignedICU) {
        this.assignedICU = assignedICU;
    }

    public void setPriorityLevel(int priorityLevel) {
        this.priorityLevel = priorityLevel;
    }

    /**
     * POLYMORPHISM: Overridden from Patient
     */
    @Override
    public String getDetails() {
        return super.getDetails() + "\nPriority Level: " + priorityLevel + 
               "\nAssigned ICU: " + assignedICU;
    }

    /**
     * POLYMORPHISM: Overridden from Patient
     */
    @Override
    public String getRole() {
        return "Urgent Patient";
    }
}
