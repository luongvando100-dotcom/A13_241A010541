package vn.edu.vhu.ltdd.a12sqlite;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * DAO đầy đủ bốn tác vụ CRUD + tìm kiếm + sắp xếp.
 */
public class SinhVienDao {

    public static final int SX_HO_TEN = 0;
    public static final int SX_DIEM_GIAM = 1;
    public static final int SX_MA_SV = 2;

    private final DbHelper helper;

    public SinhVienDao(Context context) {
        this.helper = new DbHelper(context.getApplicationContext());
    }

    public long themMoi(SinhVien sv) {
        SQLiteDatabase db = helper.getWritableDatabase();
        long id = db.insert(DbHelper.TABLE, null, toContentValues(sv, db));
        if (id != -1) sv.setId(id);
        return id;
    }

    public List<SinhVien> danhSach(String tuKhoa, int kieuSapXep) {
        SQLiteDatabase db = helper.getReadableDatabase();

        String dieuKien = null;
        String[] thamSo = null;

        if (!TextUtils.isEmpty(tuKhoa)) {
            dieuKien = DbHelper.COL_HO_TEN + " LIKE ? OR "
                     + DbHelper.COL_MA_SV + " LIKE ? OR "
                     + DbHelper.COL_LOP + " LIKE ?";
            String mau = "%" + tuKhoa.trim() + "%";
            thamSo = new String[]{mau, mau, mau};
        }

        Cursor c = db.query(DbHelper.TABLE, null, dieuKien, thamSo,
                null, null, cotSapXep(kieuSapXep));
        try {
            return docTatCa(c);
        } finally {
            c.close();
        }
    }

    public SinhVien layTheoId(long id) {
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.query(DbHelper.TABLE, null,
                DbHelper.COL_ID + " = ?", new String[]{String.valueOf(id)},
                null, null, null);
        try {
            List<SinhVien> ds = docTatCa(c);
            return ds.isEmpty() ? null : ds.get(0);
        } finally {
            c.close();
        }
    }

    public boolean trungMaSv(String maSv, long idDangSua) {
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.query(DbHelper.TABLE, new String[]{DbHelper.COL_ID},
                DbHelper.COL_MA_SV + " = ? AND " + DbHelper.COL_ID + " <> ?",
                new String[]{maSv, String.valueOf(idDangSua)},
                null, null, null);
        try {
            return c.getCount() > 0;
        } finally {
            c.close();
        }
    }

    public int dem() {
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT COUNT(*) FROM " + DbHelper.TABLE, null);
        try {
            return c.moveToFirst() ? c.getInt(0) : 0;
        } finally {
            c.close();
        }
    }

    public int demDat() {
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT COUNT(*) FROM " + DbHelper.TABLE + " WHERE " + DbHelper.COL_DIEM + " >= 5", null);
        try {
            return c.moveToFirst() ? c.getInt(0) : 0;
        } finally {
            c.close();
        }
    }

    public double diemTrungBinh() {
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT AVG(" + DbHelper.COL_DIEM + ") FROM " + DbHelper.TABLE, null);
        try {
            return c.moveToFirst() ? c.getDouble(0) : 0;
        } finally {
            c.close();
        }
    }

    public double diemCaoNhat() {
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT MAX(" + DbHelper.COL_DIEM + ") FROM " + DbHelper.TABLE, null);
        try {
            return c.moveToFirst() ? c.getDouble(0) : 0;
        } finally {
            c.close();
        }
    }

    public int capNhat(SinhVien sv) {
        SQLiteDatabase db = helper.getWritableDatabase();
        return db.update(DbHelper.TABLE, toContentValues(sv, db),
                DbHelper.COL_ID + " = ?", new String[]{String.valueOf(sv.getId())});
    }

    public int xoa(long id) {
        SQLiteDatabase db = helper.getWritableDatabase();
        return db.delete(DbHelper.TABLE, DbHelper.COL_ID + " = ?",
                new String[]{String.valueOf(id)});
    }

    public int xoaNhieu(List<Long> dsId) {
        SQLiteDatabase db = helper.getWritableDatabase();
        int tong = 0;
        db.beginTransaction();
        try {
            for (Long id : dsId) {
                tong += db.delete(DbHelper.TABLE, DbHelper.COL_ID + " = ?",
                        new String[]{String.valueOf(id)});
            }
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
        return tong;
    }

    public void dong() {
        helper.close();
    }

    private ContentValues toContentValues(SinhVien sv, SQLiteDatabase db) {
        ContentValues v = new ContentValues();
        v.put(DbHelper.COL_MA_SV, sv.getMaSv());
        v.put(DbHelper.COL_HO_TEN, sv.getHoTen());
        v.put(DbHelper.COL_LOP, sv.getLop());
        v.put(DbHelper.COL_DIEM, sv.getDiem());
        // Chỉ put email nếu bảng CSDL thực sự có cột email (tránh lỗi khi ở DB_VERSION = 1)
        if (hasColumn(db, DbHelper.TABLE, DbHelper.COL_EMAIL)) {
            v.put(DbHelper.COL_EMAIL, sv.getEmail());
        }
        return v;
    }

    private boolean hasColumn(SQLiteDatabase db, String tableName, String columnName) {
        Cursor c = null;
        try {
            c = db.rawQuery("PRAGMA table_info(" + tableName + ")", null);
            int nameIndex = c.getColumnIndex("name");
            while (c.moveToNext()) {
                if (nameIndex != -1 && columnName.equals(c.getString(nameIndex))) {
                    return true;
                }
            }
        } catch (Exception e) {
            // ignore
        } finally {
            if (c != null) c.close();
        }
        return false;
    }

    private String cotSapXep(int kieu) {
        switch (kieu) {
            case SX_DIEM_GIAM: return DbHelper.COL_DIEM + " DESC";
            case SX_MA_SV:     return DbHelper.COL_MA_SV + " ASC";
            case SX_HO_TEN:
            default:           return DbHelper.COL_HO_TEN + " COLLATE NOCASE ASC";
        }
    }

    private List<SinhVien> docTatCa(Cursor c) {
        List<SinhVien> ds = new ArrayList<>();
        int iId = c.getColumnIndexOrThrow(DbHelper.COL_ID);
        int iMa = c.getColumnIndexOrThrow(DbHelper.COL_MA_SV);
        int iTen = c.getColumnIndexOrThrow(DbHelper.COL_HO_TEN);
        int iLop = c.getColumnIndexOrThrow(DbHelper.COL_LOP);
        int iDiem = c.getColumnIndexOrThrow(DbHelper.COL_DIEM);
        int iMail = c.getColumnIndex(DbHelper.COL_EMAIL);
        while (c.moveToNext()) {
            String email = (iMail != -1 && !c.isNull(iMail)) ? c.getString(iMail) : null;
            ds.add(new SinhVien(
                    c.getLong(iId),
                    c.getString(iMa),
                    c.getString(iTen),
                    c.getString(iLop),
                    c.getDouble(iDiem),
                    email));
        }
        return ds;
    }
}
