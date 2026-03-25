package b5;

import java.sql.*;

public class BenhNhanController {

    public void tiepNhan(String name, int age, int bedId, double amount) {
        Connection conn = null;
        try {
            conn = DatabaseManager.getConnection();
            conn.setAutoCommit(false);
            String sql1 = "INSERT INTO Patients(name, age, bed_id) VALUES (?, ?, ?)";
            PreparedStatement ps1 = conn.prepareStatement(sql1, Statement.RETURN_GENERATED_KEYS);
            ps1.setString(1, name);
            ps1.setInt(2, age);
            ps1.setInt(3, bedId);
            ps1.executeUpdate();
            ResultSet rs = ps1.getGeneratedKeys();
            int patientId = 0;
            if (rs.next()) patientId = rs.getInt(1);
            String sql2 = "UPDATE Beds SET status = 'OCCUPIED' WHERE bed_id = ? AND status = 'EMPTY'";
            PreparedStatement ps2 = conn.prepareStatement(sql2);
            ps2.setInt(1, bedId);
            int r2 = ps2.executeUpdate();
            if (r2 == 0) {
                throw new Exception("Giường đã có người hoặc không tồn tại!");
            }
            String sql3 = "INSERT INTO Finance(patient_id, amount) VALUES (?, ?)";
            PreparedStatement ps3 = conn.prepareStatement(sql3);
            ps3.setInt(1, patientId);
            ps3.setDouble(2, amount);
            ps3.executeUpdate();
            conn.commit();
            System.out.println("Tiếp nhận bệnh nhân thành công!");

        } catch (Exception e) {
            try {
                if (conn != null) conn.rollback();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            System.out.println("Lỗi: " + e.getMessage());

        } finally {
            try {
                if (conn != null) conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}