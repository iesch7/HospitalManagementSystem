package localTeamProject;
import java.awt.*;
import javax.swing.*;

/**
 * Main GUI Frame for Hospital Management System
 * PERSON 3 RESPONSIBILITY 
 */
public class HospitalGUI extends JFrame {
    private Hospital hospital;
    private JTabbedPane tabbedPane;
    private PatientPanel patientPanel;
    private StaffPanel staffPanel;
    private DepartmentPanel departmentPanel;

    public HospitalGUI() {
        setTitle("Hospital Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setResizable(true);

        
        hospital = new Hospital("City Medical Center", "123 Hospital Lane, Medical City");
        
        
        initializeDefaultData();

        
        createMenuBar();
        tabbedPane = new JTabbedPane();

        
        patientPanel = new PatientPanel(hospital);
        staffPanel = new StaffPanel(hospital);
        departmentPanel = new DepartmentPanel(hospital);

       
        tabbedPane.addTab("Hospital Overview", createOverviewPanel());
        tabbedPane.addTab("Manage Patients", patientPanel);
        tabbedPane.addTab("Manage Staff", staffPanel);
        tabbedPane.addTab("Manage Departments", departmentPanel);

        add(tabbedPane);
        setVisible(true);
    }

    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);
    }

    private JPanel createOverviewPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Hospital Overview"));

        JTextArea textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        updateOverviewText(textArea);

        JScrollPane scrollPane = new JScrollPane(textArea);
        panel.add(scrollPane, BorderLayout.CENTER);

        JButton refreshButton = new JButton("Refresh Statistics");
        refreshButton.addActionListener(e -> updateOverviewText(textArea));
        panel.add(refreshButton, BorderLayout.SOUTH);

        return panel;
    }

    private void updateOverviewText(JTextArea textArea) {
        StringBuilder text = new StringBuilder();
        text.append("===== ").append(hospital.getHospitalName()).append(" =====\n\n");
        
    
        text.append(hospital.getHospitalStats()).append("\n\n");

        text.append("===== DEPARTMENTS =====\n");
        for (Department dept : hospital.getDepartments()) {
            text.append("• ").append(dept.getDepartmentName())
                .append(" (Head: ").append(dept.getHead())
                .append(", Staff: ").append(dept.getStaffCount()).append(")\n");
        }

        text.append("\n===== RECENT PATIENTS =====\n");
        int count = 0;
        for (Patient patient : hospital.getAllPatients()) {
            if (count >= 5) break;
    
            text.append("• ").append(patient.getName()).append(" - ")
                .append(patient.getRole()).append("\n");
            count++;
        }

        textArea.setText(text.toString());
    }

    private void initializeDefaultData() {
        // A. Create departments (Required for Staff objects)
        Department emergency = new Department("Emergency", "Dr. John Smith");
        Department cardiology = new Department("Cardiology", "Dr. Sarah Johnson");
        Department pediatrics = new Department("Pediatrics", "Dr. Emily Williams");

        hospital.addDepartment(emergency);
        hospital.addDepartment(cardiology);
        hospital.addDepartment(pediatrics);

        // B. Add sample staff (Matches the 10-argument constructors)
        // Order: ID, Name, Phone, Email, EmpID, Salary, Department, Date, Speciality, License
        MedicalStaff doctor1 = new MedicalStaff("P001", "Dr. John Smith", "555-0001", "john@hospital.com",
                "EMP001", 150000, emergency, "2015-06-01", "Emergency Medicine", "LIC-001");
        
        MedicalStaff doctor2 = new MedicalStaff("P002", "Dr. Sarah Johnson", "555-0002", "sarah@hospital.com",
                "EMP002", 160000, cardiology, "2012-03-15", "Cardiology", "LIC-002");

        // Order: ID, Name, Phone, Email, EmpID, Salary, Department, Date, Role, Shift
        NonMedicalStaff nurse1 = new NonMedicalStaff("P003", "Jane Doe", "555-0003", "jane@hospital.com",
                "EMP003", 50000, emergency, "2018-09-01", "Nurse", "Day Shift");

        hospital.addStaff(doctor1);
        hospital.addStaff(doctor2);
        hospital.addStaff(nurse1);

        // C. Link Staff back to Department (COMPOSITION)
        emergency.addStaff(doctor1);
        emergency.addStaff(nurse1);
        cardiology.addStaff(doctor2);

        // D. Add sample patients
        // Order: ID, Name, Phone, Email, Date, Reason, UrgencyLevel, Room
        UrgentPatient p1 = new UrgentPatient("PAT001", "John Patient", "555-1001", "p1@email.com",
                "2026-04-01", "Chest Pain", 5, "Room 101");
        
        // Order: ID, Name, Phone, Email, Date, Reason, AppointmentTime, isRegular
        NonUrgentPatient p2 = new NonUrgentPatient("PAT002", "Jane Patient", "555-1002", "p2@email.com",
                "2026-04-02", "Checkup", "Monday 2PM", true);

        hospital.addPatient(p1);
        hospital.addPatient(p2);
    }

    public static void main(String[] args) {
    
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> new HospitalGUI());
    }
}