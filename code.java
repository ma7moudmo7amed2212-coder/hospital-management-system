package com.mycompany.hospitalsystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.util.ArrayList;

public class HospitalSystem {

   
    static class Person {
        protected String name;
        int age;

        Person() {}
        Person(String name, int age) {
            this.name = name;
            this.age = age;
        }
    }

    static class Doctor extends Person {
        String specialization;

        Doctor(String name, int age, String specialization) {
            super(name, age);
            this.specialization = specialization;
        }
    }

    static class Patient extends Person {
        String disease;

        Patient(String name, int age, String disease) {
            super(name, age);
            this.disease = disease;
        }
    }

    // ----- Main GUI -----
    private JFrame frame;
    private JTable doctorTable, patientTable;
    private DefaultTableModel doctorModel, patientModel;
    private ArrayList<Doctor> doctors = new ArrayList<>();
    private ArrayList<Patient> patients = new ArrayList<>();

    public HospitalSystem() {
        
        doctors.add(new Doctor("Dr Ahmed", 45, "Cardiology"));
        doctors.add(new Doctor("Dr Norhan", 38, "Neurology"));
        doctors.add(new Doctor("Dr Ali", 50, "Orthopedics"));
        doctors.add(new Doctor("Dr Salma", 42, "Pediatrics"));

        patients.add(new Patient("Norhan", 22, "Flu"));
        patients.add(new Patient("Omar", 30, "Diabetes"));
        patients.add(new Patient("Sara", 28, "Migraine"));
        patients.add(new Patient("Ahmed", 35, "Broken Arm"));

        initialize();
    }

    private void initialize() {
        frame = new JFrame("Hospital System");
        frame.setBounds(100, 100, 800, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        // Buttons
        JButton addDoctorBtn = new JButton("Add Doctor");
        addDoctorBtn.setBounds(20, 20, 150, 30);
        frame.getContentPane().add(addDoctorBtn);

        JButton addPatientBtn = new JButton("Add Patient");
        addPatientBtn.setBounds(200, 20, 150, 30);
        frame.getContentPane().add(addPatientBtn);

        // Doctor Table
        doctorModel = new DefaultTableModel(new Object[]{"Name", "Age", "Specialization"},0);
        doctorTable = new JTable(doctorModel);
        JScrollPane doctorScroll = new JScrollPane(doctorTable);
        doctorScroll.setBounds(20, 70, 360, 350);
        frame.getContentPane().add(doctorScroll);

        // Patient Table
        patientModel = new DefaultTableModel(new Object[]{"Name", "Age", "Disease"},0);
        patientTable = new JTable(patientModel);
        JScrollPane patientScroll = new JScrollPane(patientTable);
        patientScroll.setBounds(400, 70, 360, 350);
        frame.getContentPane().add(patientScroll);

        // Fill tables with initial data
        refreshTables();

        // Button Actions
        addDoctorBtn.addActionListener(e -> {
            JTextField nameField = new JTextField();
            JTextField ageField = new JTextField();
            JTextField specField = new JTextField();
            Object[] message = {
                    "Name:", nameField,
                    "Age:", ageField,
                    "Specialization:", specField
            };
            int option = JOptionPane.showConfirmDialog(frame, message, "Add Doctor", JOptionPane.OK_CANCEL_OPTION);
            if(option == JOptionPane.OK_OPTION){
                doctors.add(new Doctor(nameField.getText(), Integer.parseInt(ageField.getText()), specField.getText()));
                refreshTables();
            }
        });

        addPatientBtn.addActionListener(e -> {
            JTextField nameField = new JTextField();
            JTextField ageField = new JTextField();
            JTextField diseaseField = new JTextField();
            Object[] message = {
                    "Name:", nameField,
                    "Age:", ageField,
                    "Disease:", diseaseField
            };
            int option = JOptionPane.showConfirmDialog(frame, message, "Add Patient", JOptionPane.OK_CANCEL_OPTION);
            if(option == JOptionPane.OK_OPTION){
                patients.add(new Patient(nameField.getText(), Integer.parseInt(ageField.getText()), diseaseField.getText()));
                refreshTables();
            }
        });

        frame.setVisible(true);
    }

    private void refreshTables() {
        doctorModel.setRowCount(0);
        for(Doctor d : doctors){
            doctorModel.addRow(new Object[]{d.name, d.age, d.specialization});
        }

        patientModel.setRowCount(0);
        for(Patient p : patients){
            patientModel.addRow(new Object[]{p.name, p.age, p.disease});
        }
    }

    public static void main(String[] args) {
        new HospitalSystem();
    }
}