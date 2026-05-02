package localTeamProject;
import java.util.ArrayList;
import java.util.List;

/**
 * Hospital class - Central management class
 * COMPOSITION: Contains Department, Staff, and Patient lists
 * PERSON 2 RESPONSIBILITY - IEsch
 */
public class Hospital {
    private String hospitalName;
    private String address;
    private List<Department> departments;
    private List<Staff> allStaff;
    private List<Patient> allPatients;

    // This is a Contructor
    public Hospital(String hospitalName, String address) {
        this.hospitalName = hospitalName;
        this.address = address;
        this.departments = new ArrayList<>();
        this.allStaff = new ArrayList<>();
        this.allPatients = new ArrayList<>();
    }

    // These are getters, they return information
    public String getHospitalName() {
        return hospitalName;
    }

    public String getAddress() {
        return address;
    }

    // Department Management
    public void addDepartment(Department department) {
        departments.add(department);
    }

    public void removeDepartment(Department department) {
        departments.remove(department);
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public Department getDepartmentByName(String name) {
        for (Department dept : departments) {
            if (dept.getDepartmentName().equalsIgnoreCase(name)) {
                return dept;
            }
        }
        return null;
    }

    // Staff Management
    public void addStaff(Staff staff) {
        allStaff.add(staff);
    }

    public void removeStaff(Staff staff) {
        allStaff.remove(staff);
    }

    public List<Staff> getAllStaff() {
        return allStaff;
    }

    public int getTotalStaffCount() {
        return allStaff.size();
    }

    // Patient Management
    public void addPatient(Patient patient) {
        allPatients.add(patient);
    }

    public void removePatient(Patient patient) {
        allPatients.remove(patient);
    }

    public List<Patient> getAllPatients() {
        return allPatients;
    }

    public int getTotalPatientCount() {
        return allPatients.size();
    }

    // Filter pateint by Urgent or non Urgent
    public List<UrgentPatient> getUrgentPatients() {
        List<UrgentPatient> urgentList = new ArrayList<>();
        for (Patient patient : allPatients) {
            if (patient instanceof UrgentPatient) {
                urgentList.add((UrgentPatient) patient);
            }
        }
        return urgentList;
    }

    public List<NonUrgentPatient> getNonUrgentPatients() {
        List<NonUrgentPatient> nonUrgentList = new ArrayList<>();
        for (Patient patient : allPatients) {
            if (patient instanceof NonUrgentPatient) {
                nonUrgentList.add((NonUrgentPatient) patient);
            }
        }
        return nonUrgentList;
    }

    // Generate Hosptial Sitastics
    public String getHospitalStats() {
        return "Hospital: " + hospitalName + "\n" +
               "Address: " + address + "\n" +
               "Total Staff: " + getTotalStaffCount() + "\n" +
               "Total Patients: " + getTotalPatientCount() + "\n" +
               "Urgent Patients: " + getUrgentPatients().size() + "\n" +
               "Non-Urgent Patients: " + getNonUrgentPatients().size();
    }

    // Shows hopstipal info when printed
    @Override
    public String toString() {
        return getHospitalStats();
    }
}
