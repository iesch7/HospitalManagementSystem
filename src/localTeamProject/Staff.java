package localTeamProject;
/**
 * Staff class extending Person
 * INHERITANCE: Child of Person
 * COMPOSITION: Contains Department reference
 * PERSON 1 RESPONSIBILITY
 */
public abstract class Staff extends Person {
    private String employeeID;
    private double salary;
    private Department department;
    private String hireDate;

    public Staff(String id, String name, String phoneNumber, String email,
                 String employeeID, double salary, Department department, String hireDate) {
        super(id, name, phoneNumber, email);
        this.employeeID = employeeID;
        this.salary = salary;
        this.department = department;
        this.hireDate = hireDate;
    }

    public String getEmployeeID() {
        return employeeID;
    }

    public double getSalary() {
        return salary;
    }

    public Department getDepartment() {
        return department;
    }

    public String getHireDate() {
        return hireDate;
    }
    public void setDepartment(Department department) {
        this.department = department;
    }

    public void setHireDate(String hireDate) {
        this.hireDate = hireDate;
    }

    public void setEmployeeID(String employeeID) {
        this.employeeID = employeeID;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    /**
     * POLYMORPHISM: Overridden from Person
     */
    @Override
    public String getDetails() {
        return toString() + "\nEmployee ID: " + employeeID + "\nSalary: $" + salary +
                "\nDepartment: " + department + "\nHire Date: " + hireDate;
    }

    /**
     * POLYMORPHISM: Overridden from Person
     */
    @Override
    public String getRole() {
        return "Staff";
    }

    @Override
    public String toString() {
        return super.toString() + "\nRole: " + getRole();
    }
}
