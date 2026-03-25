package b3;

import java.sql.*;

public class XuatVienService {

    public void xuatVienVaThanhToan(int maBenhNhan, double tienVienPhi) {
        Connection conn = null;

        try {
            conn = DatabaseManager.getConnection();
            conn.setAutoCommit(false);
            String sqlSelect = "SELECT balance, bed_id FROM Patients WHERE patient_id = ?";
            PreparedStatement psSelect = conn.prepareStatement(sqlSelect);
            psSelect.setInt(1, maBenhNhan);
            ResultSet rs = psSelect.executeQuery();

            if (!rs.next()) {
                throw new Exception("Bệnh nhân không tồn tại!");
            }
            double balance = rs.getDouble("balance");
            int bedId = rs.getInt("bed_id");
            if (balance < tienVienPhi) {
                throw new Exception("Không đủ tiền để thanh toán!");
            }
            String sqlUpdateBalance = "UPDATE Patients SET balance = balance - ? WHERE patient_id = ?";
            PreparedStatement ps1 = conn.prepareStatement(sqlUpdateBalance);
            ps1.setDouble(1, tienVienPhi);
            ps1.setInt(2, maBenhNhan);

            int r1 = ps1.executeUpdate();
            String sqlUpdateBed = "UPDATE Beds SET status = 'EMPTY' WHERE bed_id = ?";
            PreparedStatement ps2 = conn.prepareStatement(sqlUpdateBed);
            ps2.setInt(1, bedId);

            int r2 = ps2.executeUpdate();
            String sqlUpdatePatient = "UPDATE Patients SET status = 'DISCHARGED' WHERE patient_id = ?";
            PreparedStatement ps3 = conn.prepareStatement(sqlUpdatePatient);
            ps3.setInt(1, maBenhNhan);

            int r3 = ps3.executeUpdate();
            if (r1 == 0 || r2 == 0 || r3 == 0) {
                throw new Exception("Cập nhật thất bại (Row = 0)!");
            }
            conn.commit();
            System.out.println("Xuất viện thành công!");
        } catch (Exception e) {

            try {
                if (conn != null) conn.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            System.out.println("Xuất viện thất bại: " + e.getMessage());
        } finally {
            try {
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}