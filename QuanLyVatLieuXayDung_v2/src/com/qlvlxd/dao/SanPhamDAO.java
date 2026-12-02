
package com.qlvlxd.dao;

import com.qlvlxd.database.DatabaseConnection;
import com.qlvlxd.model.SanPham;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SanPhamDAO {

    public List<SanPham> layDanhSachSanPham() {

        List<SanPham> danhSach = new ArrayList<>();

        String sql = "SELECT MaSanPham, TenSanPham, DanhMuc, "
                   + "DonViTinh, GiaBan, MoTa, HinhAnh "
                   + "FROM SanPham "
                   + "ORDER BY MaSanPham";

        try (Connection connection = DatabaseConnection.getConnection()) {

            if (connection == null) {
                return danhSach;
            }

            try (PreparedStatement statement =
                         connection.prepareStatement(sql);
                 ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {

                    SanPham sanPham = new SanPham(
                            resultSet.getInt("MaSanPham"),
                            resultSet.getString("TenSanPham"),
                            resultSet.getString("DanhMuc"),
                            resultSet.getString("DonViTinh"),
                            resultSet.getBigDecimal("GiaBan"),
                            resultSet.getString("MoTa"),
                            resultSet.getString("HinhAnh")
                    );

                    danhSach.add(sanPham);
                }
            }

        } catch (SQLException e) {
            System.out.println("Loi lay danh sach san pham:");
            e.printStackTrace();
        }

        return danhSach;
    }
    
public boolean themSanPham(SanPham sp) {
    String sql = "INSERT INTO SanPham "
            + "(MaSanPham, TenSanPham, DanhMuc, DonViTinh, "
            + "GiaBan, MoTa, HinhAnh) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?)";

    String sqlMa = "SELECT ISNULL(MAX(MaSanPham), 0) + 1 "
            + "FROM SanPham";

    try (Connection conn = DatabaseConnection.getConnection()) {

        int maSanPhamMoi = 1;

        try (PreparedStatement psMa = conn.prepareStatement(sqlMa);
             ResultSet rs = psMa.executeQuery()) {

            if (rs.next()) {
                maSanPhamMoi = rs.getInt(1);
            }
        }

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maSanPhamMoi);
            ps.setString(2, sp.getTenSanPham());
            ps.setString(3, sp.getDanhMuc());
            ps.setString(4, sp.getDonViTinh());
            ps.setBigDecimal(5, sp.getGiaBan());
            ps.setString(6, sp.getMoTa());
            ps.setString(7, sp.getHinhAnh());

            int ketQua = ps.executeUpdate();

            return ketQua > 0;
        }

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}

public boolean suaSanPham(SanPham sp) {

    String sql = "UPDATE SanPham SET "
            + "TenSanPham = ?, "
            + "DanhMuc = ?, "
            + "DonViTinh = ?, "
            + "GiaBan = ?, "
            + "MoTa = ?, "
            + "HinhAnh = ? "
            + "WHERE MaSanPham = ?";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, sp.getTenSanPham());
        ps.setString(2, sp.getDanhMuc());
        ps.setString(3, sp.getDonViTinh());
        ps.setBigDecimal(4, sp.getGiaBan());
        ps.setString(5, sp.getMoTa());
        ps.setString(6, sp.getHinhAnh());
        ps.setInt(7, sp.getMaSanPham());

        int ketQua = ps.executeUpdate();

        return ketQua > 0;

    } catch (SQLException e) {

        System.out.println("Loi sua san pham:");
        e.printStackTrace();

        return false;
    }
}

public boolean xoaSanPham(int maSanPham) {

    String sql = "DELETE FROM SanPham "
            + "WHERE MaSanPham = ?";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, maSanPham);

        int ketQua = ps.executeUpdate();

        return ketQua > 0;

    } catch (SQLException e) {

        System.out.println("Loi xoa san pham:");
        e.printStackTrace();

        return false;
    }
}

}
