package ui;

import javax.swing.*;
import dao.DoctorDAO;

public class DoctorsUI {

    public static void show() {
        JFrame f = new JFrame("Doctors Management");

        JButton find = new JButton("Find Doctor");
        JButton insert = new JButton("Insert Doctor");
        JButton update = new JButton("Update Doctor");
        JButton delete = new JButton("Delete Doctor");
        JButton viewAll = new JButton("View All Doctors");

        find.setBounds(50,30,200,30);
        insert.setBounds(50,70,200,30);
        update.setBounds(50,110,200,30);
        delete.setBounds(50,150,200,30);
        viewAll.setBounds(50,190,200,30);

        // -------- Actions --------

        viewAll.addActionListener(e -> {
            DoctorDAO.getAllDoctors();
        });

        find.addActionListener(e -> {
            String id = JOptionPane.showInputDialog("Enter Doctor ID");
            DoctorDAO.findDoctorById(Integer.parseInt(id));
        });

        insert.addActionListener(e -> {
            String fName = JOptionPane.showInputDialog("First Name:");
            String mName = JOptionPane.showInputDialog("Middle Name:");
            String lName = JOptionPane.showInputDialog("Last Name:");

            // Specializations
            java.util.List<String> specs = new java.util.ArrayList<>();
            while (true) {
                String spec = JOptionPane.showInputDialog("Enter Specialization (or Cancel/Empty to finish):");
                if (spec == null || spec.isEmpty()) break;
                specs.add(spec);
            }

            // Qualifications
            java.util.List<String> quals = new java.util.ArrayList<>();
            while (true) {
                String qual = JOptionPane.showInputDialog("Enter Qualification (or Cancel/Empty to finish):");
                if (qual == null || qual.isEmpty()) break;
                quals.add(qual);
            }

            // Call DAO
            DoctorDAO.insertDoctor(fName, mName, lName,
                    specs.toArray(new String[0]),
                    quals.toArray(new String[0]));
        });

        delete.addActionListener(e -> {
            String id = JOptionPane.showInputDialog("Doctor ID");
            DoctorDAO.deleteDoctor(Integer.parseInt(id));
        });

        update.addActionListener(e -> {
            String idStr = JOptionPane.showInputDialog("Enter Doctor ID to update:");
            int id = Integer.parseInt(idStr);

            String fName = JOptionPane.showInputDialog("First Name:");
            String mName = JOptionPane.showInputDialog("Middle Name:");
            String lName = JOptionPane.showInputDialog("Last Name:");

            // Specializations
            java.util.List<String> specs = new java.util.ArrayList<>();
            while (true) {
                String spec = JOptionPane.showInputDialog("Enter Specialization (or Cancel/Empty to finish):");
                if (spec == null || spec.isEmpty()) break;
                specs.add(spec);
            }

            // Qualifications
            java.util.List<String> quals = new java.util.ArrayList<>();
            while (true) {
                String qual = JOptionPane.showInputDialog("Enter Qualification (or Cancel/Empty to finish):");
                if (qual == null || qual.isEmpty()) break;
                quals.add(qual);
            }

            // Call DAO
            DoctorDAO.updateDoctorInteractive(id, fName, mName, lName,
                    specs.toArray(new String[0]),
                    quals.toArray(new String[0]));
        });

        f.add(find);
        f.add(insert);
        f.add(update);
        f.add(delete);
        f.add(viewAll);

        f.setSize(300,300);
        f.setLayout(null);
        f.setVisible(true);
    }
}
