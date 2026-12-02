
package com.qlvlxd.dao;

import com.qlvlxd.database.DatabaseConnection;
import com.qlvlxd.model.ChiTietHoaDon;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ChiTietHoaDonDAO {

    // Lấy mã chi tiết hóa đơn tiếp theo
    public int getMaChiTietHDMoi() throws SQLException {
        String sql = "SELECT ISNULL(MAX(MaChiTietHD), 0) + 1 "
                   + "FROM ChiTietHoaDon";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }
        }

        return 1;
    }

    // Thêm một sản phẩm vào chi tiết hóa đơn
    public boolean themChiTietHoaDon(ChiTietHoaDon ct) {
        String sql = "INSERT INTO ChiTietHoaDon "
                   + "(MaChiTietHD, MaHoaDon, MaSanPham, "
                   + "SoLuong, DonGiaBan, ThanhTien) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, ct.getMaChiTietHD());
            ps.setInt(2, ct.getMaHoaDon());
            ps.setInt(3, ct.getMaSanPham());
            ps.setInt(4, ct.getSoLuong());
            ps.setBigDecimal(5, ct.getDonGiaBan());
            ps.setBigDecimal(6, ct.getThanhTien());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Lấy danh sách sản phẩm thuộc một hóa đơn
    public List<Object[]> layChiTietTheoMaHoaDon(int maHoaDon)
            throws SQLException {

        List<Object[]> danhSach = new ArrayList<>();

        String sql = "SELECT ct.MaSanPham, sp.TenSanPham, "
                   + "sp.DonViTinh, ct.SoLuong, "
                   + "ct.DonGiaBan, ct.ThanhTien "
                   + "FROM ChiTietHoaDon ct "
                   + "INNER JOIN SanPham sp "
                   + "ON ct.MaSanPham = sp.MaSanPham "
                   + "WHERE ct.MaHoaDon = ? "
                   + "ORDER BY ct.MaChiTietHD";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maHoaDon);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Object[] row = {
                        rs.getInt("MaSanPham"),
                        rs.getString("TenSanPham"),
                        rs.getString("DonViTinh"),
                        rs.getInt("SoLuong"),
                        rs.getBigDecimal("DonGiaBan"),
                        rs.getBigDecimal("ThanhTien")
                    };

                    danhSach.add(row);
                }
            }
        }

        return danhSach;
    }

}
