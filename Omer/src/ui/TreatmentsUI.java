package ui;

import javax.swing.*;
import dao.TreatmentDAO;
import java.sql.Date;

public class TreatmentsUI {

    public static void show() {
        JFrame f = new JFrame("Treatments Management");

        JButton insert = new JButton("Insert Treatment");
        JButton delete = new JButton("Delete Treatment");
        JButton findByPatient = new JButton("Find by Patient");
        JButton viewAll = new JButton("View All Treatments");

        insert.setBounds(50,30,220,30);
        delete.setBounds(50,70,220,30);
        findByPatient.setBounds(50,110,220,30);
        viewAll.setBounds(50,150,220,30);

        // Insert
        insert.addActionListener(e -> {
            int doctorId = Integer.parseInt(
                JOptionPane.showInputDialog("Enter Doctor ID"));
            int patientId = Integer.parseInt(
                JOptionPane.showInputDialog("Enter Patient ID"));
            String notes = JOptionPane.showInputDialog("Enter Treatment Notes");
            TreatmentDAO.insertTreatment(doctorId, patientId, notes);
            
        });

        // Delete
        delete.addActionListener(e -> {
            int id = Integer.parseInt(
                JOptionPane.showInputDialog("Enter Treatment ID"));
            TreatmentDAO.deleteTreatment(id);
        });

        // 🔥 Find by Patient ID
        findByPatient.addActionListener(e -> {
            int patientId = Integer.parseInt(
                JOptionPane.showInputDialog("Enter Patient ID"));
            TreatmentDAO.findTreatmentsByPatient(patientId);
        });

        // View All
        viewAll.addActionListener(e -> TreatmentDAO.getAllTreatments());

        f.add(insert);
        f.add(delete);
        f.add(findByPatient);
        f.add(viewAll);

        f.setSize(320,260);
        f.setLayout(null);
        f.setVisible(true);
    }
}
