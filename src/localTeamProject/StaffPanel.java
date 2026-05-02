package localTeamProject;
import java.awt.*;
import javax.swing.*;

/**
 * Staff Management Panel GUI
 * PERSON 3 RESPONSIBILITY
 */
public class StaffPanel extends JPanel {
    private Hospital hospital;
    private JList<Staff> staffList;
    private DefaultListModel<Staff> listModel;
    private JTextArea detailsArea;

    public StaffPanel(Hospital hospital) {
        this.hospital = hospital;
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("Staff Management"));

        // Left side - Staff list
        JPanel listPanel = createListPanel();
        add(listPanel, BorderLayout.WEST);

        // Right side - Details
        JPanel detailsPanel = createDetailsPanel();
        add(detailsPanel, BorderLayout.CENTER);

        // Bottom - Action buttons
        JPanel actionPanel = createActionPanel();
        add(actionPanel, BorderLayout.SOUTH);
    }

    private JPanel createListPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Staff List"));

        listModel = new DefaultListModel<>();
        staffList = new JList<>(listModel);
        staffList.addListSelectionListener(e -> displayStaffDetails());

        refreshStaffList();

        JScrollPane scrollPane = new JScrollPane(staffList);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createDetailsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Staff Details"));

        detailsArea = new JTextArea();
        detailsArea.setEditable(false);
        detailsArea.setFont(new Font("Monospaced", Font.PLAIN, 11));

        JScrollPane scrollPane = new JScrollPane(detailsArea);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createActionPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());

        JButton addButton = new JButton("Add Staff");
        addButton.addActionListener(e -> openAddStaffDialog());

        JButton editButton = new JButton("Edit Staff");
        editButton.addActionListener(e -> openEditStaffDialog());

        JButton deleteButton = new JButton("Delete Staff");
        deleteButton.addActionListener(e -> deleteStaff());

        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> refreshStaffList());

        panel.add(addButton);
        panel.add(editButton);
        panel.add(deleteButton);
        panel.add(refreshButton);

        return panel;
    }

    private void displayStaffDetails() {
        Staff selected = staffList.getSelectedValue();
        if (selected != null) {
            detailsArea.setText(selected.getDetails());
        } else {
            detailsArea.setText("");
        }
    }

    private void refreshStaffList() {
        listModel.clear();
        for (Staff staff : hospital.getAllStaff()) {
            listModel.addElement(staff);
        }
    }

    private void openAddStaffDialog() {
        JDialog dialog = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this), "Add New Staff", true);
        dialog.setSize(450, 400);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new GridLayout(9, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField nameField = new JTextField();
        JTextField phoneField = new JTextField();
        JTextField emailField = new JTextField();
        
    
        JComboBox<Department> deptCombo = new JComboBox<>();
        for (Department d : hospital.getDepartments()) {
            deptCombo.addItem(d);
        }

        JTextField salaryField = new JTextField();
        JComboBox<String> typeCombo = new JComboBox<>(new String[]{"Medical Staff", "Non-Medical Staff"});
        JTextField specField = new JTextField();

        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Phone:"));
        panel.add(phoneField);
        panel.add(new JLabel("Email:"));
        panel.add(emailField);
        panel.add(new JLabel("Select Department:"));
        panel.add(deptCombo);
        panel.add(new JLabel("Salary:"));
        panel.add(salaryField);
        panel.add(new JLabel("Staff Type:"));
        panel.add(typeCombo);
        panel.add(new JLabel("Specialization/Job Title:"));
        panel.add(specField);

        JButton addBtn = new JButton("Add");
        addBtn.addActionListener(e -> {
            try {
                Staff newStaff;
                Department selectedDept = (Department) deptCombo.getSelectedItem();
                String id = "PER" + (hospital.getAllStaff().size() + 1);
                String empId = "EMP" + (hospital.getAllStaff().size() + 1);
                double salary = Double.parseDouble(salaryField.getText());
                String date = java.time.LocalDate.now().toString();

                if (typeCombo.getSelectedItem().equals("Medical Staff")) {
                    
                    newStaff = new MedicalStaff(id, nameField.getText(), phoneField.getText(), 
                        emailField.getText(), empId, salary, selectedDept, date, 
                        specField.getText(), "LIC-NEW");
                } else {
                    
                    newStaff = new NonMedicalStaff(id, nameField.getText(), phoneField.getText(), 
                        emailField.getText(), empId, salary, selectedDept, date, 
                        specField.getText(), "Day Shift");
                }

                hospital.addStaff(newStaff);
               
                selectedDept.addStaff(newStaff); 
                
                refreshStaffList();
                dialog.dispose();
                JOptionPane.showMessageDialog(this, "Staff added successfully!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid salary amount");
            }
        });

        panel.add(addBtn);
        panel.add(new JButton("Cancel") {{
            addActionListener(e -> dialog.dispose());
        }});

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void openEditStaffDialog() {
        Staff selected = staffList.getSelectedValue();
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Please select staff to edit");
            return;
        }

        JDialog dialog = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this), "Edit Staff", true);
        dialog.setSize(400, 200);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField phoneField = new JTextField(selected.getPhoneNumber());
        JTextField emailField = new JTextField(selected.getEmail());
        JTextField salaryField = new JTextField(String.valueOf(selected.getSalary()));

        panel.add(new JLabel("Phone:"));
        panel.add(phoneField);
        panel.add(new JLabel("Email:"));
        panel.add(emailField);
        panel.add(new JLabel("Salary:"));
        panel.add(salaryField);

        JButton updateBtn = new JButton("Update");
        updateBtn.addActionListener(e -> {
            try {
                selected.setPhoneNumber(phoneField.getText());
                selected.setEmail(emailField.getText());
                selected.setSalary(Double.parseDouble(salaryField.getText()));
                refreshStaffList();
                displayStaffDetails();
                dialog.dispose();
                JOptionPane.showMessageDialog(this, "Staff updated successfully!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid salary amount");
            }
        });

        panel.add(updateBtn);
        panel.add(new JButton("Cancel") {{
            addActionListener(e -> dialog.dispose());
        }});

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void deleteStaff() {
        Staff selected = staffList.getSelectedValue();
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Please select staff to delete");
            return;
        }

        int result = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this staff member?");
        if (result == JOptionPane.YES_OPTION) {
            hospital.removeStaff(selected);
            refreshStaffList();
            detailsArea.setText("");
            JOptionPane.showMessageDialog(this, "Staff deleted successfully!");
        }
    }
}
