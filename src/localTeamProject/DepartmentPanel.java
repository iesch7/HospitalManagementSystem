package localTeamProject;
import java.awt.*;
import javax.swing.*;

/**
 * Department Management Panel GUI
 * PERSON 3 RESPONSIBILITY
 */
public class DepartmentPanel extends JPanel {
    private Hospital hospital; 
    private JList<Department> departmentList;
    private DefaultListModel<Department> listModel;
    private JTextArea detailsArea;

    public DepartmentPanel(Hospital hospital) {
        this.hospital = hospital;
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("Department Management"));

        // Left side - Department list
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
        panel.setPreferredSize(new Dimension(250, 0));
        panel.setBorder(BorderFactory.createTitledBorder("Department List"));

        listModel = new DefaultListModel<>();
        departmentList = new JList<>(listModel);
        
      
        departmentList.addListSelectionListener(e -> displayDepartmentDetails());

        refreshDepartmentList();

        JScrollPane scrollPane = new JScrollPane(departmentList);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createDetailsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Department Details"));

        detailsArea = new JTextArea();
        detailsArea.setEditable(false);
        detailsArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        detailsArea.setBackground(new Color(245, 245, 245));

        JScrollPane scrollPane = new JScrollPane(detailsArea);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createActionPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JButton addButton = new JButton("Add Department");
        addButton.addActionListener(e -> openAddDepartmentDialog());

        JButton editButton = new JButton("Edit Head");
        editButton.addActionListener(e -> openEditDepartmentDialog());

        JButton deleteButton = new JButton("Delete");
        deleteButton.addActionListener(e -> deleteDepartment());

        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> refreshDepartmentList());

        panel.add(addButton);
        panel.add(editButton);
        panel.add(deleteButton);
        panel.add(refreshButton);

        return panel;
    }

    private void displayDepartmentDetails() {
        Department selected = departmentList.getSelectedValue();
        if (selected != null) {
          
            detailsArea.setText(selected.toString());
        } else {
            detailsArea.setText("Select a department to view details.");
        }
    }

    public void refreshDepartmentList() {
        listModel.clear();
        
        for (Department dept : hospital.getDepartments()) {
            listModel.addElement(dept);
        }
    }

    private void openAddDepartmentDialog() {
        String name = JOptionPane.showInputDialog(this, "Enter Department Name:");
        if (name == null || name.trim().isEmpty()) return;

        String head = JOptionPane.showInputDialog(this, "Enter Department Head:");
        if (head == null || head.trim().isEmpty()) return;

       
        Department newDept = new Department(name, head);
        hospital.addDepartment(newDept);
        refreshDepartmentList();
    }

    private void openEditDepartmentDialog() {
        Department selected = departmentList.getSelectedValue();
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Please select a department first.");
            return;
        }

        String newHead = JOptionPane.showInputDialog(this, "Edit Head of Department:", selected.getHead());
        if (newHead != null && !newHead.trim().isEmpty()) {
            Department updatedDept = new Department(selected.getDepartmentName(), newHead);
            
            
            for (Staff s : selected.getStaff()) {
                updatedDept.addStaff(s);
            }

            hospital.removeDepartment(selected);
            hospital.addDepartment(updatedDept);
            refreshDepartmentList();
            displayDepartmentDetails();
        }
    }

    private void deleteDepartment() {
        Department selected = departmentList.getSelectedValue();
        if (selected != null) {
            int confirm = JOptionPane.showConfirmDialog(this, "Delete " + selected.getDepartmentName() + "?");
            if (confirm == JOptionPane.YES_OPTION) {
                hospital.removeDepartment(selected);
                refreshDepartmentList();
                detailsArea.setText("");
            }
        }
    }
}
    