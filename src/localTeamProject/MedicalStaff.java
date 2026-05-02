package localTeamProject;
/**
 * MedicalStaff class extending Staff
 * INHERITANCE: Child of Staff (3-level inheritance)
 * POLYMORPHISM: Overrides getRole() and getDetails()
 * PERSON 1 RESPONSIBILITY
 */
public class MedicalStaff extends Staff {
    private String specialization;
    private String licenseNumber;

    public MedicalStaff(String id, String name, String phoneNumber, String email,
                        String employeeID, double salary, Department department, String hireDate,
                        String specialization, String licenseNumber) {
        super(id, name, phoneNumber, email, employeeID, salary, department, hireDate);
        this.specialization = specialization;
        this.licenseNumber = licenseNumber;
    }

    public String getSpecialization() {
        return specialization;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }
    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
    
    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }
    /**
     * POLYMORPHISM: Overridden from Staff
     */
    @Override
    public String getDetails() {
        return super.getDetails() + "\nSpecialization: " + specialization +
               "\nLicense Number: " + licenseNumber;
    }

    /**
     * POLYMORPHISM: Overridden from Staff
     */
    @Override
    public String getRole() {
        return "Medical Staff";
    }
}
