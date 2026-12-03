
package com.qlvlxd.view;

import com.qlvlxd.dao.KhachHangDAO;
import com.qlvlxd.model.KhachHang;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class KhachHangPanel extends JPanel {

    private JTextField txtMaKhachHang;
    private JTextField txtTenKhachHang;
    private JTextField txtSoDienThoai;
    private JTextField txtDiaChi;

    private JTable tblKhachHang;
    private DefaultTableModel tableModel;

    private JButton btnThem;
    private JButton btnSua;
    private JButton btnXoa;
    private JButton btnLamMoi;

    private KhachHangDAO khachHangDAO;

    public KhachHangPanel() {

        khachHangDAO = new KhachHangDAO();

        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(245, 247, 250));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        taoGiaoDien();
        taiDanhSachKhachHang();
    }

    private void taoGiaoDien() {

        // Tiêu đề
        JLabel lblTieuDe = new JLabel("QUẢN LÝ KHÁCH HÀNG");
        lblTieuDe.setFont(new Font("Arial", Font.BOLD, 24));
        lblTieuDe.setForeground(new Color(40, 60, 90));

        JPanel pnlTieuDe = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlTieuDe.setOpaque(false);
        pnlTieuDe.add(lblTieuDe);

        // Phần nhập thông tin
        JPanel pnlThongTin = new JPanel(new GridBagLayout());
        pnlThongTin.setBackground(Color.WHITE);
        pnlThongTin.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(210, 215, 225)),
                "Thông tin khách hàng"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtMaKhachHang = new JTextField(15);
        txtMaKhachHang.setEditable(false);

        txtTenKhachHang = new JTextField(20);
        txtSoDienThoai = new JTextField(20);
        txtDiaChi = new JTextField(20);

        themTruongThongTin(pnlThongTin, gbc, 0, 0,
                "Mã khách hàng:", txtMaKhachHang);
        themTruongThongTin(pnlThongTin, gbc, 1, 0,
                "Tên khách hàng:", txtTenKhachHang);
        themTruongThongTin(pnlThongTin, gbc, 0, 1,
                "Số điện thoại:", txtSoDienThoai);
        themTruongThongTin(pnlThongTin, gbc, 1, 1,
                "Địa chỉ:", txtDiaChi);

        // Các nút chức năng
        btnThem = new JButton("Thêm");
        btnSua = new JButton("Sửa");
        btnXoa = new JButton("Xóa");
        btnLamMoi = new JButton("Làm mới");

        JPanel pnlNut = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 10));
        pnlNut.setOpaque(false);

        pnlNut.add(btnThem);
        pnlNut.add(btnSua);
        pnlNut.add(btnXoa);
        pnlNut.add(btnLamMoi);

        JPanel pnlTren = new JPanel(new BorderLayout(10, 10));
        pnlTren.setOpaque(false);
        pnlTren.add(pnlTieuDe, BorderLayout.NORTH);
        pnlTren.add(pnlThongTin, BorderLayout.CENTER);
        pnlTren.add(pnlNut, BorderLayout.SOUTH);

        // Bảng danh sách khách hàng
        String[] columns = {
            "Mã khách hàng",
            "Tên khách hàng",
            "Số điện thoại",
            "Địa chỉ"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblKhachHang = new JTable(tableModel);
        tblKhachHang.setRowHeight(30);
        tblKhachHang.setFont(new Font("Arial", Font.PLAIN, 14));
        tblKhachHang.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 14));
        tblKhachHang.getTableHeader().setBackground(
                new Color(225, 232, 242));

        JScrollPane scrollPane = new JScrollPane(tblKhachHang);
        scrollPane.setBorder(BorderFactory.createTitledBorder(
                "Danh sách khách hàng"));

        add(pnlTren, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Sự kiện chọn khách hàng trên bảng
        tblKhachHang.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                hienThongTinKhachHang();
            }
        });

        // Sự kiện nút
        btnThem.addActionListener(e -> themKhachHang());
        btnSua.addActionListener(e -> suaKhachHang());
        btnXoa.addActionListener(e -> xoaKhachHang());
        btnLamMoi.addActionListener(e -> lamMoi());
    }

    private void themTruongThongTin(
            JPanel panel,
            GridBagConstraints gbc,
            int cot,
            int hang,
            String ten,
            JTextField textField) {

        gbc.gridx = cot * 2;
        gbc.gridy = hang;
        gbc.weightx = 0;

        JLabel label = new JLabel(ten);
        label.setFont(new Font("Arial", Font.BOLD, 13));
        panel.add(label, gbc);

        gbc.gridx = cot * 2 + 1;
        gbc.weightx = 1;

        panel.add(textField, gbc);
    }

    private void taiDanhSachKhachHang() {

        tableModel.setRowCount(0);

        try {
            List<KhachHang> danhSach =
                    khachHangDAO.layDanhSachKhachHang();

            for (KhachHang kh : danhSach) {
                tableModel.addRow(new Object[]{
                    kh.getMaKhachHang(),
                    kh.getTenKhachHang(),
                    kh.getSoDienThoai(),
                    kh.getDiaChi()
                });
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Lỗi tải danh sách khách hàng:\n" + ex.getMessage());
        }
    }

    private void hienThongTinKhachHang() {

        int selectedRow = tblKhachHang.getSelectedRow();

        if (selectedRow == -1) {
            return;
        }

        int row = tblKhachHang.convertRowIndexToModel(selectedRow);

        txtMaKhachHang.setText(
                tableModel.getValueAt(row, 0).toString());

        txtTenKhachHang.setText(
                tableModel.getValueAt(row, 1).toString());

        txtSoDienThoai.setText(
                tableModel.getValueAt(row, 2) == null ? ""
                : tableModel.getValueAt(row, 2).toString());

        txtDiaChi.setText(
                tableModel.getValueAt(row, 3) == null ? ""
                : tableModel.getValueAt(row, 3).toString());
    }

    private void lamMoi() {

        txtMaKhachHang.setText("");
        txtTenKhachHang.setText("");
        txtSoDienThoai.setText("");
        txtDiaChi.setText("");

        tblKhachHang.clearSelection();
    }

    private void themKhachHang() {

        String ten = txtTenKhachHang.getText().trim();
        String sdt = txtSoDienThoai.getText().trim();
        String diaChi = txtDiaChi.getText().trim();

        if (ten.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng nhập tên khách hàng.");
            txtTenKhachHang.requestFocus();
            return;
        }

        KhachHang kh = new KhachHang(0, ten, sdt, diaChi);

        try {
            khachHangDAO.themKhachHang(kh);

            JOptionPane.showMessageDialog(this,
                    "Thêm khách hàng thành công!");

            taiDanhSachKhachHang();
            lamMoi();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Lỗi thêm khách hàng:\n" + ex.getMessage());
        }
    }

    private void suaKhachHang() {

        if (txtMaKhachHang.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng chọn khách hàng cần sửa trong bảng.");
            return;
        }

        String ten = txtTenKhachHang.getText().trim();
        String sdt = txtSoDienThoai.getText().trim();
        String diaChi = txtDiaChi.getText().trim();

        if (ten.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng nhập tên khách hàng.");
            return;
        }

        int ma = Integer.parseInt(txtMaKhachHang.getText());

        KhachHang kh = new KhachHang(ma, ten, sdt, diaChi);

        try {
            khachHangDAO.suaKhachHang(kh);

            JOptionPane.showMessageDialog(this,
                    "Cập nhật khách hàng thành công!");

            taiDanhSachKhachHang();
            lamMoi();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Lỗi sửa khách hàng:\n" + ex.getMessage());
        }
    }

    private void xoaKhachHang() {

        if (txtMaKhachHang.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng chọn khách hàng cần xóa trong bảng.");
            return;
        }

        int ma = Integer.parseInt(txtMaKhachHang.getText());
        String ten = txtTenKhachHang.getText();

        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc muốn xóa khách hàng:\n" + ten + "?",
                "Xác nhận xóa",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            khachHangDAO.xoaKhachHang(ma);

            JOptionPane.showMessageDialog(this,
                    "Xóa khách hàng thành công!");

            taiDanhSachKhachHang();
            lamMoi();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Lỗi xóa khách hàng:\n" + ex.getMessage());
        }
    }
}
