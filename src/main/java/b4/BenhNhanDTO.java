package b4;

import java.util.ArrayList;
import java.util.List;

public class BenhNhanDTO {
    int maBenhNhan;
    String ten;
    List<DichVu> dsDichVu = new ArrayList<>();

    public BenhNhanDTO(int id, String ten) {
        this.maBenhNhan = id;
        this.ten = ten;
    }
}
