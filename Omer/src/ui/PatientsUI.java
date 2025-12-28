package ui;

import javax.swing.*;
import dao.PatientDAO;
import java.sql.Date;

public class PatientsUI {

    public static void show() {
        JFrame f = new JFrame("Patients Management");

        JButton find = new JButton("Find Patient");
        JButton insert = new JButton("Insert Patient");
        JButton update = new JButton("Update Patient");
        JButton delete = new JButton("Delete Patient");
        JButton viewAll = new JButton("View All Patients");

        find.setBounds(50,30,200,30);
        insert.setBounds(50,70,200,30);
        update.setBounds(50,110,200,30);
        delete.setBounds(50,150,200,30);
        viewAll.setBounds(50,190,200,30);

        // Actions
        viewAll.addActionListener(e -> PatientDAO.getAllPatients());

        find.addActionListener(e -> {
            String id = JOptionPane.showInputDialog("Enter Patient ID");
            PatientDAO.findPatientById(Integer.parseInt(id));
        });

        insert.addActionListener(e -> {
            String fName = JOptionPane.showInputDialog("First Name");
            String mName = JOptionPane.showInputDialog("Middle Name");
            String lName = JOptionPane.showInputDialog("Last Name");
            String dobStr = JOptionPane.showInputDialog("Date of Birth (YYYY-MM-DD)");
            String locality = JOptionPane.showInputDialog("Locality");
            String town = JOptionPane.showInputDialog("Town/City");

            Date dob = Date.valueOf(dobStr);
            PatientDAO.insertPatient(fName, mName, lName, dob, locality, town);
        });

        delete.addActionListener(e -> {
            String id = JOptionPane.showInputDialog("Patient ID");
            PatientDAO.deletePatient(Integer.parseInt(id));
        });

        update.addActionListener(e -> {
            String idStr = JOptionPane.showInputDialog("Patient ID");
            int id = Integer.parseInt(idStr);

            String fName = JOptionPane.showInputDialog("First Name");
            String mName = JOptionPane.showInputDialog("Middle Name");
            String lName = JOptionPane.showInputDialog("Last Name");
            String dobStr = JOptionPane.showInputDialog("Date of Birth (YYYY-MM-DD)");
            String locality = JOptionPane.showInputDialog("Locality");
            String town = JOptionPane.showInputDialog("Town/City");

            Date dob = Date.valueOf(dobStr);
            PatientDAO.updatePatient(id, fName, mName, lName, dob, locality, town);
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
