package ui;

import javax.swing.*;
import dao.BillsDAO;
import java.util.HashMap;
import java.util.Map;

public class BillsUI {

    public static void show() {
        JFrame f = new JFrame("Bills Management");

        JButton find = new JButton("Find Bill");
        JButton insert = new JButton("Insert Bill");
        JButton delete = new JButton("Delete Bill");
        JButton viewAll = new JButton("View All Bills");

        find.setBounds(50,30,200,30);
        insert.setBounds(50,70,200,30);
        delete.setBounds(50,110,200,30);
        viewAll.setBounds(50,150,200,30);

        // Actions
        viewAll.addActionListener(e -> BillsDAO.getAllBills());

        find.addActionListener(e -> {
            String idStr = JOptionPane.showInputDialog("Enter Bill ID");
            int id = Integer.parseInt(idStr);
            BillsDAO.findBill(id);
        });

        insert.addActionListener(e -> {
            String patientIdStr = JOptionPane.showInputDialog("Enter Patient ID");
            int patientId = Integer.parseInt(patientIdStr);

            Map<String, Integer> medicines = new HashMap<>();
            while (true) {
                String medCode = JOptionPane.showInputDialog("Enter Medicine Code (Cancel/Empty to finish)");
                if (medCode == null || medCode.isEmpty()) break;
                String qtyStr = JOptionPane.showInputDialog("Enter Quantity for " + medCode);
                int qty = Integer.parseInt(qtyStr);
                medicines.put(medCode, qty);
            }

            BillsDAO.insertBill(patientId, medicines);
        });

        delete.addActionListener(e -> {
            String idStr = JOptionPane.showInputDialog("Enter Bill ID to delete");
            int id = Integer.parseInt(idStr);
            BillsDAO.deleteBill(id);
        });

        f.add(find);
        f.add(insert);
        f.add(delete);
        f.add(viewAll);

        f.setSize(300,300);
        f.setLayout(null);
        f.setVisible(true);
    }
}
