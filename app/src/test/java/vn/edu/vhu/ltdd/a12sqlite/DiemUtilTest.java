package vn.edu.vhu.ltdd.a12sqlite;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DiemUtilTest {

    private static final double SAI_SO = 0.001;

    @Test
    public void trungBinh_truongHopThuong_tinhDung() {
        List<Double> ds = Arrays.asList(8.0, 6.0, 10.0);
        assertEquals(8.0, DiemUtil.trungBinh(ds), SAI_SO);
    }

    @Test
    public void trungBinh_danhSachRong_traVe0() {
        assertEquals(0.0, DiemUtil.trungBinh(new ArrayList<>()), SAI_SO);
    }

    @Test
    public void xepLoai_tungMoc_dungNhan() {
        assertEquals("Xuất sắc", DiemUtil.xepLoai(10));
        assertEquals("Xuất sắc", DiemUtil.xepLoai(9));
        assertEquals("Giỏi", DiemUtil.xepLoai(8.99));
        assertEquals("Giỏi", DiemUtil.xepLoai(8));
        assertEquals("Khá", DiemUtil.xepLoai(7.99));
        assertEquals("Khá", DiemUtil.xepLoai(7));
        assertEquals("Trung bình", DiemUtil.xepLoai(6.99));
        assertEquals("Trung bình", DiemUtil.xepLoai(5));
        assertEquals("Yếu", DiemUtil.xepLoai(4.99));
        assertEquals("Yếu", DiemUtil.xepLoai(0));
    }

    @Test
    public void xepLoai_ngoaiKhoang_nemNgoaiLe() {
        assertThrows(IllegalArgumentException.class, () -> DiemUtil.xepLoai(-0.1));
        assertThrows(IllegalArgumentException.class, () -> DiemUtil.xepLoai(10.1));
    }

    @Test
    public void demDat_coNullTrongDanhSach_boQuaNull() {
        List<Double> ds = new ArrayList<>(Arrays.asList(8.0, null, 4.0, 5.0));
        assertEquals(2, DiemUtil.demDat(ds));
    }

    @Test
    public void demDat_danhSachNull_traVe0() {
        assertEquals(0, DiemUtil.demDat(null));
    }

    @Test
    public void tiLeDat_batHetChiaNguyen() {
        List<Double> ds = Arrays.asList(8.0, 4.0, 4.0);
        assertEquals(33.3, DiemUtil.tiLeDat(ds), SAI_SO);
    }

    @Test
    public void tiLeDat_danhSachRong_traVe0() {
        assertEquals(0.0, DiemUtil.tiLeDat(new ArrayList<>()), SAI_SO);
    }
}
