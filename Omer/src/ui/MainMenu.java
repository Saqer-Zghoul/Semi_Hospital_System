package ui;

import javax.swing.*;

public class MainMenu {

    public static void show() {
        JFrame f = new JFrame("Hospital System");

        JButton doctors = new JButton("Doctors");
        JButton patients = new JButton("Patients");
        JButton meds = new JButton("Medicines");
        JButton bills = new JButton("Bills");
        JButton treatments = new JButton("Treatments");
        treatments.setBounds(100,250,200,40);

        doctors.setBounds(100,50,200,40);
        patients.setBounds(100,100,200,40);
        meds.setBounds(100,150,200,40);
        bills.setBounds(100,200,200,40);

        // ربط الأزرار بالـ UI المناسب
        doctors.addActionListener(e -> DoctorsUI.show());
        patients.addActionListener(e -> PatientsUI.show());
       meds.addActionListener(e -> MedicinesUI.show());
        bills.addActionListener(e -> BillsUI.show());
        treatments.addActionListener(e -> TreatmentsUI.show());
        f.add(treatments);
        f.add(doctors);
        f.add(patients);
        f.add(meds);
        f.add(bills);

        f.setSize(400,350);
        f.setLayout(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
