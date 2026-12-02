
package com.qlvlxd.view;

import com.qlvlxd.dao.ChiTietHoaDonDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.DecimalFormat;
import java.util.List;

public class ChiTietHoaDonDialog extends JDialog {

    private final ChiTietHoaDonDAO chiTietDAO;
    private final int maHoaDon;

    private JTable tblChiTiet;
    private DefaultTableModel modelChiTiet;

    public ChiTietHoaDonDialog(Window parent, int maHoaDon) {
        super(parent, "Chi tiết hóa đơn", ModalityType.APPLICATION_MODAL);

        this.maHoaDon = maHoaDon;
        this.chiTietDAO = new ChiTietHoaDonDAO();

        setSize(850, 450);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(10, 10));

        khoiTaoGiaoDien();
        loadChiTietHoaDon();
    }

    private void khoiTaoGiaoDien() {
        JLabel lblTieuDe = new JLabel(
                "CHI TIẾT HÓA ĐƠN: " + maHoaDon
        );

        lblTieuDe.setFont(
                new Font("Segoe UI", Font.BOLD, 22)
        );
        lblTieuDe.setForeground(new Color(35, 55, 80));

        JPanel pnlTieuDe = new JPanel(
                new FlowLayout(FlowLayout.LEFT)
        );
        pnlTieuDe.add(lblTieuDe);

        add(pnlTieuDe, BorderLayout.NORTH);

        String[] columns = {
            "Mã sản phẩm",
            "Tên sản phẩm",
            "Đơn vị tính",
            "Số lượng",
            "Đơn giá",
            "Thành tiền"
        };

        modelChiTiet = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblChiTiet = new JTable(modelChiTiet);
        tblChiTiet.setRowHeight(30);
        tblChiTiet.setFont(
                new Font("Segoe UI", Font.PLAIN, 13)
        );
        tblChiTiet.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 13)
        );

        add(new JScrollPane(tblChiTiet), BorderLayout.CENTER);

        JButton btnDong = new JButton("Đóng");
        btnDong.addActionListener(e -> dispose());

        JPanel pnlNut = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );
        pnlNut.add(btnDong);

        add(pnlNut, BorderLayout.SOUTH);
    }

    private void loadChiTietHoaDon() {
        modelChiTiet.setRowCount(0);

        try {
            List<Object[]> danhSach =
                    chiTietDAO.layChiTietTheoMaHoaDon(maHoaDon);

            DecimalFormat df = new DecimalFormat("#,##0");

            for (Object[] row : danhSach) {
                modelChiTiet.addRow(new Object[]{
                    row[0],
                    row[1],
                    row[2],
                    row[3],
                    row[4] == null ? "0" : df.format(row[4]),
                    row[5] == null ? "0" : df.format(row[5])
                });
            }

            if (danhSach.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Hóa đơn này chưa có sản phẩm!",
                        "Thông báo",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Không thể tải chi tiết hóa đơn!\n"
                    + e.getMessage(),
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE
            );
            e.printStackTrace();
        }
    }
}
