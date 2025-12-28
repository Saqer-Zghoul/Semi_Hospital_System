package dao;

import util.DBConnection;
import java.sql.*;
import java.util.Map;

public class BillsDAO {

    // Insert Bill + Bill Details
    public static void insertBill(int patientId, Map<String, Integer> medicines) {
        Connection con = null;
        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false);

            // 1️⃣ Insert into Bills table
            String sqlBill = "INSERT INTO Bills_0244478 (Patient_id, Bill_Date) VALUES (?, CURRENT_DATE)";
            PreparedStatement psBill = con.prepareStatement(sqlBill, Statement.RETURN_GENERATED_KEYS);
            psBill.setInt(1, patientId);
            psBill.executeUpdate();

            ResultSet rs = psBill.getGeneratedKeys();
            rs.next();
            int billId = rs.getInt(1);

            // 2️⃣ Insert into Bills_Details table
            String sqlDetails = "INSERT INTO Bills_Details_0244478 (Bill_id, Medicine_Code, Quantity) VALUES (?, ?, ?)";
            PreparedStatement psDetails = con.prepareStatement(sqlDetails);

            for (Map.Entry<String, Integer> entry : medicines.entrySet()) {
                psDetails.setInt(1, billId);
                psDetails.setString(2, entry.getKey());
                psDetails.setInt(3, entry.getValue());
                psDetails.addBatch();
            }

            psDetails.executeBatch();

            con.commit();
            System.out.println("Bill inserted successfully with details.");

        } catch (Exception e) {
            try { if (con != null) con.rollback(); } catch (Exception ex) {}
            e.printStackTrace();
        } finally {
            try { if (con != null) con.setAutoCommit(true); } catch (SQLException e) {}
        }
    }

    // Delete Bill (including Bill Details)
    public static void deleteBill(int billId) {
        Connection con = null;
        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false);

            // Delete Bill Details first
            try (PreparedStatement psDetails = con.prepareStatement(
                    "DELETE FROM Bills_Details_0244478 WHERE Bill_id=?")) {
                psDetails.setInt(1, billId);
                psDetails.executeUpdate();
            }

            // Delete Bill itself
            try (PreparedStatement psBill = con.prepareStatement(
                    "DELETE FROM Bills_0244478 WHERE Bill_id=?")) {
                psBill.setInt(1, billId);
                psBill.executeUpdate();
            }

            con.commit();
            System.out.println("Bill deleted successfully.");

        } catch (Exception e) {
            try { if (con != null) con.rollback(); } catch (Exception ex) {}
            e.printStackTrace();
        } finally {
            try { if (con != null) con.setAutoCommit(true); } catch (SQLException e) {}
        }
    }

    // Find Bill by ID (show Bill and its Details)
    public static void findBill(int billId) {
        String sqlBill = "SELECT b.Bill_id, b.Bill_Date, p.First_Name, p.Middle_Name, p.Last_Name " +
                         "FROM Bills_0244478 b JOIN Patients_0244478 p ON b.Patient_id=p.Patient_id " +
                         "WHERE b.Bill_id=?";
        String sqlDetails = "SELECT Medicine_Code, Quantity FROM Bills_Details_0244478 WHERE Bill_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement psBill = con.prepareStatement(sqlBill);
             PreparedStatement psDetails = con.prepareStatement(sqlDetails)) {

            psBill.setInt(1, billId);
            ResultSet rsBill = psBill.executeQuery();

            if (rsBill.next()) {
                System.out.println("Bill ID: " + rsBill.getInt("Bill_id"));
                System.out.println("Date: " + rsBill.getDate("Bill_Date"));
                System.out.println("Patient: " + rsBill.getString("First_Name") + " " +
                        rsBill.getString("Middle_Name") + " " +
                        rsBill.getString("Last_Name"));

                psDetails.setInt(1, billId);
                ResultSet rsDetails = psDetails.executeQuery();

                System.out.println("Medicines:");
                while (rsDetails.next()) {
                    System.out.println(rsDetails.getString("Medicine_Code") + " | Quantity: " +
                            rsDetails.getInt("Quantity"));
                }
            } else {
                System.out.println("Bill not found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Get all Bills
    public static void getAllBills() {
        String sql = "SELECT b.Bill_id, b.Bill_Date, p.First_Name, p.Middle_Name, p.Last_Name " +
                     "FROM Bills_0244478 b JOIN Patients_0244478 p ON b.Patient_id=p.Patient_id";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("All Bills:");
            while (rs.next()) {
                System.out.println("Bill ID: " + rs.getInt("Bill_id") +
                        " | Date: " + rs.getDate("Bill_Date") +
                        " | Patient: " + rs.getString("First_Name") + " " +
                        rs.getString("Middle_Name") + " " +
                        rs.getString("Last_Name"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
