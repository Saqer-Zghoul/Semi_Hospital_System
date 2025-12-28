package dao;

import util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PatientDAO {

    // Insert Patient
    public static void insertPatient(String fName, String mName, String lName,
                                     Date dob, String locality, String townCity) {
        String sql = "INSERT INTO Patients_0244478 (First_Name, Middle_Name, Last_Name, DOB, Locality, Town_City) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, fName);
            ps.setString(2, mName);
            ps.setString(3, lName);
            ps.setDate(4, dob);
            ps.setString(5, locality);
            ps.setString(6, townCity);

            ps.executeUpdate();
            System.out.println("Patient inserted successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Update Patient
    public static void updatePatient(int id, String fName, String mName, String lName,
                                     Date dob, String locality, String townCity) {
        String sql = "UPDATE Patients_0244478 SET First_Name=?, Middle_Name=?, Last_Name=?, DOB=?, Locality=?, Town_City=? WHERE Patient_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, fName);
            ps.setString(2, mName);
            ps.setString(3, lName);
            ps.setDate(4, dob);
            ps.setString(5, locality);
            ps.setString(6, townCity);
            ps.setInt(7, id);

            ps.executeUpdate();
            System.out.println("Patient updated successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete Patient
    public static void deletePatient(int id) {
        Connection con = null;
        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false);

            // حذف العلاجات المرتبطة بالمريض أولاً
            try (PreparedStatement psTreat = con.prepareStatement(
                    "DELETE FROM Treatments_0244478 WHERE Patient_id=?")) {
                psTreat.setInt(1, id);
                psTreat.executeUpdate();
            }

            // حذف الفواتير المرتبطة بالمريض أولاً
            try (PreparedStatement psBillDetails = con.prepareStatement(
                    "DELETE bd FROM Bills_Details_0244478 bd JOIN Bills_0244478 b ON bd.Bill_id=b.Bill_id WHERE b.Patient_id=?")) {
                psBillDetails.setInt(1, id);
                psBillDetails.executeUpdate();
            }

            try (PreparedStatement psBills = con.prepareStatement(
                    "DELETE FROM Bills_0244478 WHERE Patient_id=?")) {
                psBills.setInt(1, id);
                psBills.executeUpdate();
            }

            // حذف المريض نفسه
            try (PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM Patients_0244478 WHERE Patient_id=?")) {
                ps.setInt(1, id);
                ps.executeUpdate();
            }

            con.commit();
            System.out.println("Patient deleted successfully");

        } catch (Exception e) {
            try { if (con != null) con.rollback(); } catch (Exception ex) {}
            e.printStackTrace();
        } finally {
            try { if (con != null) con.setAutoCommit(true); } catch (SQLException e) {}
        }
    }

    // Find Patient by ID
    public static void findPatientById(int id) {
        String sql = "SELECT * FROM Patients_0244478 WHERE Patient_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Patient ID: " + rs.getInt("Patient_id"));
                System.out.println("Name: " + rs.getString("First_Name") + " " + rs.getString("Middle_Name") + " " + rs.getString("Last_Name"));
                System.out.println("DOB: " + rs.getDate("DOB"));
                System.out.println("Locality: " + rs.getString("Locality"));
                System.out.println("Town/City: " + rs.getString("Town_City"));
            } else {
                System.out.println("Patient not found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Get all Patients
    public static void getAllPatients() {
        String sql = "SELECT * FROM Patients_0244478";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("Patient List:");
            while (rs.next()) {
                System.out.println(rs.getInt("Patient_id") + " | " +
                        rs.getString("First_Name") + " " +
                        rs.getString("Middle_Name") + " " +
                        rs.getString("Last_Name") + " | " +
                        rs.getDate("DOB") + " | " +
                        rs.getString("Locality") + " | " +
                        rs.getString("Town_City"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
