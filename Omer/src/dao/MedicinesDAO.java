package dao;

import util.DBConnection;
import java.sql.*;

public class MedicinesDAO {

    // Insert Medicine
    public static void insertMedicine(String code, String name, double price, int stock) {
        String sql = "INSERT INTO Medicines_0244478 (Medicine_Code, Medicine_Name, Price, Stock_Quantity) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, code);
            ps.setString(2, name);
            ps.setDouble(3, price);
            ps.setInt(4, stock);
            ps.executeUpdate();
            System.out.println("Medicine inserted successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Update Medicine
    public static void updateMedicine(String code, String name, double price, int stock) {
        String sql = "UPDATE Medicines_0244478 SET Medicine_Name=?, Price=?, Stock_Quantity=? WHERE Medicine_Code=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setDouble(2, price);
            ps.setInt(3, stock);
            ps.setString(4, code);
            ps.executeUpdate();
            System.out.println("Medicine updated successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete Medicine
    public static void deleteMedicine(String code) {
        Connection con = null;
        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false);

            // حذف من تفاصيل الفواتير أولاً
            try (PreparedStatement psBillDetails = con.prepareStatement(
                    "DELETE FROM Bills_Details_0244478 WHERE Medicine_Code=?")) {
                psBillDetails.setString(1, code);
                psBillDetails.executeUpdate();
            }

            // حذف الدواء نفسه
            try (PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM Medicines_0244478 WHERE Medicine_Code=?")) {
                ps.setString(1, code);
                ps.executeUpdate();
            }

            con.commit();
            System.out.println("Medicine deleted successfully");

        } catch (Exception e) {
            try { if (con != null) con.rollback(); } catch (Exception ex) {}
            e.printStackTrace();
        } finally {
            try { if (con != null) con.setAutoCommit(true); } catch (SQLException e) {}
        }
    }

    // Find Medicine by Code
    public static void findMedicine(String code) {
        String sql = "SELECT * FROM Medicines_0244478 WHERE Medicine_Code=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, code);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Code: " + rs.getString("Medicine_Code"));
                System.out.println("Name: " + rs.getString("Medicine_Name"));
                System.out.println("Price: " + rs.getDouble("Price"));
                System.out.println("Stock: " + rs.getInt("Stock_Quantity"));
            } else {
                System.out.println("Medicine not found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Get all Medicines
    public static void getAllMedicines() {
        String sql = "SELECT * FROM Medicines_0244478";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("Medicines List:");
            while (rs.next()) {
                System.out.println(rs.getString("Medicine_Code") + " | " +
                        rs.getString("Medicine_Name") + " | " +
                        rs.getDouble("Price") + " | " +
                        rs.getInt("Stock_Quantity"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
