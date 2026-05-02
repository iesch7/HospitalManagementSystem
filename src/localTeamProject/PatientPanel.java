package localTeamProject;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

/**
 * Patient Management Panel GUI
 * PERSON 3 RESPONSIBILITY
 */
public class PatientPanel extends JPanel {
    private Hospital hospital;
    private JList<Patient> patientList;
    private DefaultListModel<Patient> listModel;
    private JTextArea detailsArea;

    public PatientPanel(Hospital hospital) {
        this.hospital = hospital;
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("Patient Management"));

        // Left side - Patient list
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
        panel.setBorder(BorderFactory.createTitledBorder("Patient List"));

        listModel = new DefaultListModel<>();
        patientList = new JList<>(listModel);
        patientList.addListSelectionListener(e -> displayPatientDetails());

        refreshPatientList();

        JScrollPane scrollPane = new JScrollPane(patientList);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createDetailsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Patient Details"));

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

        JButton addButton = new JButton("Add Patient");
        addButton.addActionListener(e -> openAddPatientDialog());

        JButton editButton = new JButton("Edit Patient");
        editButton.addActionListener(e -> openEditPatientDialog());

        JButton deleteButton = new JButton("Delete Patient");
        deleteButton.addActionListener(e -> deletePatient());

        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> refreshPatientList());

        panel.add(addButton);
        panel.add(editButton);
        panel.add(deleteButton);
        panel.add(refreshButton);

        return panel;
    }

    private void displayPatientDetails() {
        Patient selected = patientList.getSelectedValue();
        if (selected != null) {
            detailsArea.setText(selected.getDetails());
        } else {
            detailsArea.setText("");
        }
    }

    private void refreshPatientList() {
        listModel.clear();
        for (Patient patient : hospital.getAllPatients()) {
            listModel.addElement(patient);
        }
    }

    private void openAddPatientDialog() {
        JDialog dialog = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this), "Add New Patient", true);
        dialog.setSize(400, 250);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new GridLayout(6, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField nameField = new JTextField();
        JTextField phoneField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField conditionField = new JTextField();
        JComboBox<String> typeCombo = new JComboBox<>(new String[]{"Urgent", "Non-Urgent"});

        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Phone:"));
        panel.add(phoneField);
        panel.add(new JLabel("Email:"));
        panel.add(emailField);
        panel.add(new JLabel("Medical Condition:"));
        panel.add(conditionField);
        panel.add(new JLabel("Patient Type:"));
        panel.add(typeCombo);

        JButton addBtn = new JButton("Add");
        addBtn.addActionListener(e -> {
            // Create appropriate patient type based on selection
            Patient newPatient;
            if (typeCombo.getSelectedItem().equals("Urgent")) {
                newPatient = new UrgentPatient("PAT" + (hospital.getAllPatients().size() + 1),
                        nameField.getText(), phoneField.getText(), emailField.getText(),
                        java.time.LocalDate.now().toString(), conditionField.getText(), 3, "WARD-1");
            } else {
                newPatient = new NonUrgentPatient("PAT" + (hospital.getAllPatients().size() + 1),
                        nameField.getText(), phoneField.getText(), emailField.getText(),
                        java.time.LocalDate.now().toString(), conditionField.getText(),
                        "TBD", false);
            }
            hospital.addPatient(newPatient);
            refreshPatientList();
            dialog.dispose();
            JOptionPane.showMessageDialog(this, "Patient added successfully!");
        });

        panel.add(addBtn);
        panel.add(new JButton("Cancel") {{
            addActionListener(e -> dialog.dispose());
        }});

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void openEditPatientDialog() {
        Patient selected = patientList.getSelectedValue();
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Please select a patient to edit");
            return;
        }

        JDialog dialog = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this), "Edit Patient", true);
        dialog.setSize(400, 200);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField phoneField = new JTextField(selected.getPhoneNumber());
        JTextField emailField = new JTextField(selected.getEmail());
        JTextField conditionField = new JTextField(selected.getMedicalCondition());

        panel.add(new JLabel("Phone:"));
        panel.add(phoneField);
        panel.add(new JLabel("Email:"));
        panel.add(emailField);
        panel.add(new JLabel("Medical Condition:"));
        panel.add(conditionField);

        JButton updateBtn = new JButton("Update");
        updateBtn.addActionListener(e -> {
            selected.setPhoneNumber(phoneField.getText());
            selected.setEmail(emailField.getText());
            selected.setMedicalCondition(conditionField.getText());
            refreshPatientList();
            displayPatientDetails();
            dialog.dispose();
            JOptionPane.showMessageDialog(this, "Patient updated successfully!");
        });

        panel.add(updateBtn);
        panel.add(new JButton("Cancel") {{
            addActionListener(e -> dialog.dispose());
        }});

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void deletePatient() {
        Patient selected = patientList.getSelectedValue();
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Please select a patient to delete");
            return;
        }

        int result = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this patient?");
        if (result == JOptionPane.YES_OPTION) {
            hospital.removePatient(selected);
            refreshPatientList();
            detailsArea.setText("");
            JOptionPane.showMessageDialog(this, "Patient deleted successfully!");
        }
    }
}
