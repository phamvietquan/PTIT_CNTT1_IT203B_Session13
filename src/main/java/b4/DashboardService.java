package b4;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DashboardService {
    public List<BenhNhanDTO> getDashboard() throws Exception {
        List<BenhNhanDTO> result = new ArrayList<>();
        Map<Integer, BenhNhanDTO> map = new HashMap<>();
        Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hospital_dashboard",
                "root",
                "quan2908"
        );
        String sql = """
            SELECT bn.maBenhNhan, bn.ten,dv.maDichVu, dv.tenDichVu
            FROM BenhNhan bn
            LEFT JOIN DichVuSuDung dv 
            ON bn.maBenhNhan = dv.maBenhNhan
            WHERE bn.status = 'IN_TREATMENT'
        """;
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            int maBN = rs.getInt("maBenhNhan");
            BenhNhanDTO bn = map.get(maBN);
            if (bn == null) {
                bn = new BenhNhanDTO(maBN, rs.getString("ten"));
                map.put(maBN, bn);
                result.add(bn);
            }
            int maDV = rs.getInt("maDichVu");
            if (!rs.wasNull()) {
                String tenDV = rs.getString("tenDichVu");
                bn.dsDichVu.add(new DichVu(maDV, tenDV));
            }
        }
        conn.close();
        return result;
    }
}
