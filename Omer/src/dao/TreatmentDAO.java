package dao;

import util.DBConnection;
import java.sql.*;

public class TreatmentDAO {

    // Insert Treatment
	public static void insertTreatment(int doctorId, int patientId,  String notes) {
	    String sql =
	        "INSERT INTO Treatments_0244478 " +
	        "(Doctor_id, Patient_id,  Notes) " +
	        "VALUES (?, ?, ?)";

	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setInt(1, doctorId);
	        ps.setInt(2, patientId);
	        
	        ps.setString(3, notes);

	        ps.executeUpdate();
	        System.out.println("Treatment inserted successfully");

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

    // Delete Treatment by ID
    public static void deleteTreatment(int treatmentId) {
        String sql = "DELETE FROM Treatments_0244478 WHERE Treatment_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, treatmentId);
            ps.executeUpdate();
            System.out.println("Treatment deleted successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔥 Find Treatments by Patient ID
    public static void findTreatmentsByPatient(int patientId) {
        String sql =
            "SELECT t.Treatment_id, t.Treatment_Date,  t.Notes, " +
            "d.First_Name, d.Middle_Name, d.Last_Name" +
            "FROM Treatments_0244478 t " +
            "JOIN Doctors_0244478 d ON t.Doctor_id = d.Doctor_id " +
            "WHERE t.Patient_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, patientId);
            ResultSet rs = ps.executeQuery();

            System.out.println("Treatments for Patient ID: " + patientId);
            while (rs.next()) {
            	System.out.println(
            		    "Treatment ID: " + rs.getInt("Treatment_id") +
            		    " | Date: " + rs.getDate("Treatment_Date") +
            		    " | Doctor: " +
            		    rs.getString("First_Name") + " " +
            		    rs.getString("Last_Name") +
            		    " | Notes: " + rs.getString("Notes")
            		);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // View All Treatments
    public static void getAllTreatments() {
        String sql =
            "SELECT t.Treatment_id, t.Treatment_Date, " +
            "p.First_Name AS PF, p.Last_Name AS PL, " +
            "d.First_Name AS DF, d.Last_Name AS DL , t.Notes " +
            "FROM Treatments_0244478 t " +
            "JOIN Patients_0244478 p ON t.Patient_id = p.Patient_id " +
            "JOIN Doctors_0244478 d ON t.Doctor_id = d.Doctor_id";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("All Treatments:");
            while (rs.next()) {
                System.out.println(
                    "Treatment ID: " + rs.getInt("Treatment_id") +
                    " | Date: " + rs.getDate("Treatment_Date") +
                    " | Patient: " + rs.getString("PF") + " " + rs.getString("PL") +
                    " | Doctor: " + rs.getString("DF") + " " + rs.getString("DL") + 
                    " | Notes: " + rs.getString("Notes") 
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
