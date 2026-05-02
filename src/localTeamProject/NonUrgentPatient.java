package localTeamProject;
/**
 * NonUrgentPatient class extending Patient
 * INHERITANCE: Child of Patient (3-level inheritance)
 * POLYMORPHISM: Overrides getRole() and getDetails()
 * PERSON 1 RESPONSIBILITY
 */
public class NonUrgentPatient extends Patient {
    private String appointmentSchedule;
    private boolean isOutpatient;

    public NonUrgentPatient(String id, String name, String phoneNumber, String email,
                           String admissionDate, String medicalCondition,
                           String appointmentSchedule, boolean isOutpatient) {
        super(id, name, phoneNumber, email, admissionDate, medicalCondition);
        this.appointmentSchedule = appointmentSchedule;
        this.isOutpatient = isOutpatient;
    }

    public String getAppointmentSchedule() {
        return appointmentSchedule;
    }

    public boolean isOutpatient() {
        return isOutpatient;
    }
    
    public void setOutpatient(boolean isOutpatient) {
        this.isOutpatient = isOutpatient;
    }

    public void setAppointmentSchedule(String appointmentSchedule) {
        this.appointmentSchedule = appointmentSchedule;
    }

    /**
     * POLYMORPHISM: Overridden from Patient
     */
    @Override
    public String getDetails() {
        return super.getDetails() + "\nAppointment: " + appointmentSchedule + 
               "\nOutpatient: " + isOutpatient;
    }

    /**
     * POLYMORPHISM: Overridden from Patient
     */
    @Override
    public String getRole() {
        return "Non-Urgent Patient";
    }
}
