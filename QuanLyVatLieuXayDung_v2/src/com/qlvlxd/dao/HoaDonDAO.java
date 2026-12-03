
package com.qlvlxd.dao;

import com.qlvlxd.database.DatabaseConnection;
import com.qlvlxd.model.HoaDon;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.math.BigDecimal;
import java.util.ArrayList;
import com.qlvlxd.model.ChiTietHoaDon;
import java.util.List;

public class HoaDonDAO {

    // Lấy mã hóa đơn mới
    public int getMaHoaDonMoi() throws SQLException {

        String sql = "SELECT ISNULL(MAX(MaHoaDon), 0) + 1 FROM HoaDon";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }
        }

        return 1;
    }

    // Lấy danh sách hóa đơn
    public ArrayList<HoaDon> getAllHoaDon() throws SQLException {

        ArrayList<HoaDon> danhSach = new ArrayList<>();

        String sql = "SELECT MaHoaDon, MaKhachHang, MaNhanVien, "
                + "NgayLap, PhuongThucThanhToan, TongTien, GiamGia, ThanhToan "
                + "FROM HoaDon ORDER BY MaHoaDon DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                HoaDon hd = new HoaDon();

                hd.setMaHoaDon(rs.getInt("MaHoaDon"));
                hd.setMaKhachHang(rs.getInt("MaKhachHang"));
                hd.setMaNhanVien(rs.getInt("MaNhanVien"));

                Timestamp ngayLap = rs.getTimestamp("NgayLap");
                hd.setNgayLap(ngayLap);

                hd.setPhuongThucThanhToan(
                        rs.getString("PhuongThucThanhToan"));

                hd.setTongTien(rs.getBigDecimal("TongTien"));
                hd.setGiamGia(rs.getBigDecimal("GiamGia"));
                hd.setThanhToan(rs.getBigDecimal("ThanhToan"));

                danhSach.add(hd);
            }
        }

        return danhSach;
    }

    // Thêm hóa đơn
    public void themHoaDon(HoaDon hd) throws SQLException {

        String sql = "INSERT INTO HoaDon "
                + "(MaHoaDon, MaKhachHang, MaNhanVien, NgayLap, "
                + "PhuongThucThanhToan, TongTien, GiamGia, ThanhToan) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, hd.getMaHoaDon());
            ps.setInt(2, hd.getMaKhachHang());
            ps.setInt(3, hd.getMaNhanVien());
            ps.setTimestamp(4, hd.getNgayLap());
            ps.setString(5, hd.getPhuongThucThanhToan());

            ps.setBigDecimal(6, hd.getTongTien());
            ps.setBigDecimal(7, hd.getGiamGia());
            ps.setBigDecimal(8, hd.getThanhToan());

            ps.executeUpdate();
        }
    }
    
    // Lưu hóa đơn và chi tiết hóa đơn
    public boolean luuHoaDon(
            HoaDon hd,
            List<ChiTietHoaDon> danhSachChiTiet)
            throws SQLException {

        String sqlMaHD =
                "SELECT ISNULL(MAX(MaHoaDon), 0) + 1 "
                + "FROM HoaDon WITH (UPDLOCK, HOLDLOCK)";

        String sqlMaCT =
                "SELECT ISNULL(MAX(MaChiTietHD), 0) + 1 "
                + "FROM ChiTietHoaDon WITH (UPDLOCK, HOLDLOCK)";

        String sqlHoaDon =
                "INSERT INTO HoaDon "
                + "(MaHoaDon, MaKhachHang, MaNhanVien, NgayLap, "
                + "PhuongThucThanhToan, TongTien, GiamGia, ThanhToan) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        String sqlChiTiet =
                "INSERT INTO ChiTietHoaDon "
                + "(MaChiTietHD, MaHoaDon, MaSanPham, "
                + "SoLuong, DonGiaBan, ThanhTien) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection()) {

            boolean autoCommitCu = conn.getAutoCommit();

            try {
                conn.setAutoCommit(false);

                // 1. Lấy mã hóa đơn mới
                int maHoaDonMoi;

                try (PreparedStatement ps =
                             conn.prepareStatement(sqlMaHD);
                     ResultSet rs = ps.executeQuery()) {

                    rs.next();
                    maHoaDonMoi = rs.getInt(1);
                }

                hd.setMaHoaDon(maHoaDonMoi);

                // 2. Lưu thông tin hóa đơn
                try (PreparedStatement ps =
                             conn.prepareStatement(sqlHoaDon)) {

                    ps.setInt(1, hd.getMaHoaDon());
                    ps.setInt(2, hd.getMaKhachHang());
                    ps.setInt(3, hd.getMaNhanVien());
                    ps.setTimestamp(4, hd.getNgayLap());
                    ps.setString(
                            5,
                            hd.getPhuongThucThanhToan()
                    );
                    ps.setBigDecimal(6, hd.getTongTien());
                    ps.setBigDecimal(7, hd.getGiamGia());
                    ps.setBigDecimal(8, hd.getThanhToan());

                    ps.executeUpdate();
                }

                // 3. Lấy mã chi tiết hóa đơn mới
                int maChiTietMoi;

                try (PreparedStatement ps =
                             conn.prepareStatement(sqlMaCT);
                     ResultSet rs = ps.executeQuery()) {

                    rs.next();
                    maChiTietMoi = rs.getInt(1);
                }

                // 4. Lưu từng sản phẩm trong hóa đơn
                try (PreparedStatement ps =
                             conn.prepareStatement(sqlChiTiet)) {

                    for (ChiTietHoaDon ct : danhSachChiTiet) {

                        ct.setMaChiTietHD(maChiTietMoi++);
                        ct.setMaHoaDon(maHoaDonMoi);

                        ps.setInt(1, ct.getMaChiTietHD());
                        ps.setInt(2, ct.getMaHoaDon());
                        ps.setInt(3, ct.getMaSanPham());
                        ps.setInt(4, ct.getSoLuong());
                        ps.setBigDecimal(5, ct.getDonGiaBan());
                        ps.setBigDecimal(6, ct.getThanhTien());

                        ps.executeUpdate();
                    }
                }

                // 5. Xác nhận lưu thành công
                conn.commit();

                return true;

            } catch (SQLException e) {

                // Có lỗi thì hủy toàn bộ hóa đơn
                conn.rollback();

                throw e;

            } finally {
                conn.setAutoCommit(autoCommitCu);
            }
        }
    }

}
