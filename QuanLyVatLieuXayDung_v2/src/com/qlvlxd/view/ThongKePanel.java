
package com.qlvlxd.view;

import com.qlvlxd.dao.ThongKeDAO;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.text.DecimalFormat;

public class ThongKePanel extends JPanel {

    private final ThongKeDAO thongKeDAO;

    private JLabel lblDoanhThu;
    private JLabel lblSoHoaDon;
    private JLabel lblSanPhamDaBan;

    public ThongKePanel() {
        thongKeDAO = new ThongKeDAO();

        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(245, 247, 250));
        setBorder(BorderFactory.createEmptyBorder(
                20, 20, 20, 20
        ));

        khoiTaoGiaoDien();
        loadThongKe();
    }

    private void khoiTaoGiaoDien() {

        // Tiêu đề
        JLabel lblTieuDe = new JLabel("THỐNG KÊ");
        lblTieuDe.setFont(
                new Font("Segoe UI", Font.BOLD, 24)
        );
        lblTieuDe.setForeground(
                new Color(35, 55, 80)
        );

        JPanel pnlTieuDe = new JPanel(
                new BorderLayout()
        );
        pnlTieuDe.setOpaque(false);
        pnlTieuDe.add(lblTieuDe, BorderLayout.WEST);

        JButton btnLamMoi = new JButton("Làm mới");
        btnLamMoi.setFont(
                new Font("Segoe UI", Font.BOLD, 13)
        );
        btnLamMoi.setBackground(
                new Color(52, 152, 219)
        );
        btnLamMoi.setForeground(Color.WHITE);
        btnLamMoi.setFocusPainted(false);
        btnLamMoi.addActionListener(
                e -> loadThongKe()
        );

        pnlTieuDe.add(btnLamMoi, BorderLayout.EAST);

        add(pnlTieuDe, BorderLayout.NORTH);

        // Khu vực các thẻ thống kê
        JPanel pnlThongKe = new JPanel(
                new GridLayout(1, 3, 20, 20)
        );
        pnlThongKe.setOpaque(false);

        lblDoanhThu = new JLabel("0 VNĐ");
        lblSoHoaDon = new JLabel("0");
        lblSanPhamDaBan = new JLabel("0");

        pnlThongKe.add(
                taoTheThongKe(
                        "TỔNG DOANH THU",
                        lblDoanhThu,
                        new Color(46, 204, 113)
                )
        );

        pnlThongKe.add(
                taoTheThongKe(
                        "SỐ HÓA ĐƠN",
                        lblSoHoaDon,
                        new Color(52, 152, 219)
                )
        );

        pnlThongKe.add(
                taoTheThongKe(
                        "SẢN PHẨM ĐÃ BÁN",
                        lblSanPhamDaBan,
                        new Color(243, 156, 18)
                )
        );

        JPanel pnlNoiDung = new JPanel(
                new BorderLayout()
        );
        pnlNoiDung.setOpaque(false);
        pnlNoiDung.add(
                pnlThongKe,
                BorderLayout.NORTH
        );

        add(pnlNoiDung, BorderLayout.CENTER);
    }

    private JPanel taoTheThongKe(
            String tieuDe,
            JLabel lblGiaTri,
            Color mau
    ) {
        JPanel pnlThe = new JPanel(
                new BorderLayout(10, 15)
        );

        pnlThe.setBackground(Color.WHITE);
        pnlThe.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(220, 225, 230)
                        ),
                        BorderFactory.createEmptyBorder(
                                20, 20, 20, 20
                        )
                )
        );

        JLabel lblTen = new JLabel(tieuDe);
        lblTen.setFont(
                new Font("Segoe UI", Font.BOLD, 14)
        );
        lblTen.setForeground(
                new Color(100, 110, 120)
        );

        lblGiaTri.setFont(
                new Font("Segoe UI", Font.BOLD, 25)
        );
        lblGiaTri.setForeground(mau);

        pnlThe.add(lblTen, BorderLayout.NORTH);
        pnlThe.add(lblGiaTri, BorderLayout.CENTER);

        return pnlThe;
    }

    private void loadThongKe() {
        try {
            BigDecimal doanhThu =
                    thongKeDAO.getTongDoanhThu();

            int soHoaDon =
                    thongKeDAO.getSoHoaDon();

            int sanPhamDaBan =
                    thongKeDAO.getTongSanPhamDaBan();

            DecimalFormat df =
                    new DecimalFormat("#,##0");

            lblDoanhThu.setText(
                    df.format(doanhThu) + " VNĐ"
            );

            lblSoHoaDon.setText(
                    df.format(soHoaDon)
            );

            lblSanPhamDaBan.setText(
                    df.format(sanPhamDaBan)
            );

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Không thể tải dữ liệu thống kê!\n"
                    + e.getMessage(),
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }
}
