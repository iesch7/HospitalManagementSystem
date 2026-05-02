package localTeamProject;
/**
 * NonMedicalStaff class extending Staff
 * INHERITANCE: Child of Staff (3-level inheritance)
 * POLYMORPHISM: Overrides getRole() and getDetails()
 * PERSON 1 RESPONSIBILITY
 */
public class NonMedicalStaff extends Staff {
    private String jobTitle;
    private String workSchedule;

    public NonMedicalStaff(String id, String name, String phoneNumber, String email,
                           String employeeID, double salary, Department department, String hireDate,
                           String jobTitle, String workSchedule) {
        super(id, name, phoneNumber, email, employeeID, salary, department, hireDate);
        this.jobTitle = jobTitle;
        this.workSchedule = workSchedule;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public String getWorkSchedule() {
        return workSchedule;
    }
    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public void setWorkSchedule(String workSchedule) {
        this.workSchedule = workSchedule;
    }

    /**
     * POLYMORPHISM: Overridden from Staff
     */
    @Override
    public String getDetails() {
        return super.getDetails() + "\nJob Title: " + jobTitle +
               "\nWork Schedule: " + workSchedule;
    }

    /**
     * POLYMORPHISM: Overridden from Staff
     */
    @Override
    public String getRole() {
        return "Non-Medical Staff";
    }
}
