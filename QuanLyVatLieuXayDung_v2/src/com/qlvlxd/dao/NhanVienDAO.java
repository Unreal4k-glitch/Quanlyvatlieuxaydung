
package com.qlvlxd.dao;

import com.qlvlxd.database.DatabaseConnection;
import com.qlvlxd.model.NhanVien;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class NhanVienDAO {

    // Lấy toàn bộ danh sách nhân viên
    public ArrayList<NhanVien> getAllNhanVien()
            throws SQLException {

        ArrayList<NhanVien> danhSach = new ArrayList<>();

        String sql = "SELECT MaNhanVien, HoTen, SoDienThoai, "
                + "DiaChi, NgaySinh, ChucVu "
                + "FROM NhanVien ORDER BY MaNhanVien";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                NhanVien nv = new NhanVien(
                        rs.getInt("MaNhanVien"),
                        rs.getString("HoTen"),
                        rs.getString("SoDienThoai"),
                        rs.getString("DiaChi"),
                        rs.getDate("NgaySinh"),
                        rs.getString("ChucVu")
                );

                danhSach.add(nv);
            }
        }

        return danhSach;
    }

    // Lấy mã nhân viên mới
    public int getMaNhanVienMoi() throws SQLException {

        String sql = "SELECT ISNULL(MAX(MaNhanVien), 0) + 1 "
                + "FROM NhanVien";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }
        }

        return 1;
    }

    // Thêm nhân viên
    public boolean themNhanVien(NhanVien nv)
            throws SQLException {

        String sql = "INSERT INTO NhanVien "
                + "(MaNhanVien, HoTen, SoDienThoai, DiaChi, "
                + "NgaySinh, ChucVu) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, nv.getMaNhanVien());
            ps.setString(2, nv.getHoTen());
            ps.setString(3, nv.getSoDienThoai());
            ps.setString(4, nv.getDiaChi());
            ps.setDate(5, nv.getNgaySinh());
            ps.setString(6, nv.getChucVu());

            return ps.executeUpdate() > 0;
        }
    }

    // Sửa thông tin nhân viên
    public boolean suaNhanVien(NhanVien nv)
            throws SQLException {

        String sql = "UPDATE NhanVien SET "
                + "HoTen = ?, SoDienThoai = ?, "
                + "DiaChi = ?, NgaySinh = ?, ChucVu = ? "
                + "WHERE MaNhanVien = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nv.getHoTen());
            ps.setString(2, nv.getSoDienThoai());
            ps.setString(3, nv.getDiaChi());
            ps.setDate(4, nv.getNgaySinh());
            ps.setString(5, nv.getChucVu());
            ps.setInt(6, nv.getMaNhanVien());

            return ps.executeUpdate() > 0;
        }
    }

    // Xóa nhân viên
    public boolean xoaNhanVien(int maNhanVien)
            throws SQLException {

        String sql = "DELETE FROM NhanVien "
                + "WHERE MaNhanVien = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maNhanVien);

            return ps.executeUpdate() > 0;
        }
    }
}
