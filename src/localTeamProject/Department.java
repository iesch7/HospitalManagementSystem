package localTeamProject;
import java.util.ArrayList;
import java.util.List;

/**
 * Department class - COMPOSITION used in Hospital class
 * PERSON 2 RESPONSIBILITY
 */
public class Department {
    private String departmentName;
    private String head;
    private List<Staff> staff;

    public Department(String departmentName, String head) {
        this.departmentName = departmentName;
        this.head = head;
        this.staff = new ArrayList<>();
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public String getHead() {
        return head;
    }

    public List<Staff> getStaff() {
        return staff;
    }

    public void addStaff(Staff staffMember) {
        staff.add(staffMember);
    }

    public void removeStaff(Staff staffMember) {
        staff.remove(staffMember);
    }

    public int getStaffCount() {
        return staff.size();
    }

    public String getStaffList() {
        StringBuilder list = new StringBuilder();
        for (Staff member : staff) {
            list.append(member.getName()).append(" (").append(member.getRole()).append(")\n");
        }
        return list.toString();
    }

    @Override
    public String toString() {
        return "Department: " + departmentName + "\n" +
               "Head: " + head + "\n" +
               "Staff Count: " + staff.size() + "\n" +
               "Staff:\n" + getStaffList();
    }
}
