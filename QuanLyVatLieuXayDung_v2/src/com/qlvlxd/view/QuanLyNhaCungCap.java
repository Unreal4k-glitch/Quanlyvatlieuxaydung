
package com.qlvlxd.view;

import com.qlvlxd.dao.NhaCungCapDAO;
import com.qlvlxd.model.NhaCungCap;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.sql.SQLException;
import java.util.ArrayList;

public class QuanLyNhaCungCap extends JPanel {

    private JTextField txtMaNCC;
    private JTextField txtTenNCC;
    private JTextField txtSoDienThoai;
    private JTextField txtDiaChi;
    private JTextField txtEmail;

    private JTable tblNhaCungCap;
    private DefaultTableModel model;

    private JButton btnThem;
    private JButton btnSua;
    private JButton btnXoa;
    private JButton btnLamMoi;

    private NhaCungCapDAO nhaCungCapDAO;

    public QuanLyNhaCungCap() {

        nhaCungCapDAO = new NhaCungCapDAO();

setLayout(new BorderLayout());

khoiTaoGiaoDien();

        taiDanhSachNhaCungCap();
        lamMoiForm();
    }

    private void khoiTaoGiaoDien() {

        JPanel pnlMain = new JPanel(new BorderLayout(15, 15));
        pnlMain.setBackground(new Color(245, 247, 250));
        pnlMain.setBorder(BorderFactory.createEmptyBorder(
                20, 20, 20, 20));

        // Tiêu đề
        JLabel lblTieuDe = new JLabel(
                "QUẢN LÝ NHÀ CUNG CẤP",
                SwingConstants.CENTER);

        lblTieuDe.setFont(new Font("Arial", Font.BOLD, 24));
        lblTieuDe.setForeground(new Color(35, 70, 120));

        pnlMain.add(lblTieuDe, BorderLayout.NORTH);

        // Nội dung chính
        JPanel pnlContent = new JPanel(new BorderLayout(15, 0));
        pnlContent.setOpaque(false);

        // Form nhập thông tin
        JPanel pnlForm = taoFormNhaCungCap();

        // Bảng danh sách
        JPanel pnlDanhSach = taoBangNhaCungCap();

        pnlContent.add(pnlForm, BorderLayout.WEST);
        pnlContent.add(pnlDanhSach, BorderLayout.CENTER);

        pnlMain.add(pnlContent, BorderLayout.CENTER);

        add(pnlMain, BorderLayout.CENTER);
    }

    private JPanel taoFormNhaCungCap() {

        JPanel pnlForm = new JPanel(new GridBagLayout());

        pnlForm.setBackground(Color.WHITE);
        pnlForm.setPreferredSize(new Dimension(360, 0));

        pnlForm.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(220, 225, 230)),
                BorderFactory.createEmptyBorder(
                        20, 20, 20, 20)));

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(8, 0, 8, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        JLabel lblThongTin = new JLabel("Thông tin nhà cung cấp");

        lblThongTin.setFont(
                new Font("Arial", Font.BOLD, 18));

        lblThongTin.setForeground(
                new Color(35, 70, 120));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;

        pnlForm.add(lblThongTin, gbc);

        gbc.gridwidth = 1;

        txtMaNCC = taoTextField();
        txtTenNCC = taoTextField();
        txtSoDienThoai = taoTextField();
        txtDiaChi = taoTextField();
        txtEmail = taoTextField();

        txtMaNCC.setEditable(false);
        txtMaNCC.setBackground(new Color(240, 243, 247));

        themTruong(pnlForm, gbc, 1,
                "Mã nhà cung cấp:", txtMaNCC);

        themTruong(pnlForm, gbc, 2,
                "Tên nhà cung cấp:", txtTenNCC);

        themTruong(pnlForm, gbc, 3,
                "Số điện thoại:", txtSoDienThoai);

        themTruong(pnlForm, gbc, 4,
                "Địa chỉ:", txtDiaChi);

        themTruong(pnlForm, gbc, 5,
                "Email:", txtEmail);

        // Các nút chức năng
        JPanel pnlButton = new JPanel(
                new GridLayout(2, 2, 10, 10));

        pnlButton.setOpaque(false);

        btnThem = taoButton("Thêm",
                new Color(46, 125, 50));

        btnSua = taoButton("Sửa",
                new Color(25, 118, 210));

        btnXoa = taoButton("Xóa",
                new Color(198, 40, 40));

        btnLamMoi = taoButton("Làm mới",
                new Color(96, 125, 139));

        pnlButton.add(btnThem);
        pnlButton.add(btnSua);
        pnlButton.add(btnXoa);
        pnlButton.add(btnLamMoi);

        gbc.gridx = 0;
        gbc.gridy = 11;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 0, 0, 0);

        pnlForm.add(pnlButton, gbc);
        // Đẩy nội dung form lên phía trên
gbc.gridy = 12;
gbc.weighty = 1;
gbc.fill = GridBagConstraints.VERTICAL;

pnlForm.add(Box.createVerticalGlue(), gbc);

        // Sự kiện các nút
        btnThem.addActionListener(e -> themNhaCungCap());

        btnSua.addActionListener(e -> suaNhaCungCap());

        btnXoa.addActionListener(e -> xoaNhaCungCap());

        btnLamMoi.addActionListener(e -> lamMoiForm());

        return pnlForm;
    }

    private JPanel taoBangNhaCungCap() {

        JPanel pnlBang = new JPanel(new BorderLayout());

        pnlBang.setBackground(Color.WHITE);

        pnlBang.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(220, 225, 230)),
                BorderFactory.createEmptyBorder(
                        15, 15, 15, 15)));

        JLabel lblDanhSach = new JLabel(
                "Danh sách nhà cung cấp");

        lblDanhSach.setFont(
                new Font("Arial", Font.BOLD, 18));

        lblDanhSach.setForeground(
                new Color(35, 70, 120));

        lblDanhSach.setBorder(
                BorderFactory.createEmptyBorder(
                        0, 0, 15, 0));

        pnlBang.add(lblDanhSach, BorderLayout.NORTH);

        String[] columns = {
            "Mã NCC",
            "Tên nhà cung cấp",
            "Số điện thoại",
            "Địa chỉ",
            "Email"
        };

        model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblNhaCungCap = new JTable(model);

        tblNhaCungCap.setRowHeight(30);

        tblNhaCungCap.setFont(
                new Font("Arial", Font.PLAIN, 13));

        tblNhaCungCap.setSelectionBackground(
                new Color(200, 220, 245));

        tblNhaCungCap.setSelectionForeground(Color.BLACK);

        tblNhaCungCap.setAutoResizeMode(
        JTable.AUTO_RESIZE_ALL_COLUMNS);

        JTableHeader header =
                tblNhaCungCap.getTableHeader();

        header.setFont(
                new Font("Arial", Font.BOLD, 13));

        header.setBackground(
                new Color(35, 70, 120));

        header.setForeground(Color.WHITE);

        tblNhaCungCap.getColumnModel()
                .getColumn(0).setPreferredWidth(60);

        tblNhaCungCap.getColumnModel()
                .getColumn(1).setPreferredWidth(250);

        tblNhaCungCap.getColumnModel()
                .getColumn(2).setPreferredWidth(120);

        tblNhaCungCap.getColumnModel()
                .getColumn(3).setPreferredWidth(150);

        tblNhaCungCap.getColumnModel()
                .getColumn(4).setPreferredWidth(180);

        JScrollPane scrollPane =
                new JScrollPane(tblNhaCungCap);

        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        new Color(220, 225, 230)));

        pnlBang.add(scrollPane, BorderLayout.CENTER);

        // Chọn dòng để sửa hoặc xóa
        tblNhaCungCap.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()) {
                        hienThiThongTinNhaCungCap();
                    }
                });

        return pnlBang;
    }

    private JTextField taoTextField() {

        JTextField txt = new JTextField();

        txt.setFont(new Font("Arial", Font.PLAIN, 14));

        txt.setPreferredSize(new Dimension(200, 32));

        txt.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(200, 205, 215)),
                BorderFactory.createEmptyBorder(
                        5, 8, 5, 8)));

        return txt;
    }

    private JButton taoButton(String text, Color color) {

        JButton btn = new JButton(text);

        btn.setFont(new Font("Arial", Font.BOLD, 13));

        btn.setForeground(Color.WHITE);

        btn.setBackground(color);

        btn.setFocusPainted(false);

        btn.setBorderPainted(false);

        btn.setPreferredSize(new Dimension(120, 38));

        btn.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        return btn;
    }

    private void themTruong(
        JPanel panel,
        GridBagConstraints gbc,
        int row,
        String label,
        JTextField textField) {

    JLabel lbl = new JLabel(label);

    lbl.setFont(new Font("Arial", Font.PLAIN, 13));

    gbc.gridx = 0;
    gbc.gridwidth = 2;
    gbc.weightx = 1;
    gbc.fill = GridBagConstraints.HORIZONTAL;

    // Hàng dành cho nhãn
    gbc.gridy = row * 2 - 1;
    gbc.insets = new Insets(8, 0, 3, 0);

    panel.add(lbl, gbc);

    // Hàng dành riêng cho ô nhập
    gbc.gridy = row * 2;
    gbc.insets = new Insets(0, 0, 8, 0);

    panel.add(textField, gbc);

    gbc.insets = new Insets(8, 0, 8, 0);
}

    // Hiển thị danh sách nhà cung cấp
    private void taiDanhSachNhaCungCap() {

        model.setRowCount(0);

        try {

            ArrayList<NhaCungCap> danhSach =
                    nhaCungCapDAO.getAllNhaCungCap();

            for (NhaCungCap ncc : danhSach) {

                model.addRow(new Object[]{
                    ncc.getMaNCC(),
                    ncc.getTenNCC(),
                    ncc.getSoDienThoai(),
                    ncc.getDiaChi(),
                    ncc.getEmail()
                });
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Lỗi tải danh sách nhà cung cấp:\n"
                    + ex.getMessage(),
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // Hiển thị thông tin khi chọn dòng
    private void hienThiThongTinNhaCungCap() {

        int row = tblNhaCungCap.getSelectedRow();

        if (row >= 0) {

            txtMaNCC.setText(
                    model.getValueAt(row, 0).toString());

            txtTenNCC.setText(
                    model.getValueAt(row, 1).toString());

            txtSoDienThoai.setText(
                    model.getValueAt(row, 2) == null
                    ? ""
                    : model.getValueAt(row, 2).toString());

            txtDiaChi.setText(
                    model.getValueAt(row, 3) == null
                    ? ""
                    : model.getValueAt(row, 3).toString());

            txtEmail.setText(
                    model.getValueAt(row, 4) == null
                    ? ""
                    : model.getValueAt(row, 4).toString());
        }
    }

    // Thêm nhà cung cấp
    private void themNhaCungCap() {

        if (txtTenNCC.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Vui lòng nhập tên nhà cung cấp!");

            txtTenNCC.requestFocus();

            return;
        }

        try {

            int maNCC = nhaCungCapDAO.getMaNCCMoi();

            NhaCungCap ncc = new NhaCungCap(
                    maNCC,
                    txtTenNCC.getText().trim(),
                    txtSoDienThoai.getText().trim(),
                    txtDiaChi.getText().trim(),
                    txtEmail.getText().trim()
            );

            if (nhaCungCapDAO.themNhaCungCap(ncc)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Thêm nhà cung cấp thành công!");

                taiDanhSachNhaCungCap();

                lamMoiForm();
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Lỗi thêm nhà cung cấp:\n"
                    + ex.getMessage(),
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // Sửa nhà cung cấp
    private void suaNhaCungCap() {

        if (txtMaNCC.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Vui lòng chọn nhà cung cấp cần sửa!");

            return;
        }

        if (txtTenNCC.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Vui lòng nhập tên nhà cung cấp!");

            return;
        }

        try {

            int maNCC = Integer.parseInt(
                    txtMaNCC.getText().trim());

            NhaCungCap ncc = new NhaCungCap(
                    maNCC,
                    txtTenNCC.getText().trim(),
                    txtSoDienThoai.getText().trim(),
                    txtDiaChi.getText().trim(),
                    txtEmail.getText().trim()
            );

            if (nhaCungCapDAO.suaNhaCungCap(ncc)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Cập nhật nhà cung cấp thành công!");

                taiDanhSachNhaCungCap();

                lamMoiForm();
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Lỗi sửa nhà cung cấp:\n"
                    + ex.getMessage(),
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // Xóa nhà cung cấp
    private void xoaNhaCungCap() {

        if (txtMaNCC.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Vui lòng chọn nhà cung cấp cần xóa!");

            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Bạn có chắc muốn xóa nhà cung cấp này?",
                "Xác nhận xóa",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            int maNCC = Integer.parseInt(
                    txtMaNCC.getText().trim());

            if (nhaCungCapDAO.xoaNhaCungCap(maNCC)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Xóa nhà cung cấp thành công!");

                taiDanhSachNhaCungCap();

                lamMoiForm();
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Không thể xóa nhà cung cấp.\n"
                    + "Có thể nhà cung cấp đang được sử dụng "
                    + "trong phiếu nhập.\n\n"
                    + ex.getMessage(),
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // Làm mới form
    private void lamMoiForm() {

        tblNhaCungCap.clearSelection();

        txtMaNCC.setText("");

        txtTenNCC.setText("");

        txtSoDienThoai.setText("");

        txtDiaChi.setText("");

        txtEmail.setText("");

        try {

            txtMaNCC.setText(
                    String.valueOf(
                            nhaCungCapDAO.getMaNCCMoi()));

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Lỗi lấy mã nhà cung cấp:\n"
                    + ex.getMessage(),
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
        }

        txtTenNCC.requestFocus();
    }
}
