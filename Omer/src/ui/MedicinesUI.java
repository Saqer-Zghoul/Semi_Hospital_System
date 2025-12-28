package ui;

import javax.swing.*;
import dao.MedicinesDAO;

public class MedicinesUI {

    public static void show() {
        JFrame f = new JFrame("Medicines Management");

        JButton find = new JButton("Find Medicine");
        JButton insert = new JButton("Insert Medicine");
        JButton update = new JButton("Update Medicine");
        JButton delete = new JButton("Delete Medicine");
        JButton viewAll = new JButton("View All Medicines");

        find.setBounds(50,30,200,30);
        insert.setBounds(50,70,200,30);
        update.setBounds(50,110,200,30);
        delete.setBounds(50,150,200,30);
        viewAll.setBounds(50,190,200,30);

        // Actions
        viewAll.addActionListener(e -> MedicinesDAO.getAllMedicines());

        find.addActionListener(e -> {
            String code = JOptionPane.showInputDialog("Enter Medicine Code");
            MedicinesDAO.findMedicine(code);
        });

        insert.addActionListener(e -> {
            String code = JOptionPane.showInputDialog("Medicine Code");
            String name = JOptionPane.showInputDialog("Medicine Name");
            String priceStr = JOptionPane.showInputDialog("Price");
            String stockStr = JOptionPane.showInputDialog("Stock Quantity");

            double price = Double.parseDouble(priceStr);
            int stock = Integer.parseInt(stockStr);

            MedicinesDAO.insertMedicine(code, name, price, stock);
        });

        update.addActionListener(e -> {
            String code = JOptionPane.showInputDialog("Medicine Code");
            String name = JOptionPane.showInputDialog("Medicine Name");
            String priceStr = JOptionPane.showInputDialog("Price");
            String stockStr = JOptionPane.showInputDialog("Stock Quantity");

            double price = Double.parseDouble(priceStr);
            int stock = Integer.parseInt(stockStr);

            MedicinesDAO.updateMedicine(code, name, price, stock);
        });

        delete.addActionListener(e -> {
            String code = JOptionPane.showInputDialog("Medicine Code");
            MedicinesDAO.deleteMedicine(code);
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
