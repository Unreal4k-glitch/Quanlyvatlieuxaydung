
package com.qlvlxd.view;

import com.qlvlxd.dao.HoaDonDAO;
import com.qlvlxd.model.HoaDon;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

public class HoaDonPanel extends JPanel {

    private JTable tblHoaDon;
    private DefaultTableModel modelHoaDon;

    private HoaDonDAO hoaDonDAO;

    public HoaDonPanel() {
        hoaDonDAO = new HoaDonDAO();

        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(245, 247, 250));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        khoiTaoGiaoDien();
        loadDanhSachHoaDon();
    }

    private void khoiTaoGiaoDien() {

        // Tiêu đề
        JLabel lblTieuDe = new JLabel("QUẢN LÝ HÓA ĐƠN");
        lblTieuDe.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTieuDe.setForeground(new Color(35, 55, 80));

        JPanel pnlTieuDe = new JPanel(new BorderLayout());
        pnlTieuDe.setOpaque(false);
        pnlTieuDe.add(lblTieuDe, BorderLayout.WEST);

        add(pnlTieuDe, BorderLayout.NORTH);

        // Bảng hóa đơn
        String[] columns = {
            "Mã hóa đơn",
            "Mã khách hàng",
            "Mã nhân viên",
            "Ngày lập",
            "Phương thức thanh toán",
            "Tổng tiền",
            "Giảm giá",
            "Thanh toán"
        };

        modelHoaDon = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblHoaDon = new JTable(modelHoaDon);
        tblHoaDon.setRowHeight(30);
        tblHoaDon.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tblHoaDon.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 13));
        tblHoaDon.getTableHeader().setBackground(
                new Color(230, 235, 242));

        JScrollPane scrollPane = new JScrollPane(tblHoaDon);
        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        new Color(220, 225, 230)));

        add(scrollPane, BorderLayout.CENTER);

        // Nút làm mới
        
        // Các nút thao tác
        JButton btnLapHoaDon = new JButton("Lập hóa đơn");
JButton btnLamMoi = new JButton("Làm mới danh sách");
JButton btnXemChiTiet = new JButton("Xem chi tiết");

        btnLapHoaDon.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnLapHoaDon.setBackground(new Color(46, 204, 113));
        btnLapHoaDon.setForeground(Color.WHITE);
        btnLapHoaDon.setFocusPainted(false);

        btnLamMoi.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnLamMoi.setBackground(new Color(52, 152, 219));
        btnLamMoi.setForeground(Color.WHITE);
        btnLamMoi.setFocusPainted(false);

        btnLamMoi.addActionListener(e -> loadDanhSachHoaDon());
        btnXemChiTiet.addActionListener(e -> {
    int selectedRow = tblHoaDon.getSelectedRow();

    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(
                this,
                "Vui lòng chọn hóa đơn cần xem chi tiết!",
                "Thông báo",
                JOptionPane.WARNING_MESSAGE
        );
        return;
    }

    // Chuyển dòng được chọn về chỉ số dòng trong model
    int modelRow = tblHoaDon.convertRowIndexToModel(selectedRow);

    int maHoaDon = Integer.parseInt(
            modelHoaDon.getValueAt(modelRow, 0).toString()
    );

    ChiTietHoaDonDialog dialog = new ChiTietHoaDonDialog(
            SwingUtilities.getWindowAncestor(this),
            maHoaDon
    );

    dialog.setVisible(true);
});
        btnXemChiTiet.addActionListener(e -> {
    int selectedRow = tblHoaDon.getSelectedRow();

    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(
                this,
                "Vui lòng chọn hóa đơn cần xem chi tiết!",
                "Thông báo",
                JOptionPane.WARNING_MESSAGE
        );
        return;
    }

    // Chuyển dòng được chọn về chỉ số dòng trong model
    int modelRow = tblHoaDon.convertRowIndexToModel(selectedRow);

    int maHoaDon = Integer.parseInt(
            modelHoaDon.getValueAt(modelRow, 0).toString()
    );

    ChiTietHoaDonDialog dialog = new ChiTietHoaDonDialog(
            SwingUtilities.getWindowAncestor(this),
            maHoaDon
    );

    dialog.setVisible(true);
});

btnLapHoaDon.addActionListener(e -> {
    LapHoaDonDialog dialog = new LapHoaDonDialog(
            SwingUtilities.getWindowAncestor(this)
    );

    dialog.setVisible(true);

    // Tải lại danh sách sau khi đóng cửa sổ lập hóa đơn
    loadDanhSachHoaDon();
});

        JPanel pnlNut = new JPanel(
                new FlowLayout(FlowLayout.RIGHT));
        pnlNut.setOpaque(false);

        pnlNut.add(btnLapHoaDon);
pnlNut.add(btnXemChiTiet);
pnlNut.add(btnLamMoi);

        add(pnlNut, BorderLayout.SOUTH);

    }

    private void loadDanhSachHoaDon() {

        modelHoaDon.setRowCount(0);

        try {
            ArrayList<HoaDon> danhSach =
                    hoaDonDAO.getAllHoaDon();

            SimpleDateFormat sdf =
                    new SimpleDateFormat("dd/MM/yyyy HH:mm");

            DecimalFormat df =
                    new DecimalFormat("#,##0");

            for (HoaDon hd : danhSach) {

                String ngayLap = "";

                if (hd.getNgayLap() != null) {
                    ngayLap = sdf.format(hd.getNgayLap());
                }

                modelHoaDon.addRow(new Object[]{
                    hd.getMaHoaDon(),
                    hd.getMaKhachHang(),
                    hd.getMaNhanVien(),
                    ngayLap,
                    hd.getPhuongThucThanhToan(),
                    hd.getTongTien() == null
                            ? "0"
                            : df.format(hd.getTongTien()),
                    hd.getGiamGia() == null
                            ? "0"
                            : df.format(hd.getGiamGia()),
                    hd.getThanhToan() == null
                            ? "0"
                            : df.format(hd.getThanhToan())
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Không thể tải danh sách hóa đơn!\n"
                    + e.getMessage(),
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }
}
