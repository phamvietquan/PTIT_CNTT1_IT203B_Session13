package b5;

import java.sql.*;

public class BedService {

    public void showEmptyBeds() {
        try (Connection conn = DatabaseManager.getConnection()) {

            String sql = "SELECT * FROM Beds WHERE status = 'EMPTY'";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("Danh sách giường trống:");
            while (rs.next()) {
                System.out.println("Giường: " + rs.getInt("bed_id"));
            }

        } catch (Exception e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }
}