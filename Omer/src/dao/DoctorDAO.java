package dao;

import java.sql.*;
import util.DBConnection;

public class DoctorDAO {

    // Insert Doctor
	 public static void insertDoctor(String fName, String mName, String lName,
             String[] specializations, String[] qualifications) {
String sqlDoctor = "INSERT INTO Doctors_0244478 (First_Name, Middle_Name, Last_Name) VALUES (?, ?, ?)";

Connection con = null;

try {
con = DBConnection.getConnection();
con.setAutoCommit(false);

PreparedStatement ps = con.prepareStatement(sqlDoctor, Statement.RETURN_GENERATED_KEYS);
ps.setString(1, fName);
ps.setString(2, mName);
ps.setString(3, lName);
ps.executeUpdate();

ResultSet rs = ps.getGeneratedKeys();
rs.next();
int doctorId = rs.getInt(1);

// Insert specializations
insertSpecializations(con, doctorId, specializations);

// Insert qualifications
insertQualifications(con, doctorId, qualifications);

con.commit();
System.out.println("Doctor inserted successfully with specializations and qualifications");

} catch (Exception e) {
try { if (con != null) con.rollback(); } catch (Exception ex) {}
e.printStackTrace();
} finally {
try { if (con != null) con.setAutoCommit(true); } catch (SQLException e) {}
}
}

private static void insertSpecializations(Connection con, int doctorId, String[] specs) throws SQLException {
String sql = "INSERT INTO Doctors_Specializations_0244478 (Doctor_id, Specialization) VALUES (?, ?)";
try (PreparedStatement ps = con.prepareStatement(sql)) {
for (String spec : specs) {
ps.setInt(1, doctorId);
ps.setString(2, spec);
ps.addBatch();
}
ps.executeBatch();
}
}

private static void insertQualifications(Connection con, int doctorId, String[] quals) throws SQLException {
String sql = "INSERT INTO Doctors_Qualifications_0244478 (Doctor_id, Qualification) VALUES (?, ?)";
try (PreparedStatement ps = con.prepareStatement(sql)) {
for (String qual : quals) {
ps.setInt(1, doctorId);
ps.setString(2, qual);
ps.addBatch();
}
ps.executeBatch();
}
}

public static void updateDoctorInteractive(int id, String fName, String mName, String lName,
        String[] specializations, String[] qualifications) {
Connection con = null;
try {
con = DBConnection.getConnection();
con.setAutoCommit(false);

// تحديث بيانات الدكتور الأساسية
String sqlUpdate = "UPDATE Doctors_0244478 SET First_Name=?, Middle_Name=?, Last_Name=? WHERE Doctor_id=?";
try (PreparedStatement ps = con.prepareStatement(sqlUpdate)) {
ps.setString(1, fName);
ps.setString(2, mName);
ps.setString(3, lName);
ps.setInt(4, id);
ps.executeUpdate();
}

// مسح المؤهلات والاختصاصات القديمة
try (PreparedStatement psSpec = con.prepareStatement(
"DELETE FROM Doctors_Specializations_0244478 WHERE Doctor_id=?")) {
psSpec.setInt(1, id);
psSpec.executeUpdate();
}

try (PreparedStatement psQual = con.prepareStatement(
"DELETE FROM Doctors_Qualifications_0244478 WHERE Doctor_id=?")) {
psQual.setInt(1, id);
psQual.executeUpdate();
}

// إدخال المؤهلات الجديدة
insertSpecializations(con, id, specializations);
insertQualifications(con, id, qualifications);

con.commit();
System.out.println("Doctor updated successfully");

} catch (Exception e) {
try { if (con != null) con.rollback(); } catch (Exception ex) {}
e.printStackTrace();
} finally {
try { if (con != null) con.setAutoCommit(true); } catch (SQLException e) {}
}
}
    // Get All Doctors
    public static void getAllDoctors() {
        String sql = "SELECT * FROM Doctors_0244478";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("ID\tFirst\tMiddle\tLast");
            System.out.println("--------------------------------");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("Doctor_id") + "\t" +
                        rs.getString("First_Name") + "\t" +
                        rs.getString("Middle_Name") + "\t" +
                        rs.getString("Last_Name")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Find Doctor by ID
    public static void findDoctorById(int id) {
        String sql = "SELECT * FROM Doctors_0244478 WHERE Doctor_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Doctor Found:");
                System.out.println(
                        rs.getInt("Doctor_id") + " - " +
                        rs.getString("First_Name") + " " +
                        rs.getString("Last_Name")
                );

                getDoctorSpecializations(id);
                getDoctorQualifications(id);
            } else {
                System.out.println("Doctor not found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Update Doctor
    public static void updateDoctor(int id, String fName, String mName, String lName) {
        String sql = "UPDATE Doctors_0244478 SET First_Name=?, Middle_Name=?, Last_Name=? WHERE Doctor_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, fName);
            ps.setString(2, mName);
            ps.setString(3, lName);
            ps.setInt(4, id);

            ps.executeUpdate();
            System.out.println("Doctor updated successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete Doctor
    public static void deleteDoctor(int id) {
        Connection con = null;
        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false); // Transaction

            // 1️⃣ حذف الاختصاصات
            try (PreparedStatement psSpec = con.prepareStatement(
                    "DELETE FROM Doctors_Specializations_0244478 WHERE Doctor_id=?")) {
                psSpec.setInt(1, id);
                psSpec.executeUpdate();
            }

            // 2️⃣ حذف المؤهلات
            try (PreparedStatement psQual = con.prepareStatement(
                    "DELETE FROM Doctors_Qualifications_0244478 WHERE Doctor_id=?")) {
                psQual.setInt(1, id);
                psQual.executeUpdate();
            }

            // 3️⃣ حذف الدكتور نفسه
            try (PreparedStatement psDoc = con.prepareStatement(
                    "DELETE FROM Doctors_0244478 WHERE Doctor_id=?")) {
                psDoc.setInt(1, id);
                psDoc.executeUpdate();
            }

            con.commit();
            System.out.println("Doctor deleted successfully");

        } catch (Exception e) {
            try { if (con != null) con.rollback(); } catch (Exception ex) {}
            e.printStackTrace();
        } finally {
            try { if (con != null) con.setAutoCommit(true); } catch (SQLException e) {}
        }
    }

    // 🔹 Specializations
    private static void getDoctorSpecializations(int id) {
        String sql = "SELECT Specialization FROM Doctors_Specializations_0244478 WHERE Doctor_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            System.out.println("Specializations:");
            while (rs.next()) {
                System.out.println("- " + rs.getString("Specialization"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔹 Qualifications
    private static void getDoctorQualifications(int id) {
        String sql = "SELECT Qualification FROM Doctors_Qualifications_0244478 WHERE Doctor_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            System.out.println("Qualifications:");
            while (rs.next()) {
                System.out.println("- " + rs.getString("Qualification"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
