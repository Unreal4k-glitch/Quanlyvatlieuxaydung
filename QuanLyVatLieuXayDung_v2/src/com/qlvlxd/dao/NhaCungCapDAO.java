
package com.qlvlxd.dao;

import com.qlvlxd.database.DatabaseConnection;
import com.qlvlxd.model.NhaCungCap;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;

public class NhaCungCapDAO {

    // Lấy danh sách nhà cung cấp
    public ArrayList<NhaCungCap> getAllNhaCungCap()
            throws SQLException {

        ArrayList<NhaCungCap> danhSach = new ArrayList<>();

        String sql = "SELECT MaNCC, TenNCC, SoDienThoai, "
                   + "DiaChi, Email "
                   + "FROM NhaCungCap "
                   + "ORDER BY MaNCC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                NhaCungCap ncc = new NhaCungCap();

                ncc.setMaNCC(rs.getInt("MaNCC"));
                ncc.setTenNCC(rs.getString("TenNCC"));
                ncc.setSoDienThoai(rs.getString("SoDienThoai"));
                ncc.setDiaChi(rs.getString("DiaChi"));
                ncc.setEmail(rs.getString("Email"));

                danhSach.add(ncc);
            }
        }

        return danhSach;
    }

    // Tạo mã nhà cung cấp tiếp theo
    public int getMaNCCMoi() throws SQLException {

        String sql = "SELECT ISNULL(MAX(MaNCC), 0) + 1 "
                   + "FROM NhaCungCap";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }
        }

        return 1;
    }

    // Thêm nhà cung cấp
    public boolean themNhaCungCap(NhaCungCap ncc)
            throws SQLException {

        String sql = "INSERT INTO NhaCungCap "
                   + "(MaNCC, TenNCC, SoDienThoai, DiaChi, Email) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, ncc.getMaNCC());
            ps.setString(2, ncc.getTenNCC());
            ps.setString(3, ncc.getSoDienThoai());
            ps.setString(4, ncc.getDiaChi());
            ps.setString(5, ncc.getEmail());

            return ps.executeUpdate() > 0;
        }
    }

    // Sửa thông tin nhà cung cấp
    public boolean suaNhaCungCap(NhaCungCap ncc)
            throws SQLException {

        String sql = "UPDATE NhaCungCap "
                   + "SET TenNCC = ?, SoDienThoai = ?, "
                   + "DiaChi = ?, Email = ? "
                   + "WHERE MaNCC = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ncc.getTenNCC());
            ps.setString(2, ncc.getSoDienThoai());
            ps.setString(3, ncc.getDiaChi());
            ps.setString(4, ncc.getEmail());
            ps.setInt(5, ncc.getMaNCC());

            return ps.executeUpdate() > 0;
        }
    }

    // Xóa nhà cung cấp
    public boolean xoaNhaCungCap(int maNCC)
            throws SQLException {

        String sql = "DELETE FROM NhaCungCap "
                   + "WHERE MaNCC = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maNCC);

            return ps.executeUpdate() > 0;
        }
    }
}
