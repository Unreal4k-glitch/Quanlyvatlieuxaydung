
package com.qlvlxd.dao;

import com.qlvlxd.database.DatabaseConnection;
import com.qlvlxd.model.KhachHang;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class KhachHangDAO {

    // Lấy danh sách khách hàng
    public List<KhachHang> layDanhSachKhachHang() throws SQLException {

        List<KhachHang> danhSach = new ArrayList<>();

        String sql = "SELECT MaKhachHang, TenKhachHang, "
                   + "SoDienThoai, DiaChi "
                   + "FROM KhachHang "
                   + "ORDER BY MaKhachHang";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                KhachHang kh = new KhachHang(
                    rs.getInt("MaKhachHang"),
                    rs.getString("TenKhachHang"),
                    rs.getString("SoDienThoai"),
                    rs.getString("DiaChi")
                );

                danhSach.add(kh);
            }
        }

        return danhSach;
    }

    // Thêm khách hàng
    public void themKhachHang(KhachHang kh) throws SQLException {

        String sql = "INSERT INTO KhachHang "
                   + "(MaKhachHang, TenKhachHang, SoDienThoai, DiaChi) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection()) {

            // Tạo mã khách hàng tiếp theo
            String sqlMa = "SELECT ISNULL(MAX(MaKhachHang), 0) + 1 "
                         + "FROM KhachHang";

            int maMoi;

            try (PreparedStatement psMa = conn.prepareStatement(sqlMa);
                 ResultSet rs = psMa.executeQuery()) {

                rs.next();
                maMoi = rs.getInt(1);
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, maMoi);
                ps.setString(2, kh.getTenKhachHang());
                ps.setString(3, kh.getSoDienThoai());
                ps.setString(4, kh.getDiaChi());

                ps.executeUpdate();
            }
        }
    }

    // Sửa khách hàng
    public void suaKhachHang(KhachHang kh) throws SQLException {

        String sql = "UPDATE KhachHang SET "
                   + "TenKhachHang = ?, "
                   + "SoDienThoai = ?, "
                   + "DiaChi = ? "
                   + "WHERE MaKhachHang = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kh.getTenKhachHang());
            ps.setString(2, kh.getSoDienThoai());
            ps.setString(3, kh.getDiaChi());
            ps.setInt(4, kh.getMaKhachHang());

            ps.executeUpdate();
        }
    }

    // Xóa khách hàng
    public void xoaKhachHang(int maKhachHang) throws SQLException {

        String sql = "DELETE FROM KhachHang "
                   + "WHERE MaKhachHang = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maKhachHang);
            ps.executeUpdate();
        }
    }
}
