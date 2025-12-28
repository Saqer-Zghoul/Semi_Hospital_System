import java.sql.*;
import util.DBConnection;
public class Patients {

    public static void insertPatient(String fName, String mName, String lName, Date dob, String city) {
        String sql = "INSERT INTO Patients_0244478 (First_Name, Middle_Name, Last_Name, DOB, Town_City) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, fName);
            ps.setString(2, mName);
            ps.setString(3, lName);
            ps.setDate(4, dob);
            ps.setString(5, city);
            ps.executeUpdate();

            System.out.println("Patient inserted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void getAllPatients() {
        String sql = "SELECT * FROM Patients_0244478";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("ID\tName\tCity");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("Patient_id") + "\t" +
                        rs.getString("First_Name") + " " +
                        rs.getString("Last_Name") + "\t" +
                        rs.getString("Town_City")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
