
package com.qlvlxd.dao;

import com.qlvlxd.database.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.math.BigDecimal;

public class ThongKeDAO {

    // Lấy tổng doanh thu từ các hóa đơn
    public BigDecimal getTongDoanhThu() throws SQLException {
        String sql = "SELECT ISNULL(SUM(ThanhToan), 0) "
                   + "FROM HoaDon";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getBigDecimal(1);
            }
        }

        return BigDecimal.ZERO;
    }

    // Lấy tổng số hóa đơn
    public int getSoHoaDon() throws SQLException {
        String sql = "SELECT COUNT(*) FROM HoaDon";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }
        }

        return 0;
    }

    // Lấy tổng số lượng sản phẩm đã bán
    public int getTongSanPhamDaBan() throws SQLException {
        String sql = "SELECT ISNULL(SUM(SoLuong), 0) "
                   + "FROM ChiTietHoaDon";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }
        }

        return 0;
    }
}
