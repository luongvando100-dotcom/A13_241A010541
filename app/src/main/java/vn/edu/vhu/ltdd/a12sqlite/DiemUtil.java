package vn.edu.vhu.ltdd.a12sqlite;

import java.util.List;

public final class DiemUtil {

    private DiemUtil() { }

    public static double trungBinh(List<Double> dsDiem) {
        if (dsDiem == null || dsDiem.isEmpty()) return 0;
        double tong = 0;
        int dem = 0;
        for (Double d : dsDiem) {
            if (d != null) {
                tong += d;
                dem++;
            }
        }
        if (dem == 0) return 0;
        return Math.round(tong / dem * 100) / 100.0;
    }

    public static String xepLoai(double diem) {
        if (diem < 0 || diem > 10) {
            throw new IllegalArgumentException("Điểm ngoài khoảng 0–10: " + diem);
        }
        if (diem >= 9) return "Xuất sắc";
        if (diem >= 8) return "Giỏi";
        if (diem >= 7) return "Khá";
        if (diem >= 5) return "Trung bình";
        return "Yếu";
    }

    public static int demDat(List<Double> dsDiem) {
        if (dsDiem == null) return 0;
        int dem = 0;
        for (Double d : dsDiem) {
            if (d != null && d >= 5) dem++;
        }
        return dem;
    }

    public static double tiLeDat(List<Double> dsDiem) {
        if (dsDiem == null || dsDiem.isEmpty()) return 0;
        double tiLe = demDat(dsDiem) * 100.0 / dsDiem.size();
        return Math.round(tiLe * 10) / 10.0;
    }
}
