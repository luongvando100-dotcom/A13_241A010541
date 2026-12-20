package vn.edu.vhu.ltdd.a12sqlite;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

import org.junit.Before;
import org.junit.Test;

public class ValidateUtilTest {

    private String maHopLe;

    @Before
    public void chuanBi() {
        maHopLe = "241A010501";
    }

    @Test
    public void maSv_dungMuoiKyTu_hopLe() {
        assertNull(ValidateUtil.kiemTraMaSv(maHopLe));
    }

    @Test
    public void maSv_khongDuMuoiKyTu_baoLoiDoDai() {
        assertEquals("Mã sinh viên phải có đúng 10 ký tự",
                ValidateUtil.kiemTraMaSv("241A01050"));
    }

    @Test
    public void maSv_null_baoLoiTrong() {
        assertNotNull(ValidateUtil.kiemTraMaSv(null));
    }

    @Test
    public void hoTen_haiTu_hopLe() {
        assertNull(ValidateUtil.kiemTraHoTen("Nguyễn An"));
    }

    @Test
    public void hoTen_motTu_baoLoi() {
        assertNotNull(ValidateUtil.kiemTraHoTen("An"));
    }

    @Test
    public void hoTen_coChuSo_baoLoi() {
        assertNotNull(ValidateUtil.kiemTraHoTen("Nguyễn Văn 2"));
    }

    @Test
    public void email_boTrong_chapNhan() {
        assertNull(ValidateUtil.kiemTraEmail(""));
        assertNull(ValidateUtil.kiemTraEmail(null));
    }

    @Test
    public void email_dungDinhDang_hopLe() {
        assertNull(ValidateUtil.kiemTraEmail("an.nv@vhu.edu.vn"));
    }

    @Test
    public void email_thieuCham_baoLoi() {
        assertNotNull(ValidateUtil.kiemTraEmail("an@vhu"));
    }

    @Test
    public void email_haiKyTuA_baoLoi() {
        assertNotNull(ValidateUtil.kiemTraEmail("a@b@vhu.edu.vn"));
    }

    @Test
    public void email_khongCoKyTuA_baoLoi() {
        assertNotNull(ValidateUtil.kiemTraEmail("anvhu.edu.vn"));
    }

    @Test
    public void email_khongCoDauCham_baoLoi() {
        assertNotNull(ValidateUtil.kiemTraEmail("an@vhu"));
    }

    @Test
    public void email_dauChamDauMien_baoLoi() {
        assertNotNull(ValidateUtil.kiemTraEmail("an@.vhu"));
    }

    @Test
    public void email_dauChamCuoiMien_baoLoi() {
        assertNotNull(ValidateUtil.kiemTraEmail("an@vhu."));
    }

    @Test
    public void diem_dauPhayThapPhan_chapNhan() {
        assertNull(ValidateUtil.kiemTraDiem("8,5"));
    }

    @Test
    public void diem_lonHonMuoi_baoLoi() {
        assertNotNull(ValidateUtil.kiemTraDiem("10.1"));
    }

    @Test
    public void diem_khongPhaiSo_baoLoi() {
        assertEquals("Điểm phải là số", ValidateUtil.kiemTraDiem("tám"));
    }
}
