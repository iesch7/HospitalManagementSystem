package localTeamProject;
/**
 * Hospital Management System - Final Project
 * Main entry point for the application
 * 
 * This project demonstrates:
 * - Inheritance (7-class hierarchy with 3-level depth)
 * - Polymorphism (abstract methods and overriding)
 * - Composition (objects containing objects)
 * - GUI (Swing-based user interface)
 * 
 * TEAM DIVISION:
 * - Person 1: Class hierarchy (Person, Patient, Staff, and their subclasses)
 * - Person 2: Business logic (Hospital, Department, MedicalRecord)
 * - Person 3: GUI components (HospitalGUI, PatientPanel, StaffPanel, DepartmentPanel)
 */
public class PROJECT {
    public static void main(String[] args) {
        // Launch the Hospital Management GUI
        javax.swing.SwingUtilities.invokeLater(() -> new HospitalGUI());
    }
}
