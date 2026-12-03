
package com.qlvlxd.view;

import com.qlvlxd.dao.NhanVienDAO;
import com.qlvlxd.model.NhanVien;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.sql.Date;
import java.sql.SQLException;
import java.util.ArrayList;

public class NhanVienPanel extends JPanel {

    private JTextField txtMaNhanVien;
    private JTextField txtHoTen;
    private JTextField txtSoDienThoai;
    private JTextField txtDiaChi;
    private JTextField txtNgaySinh;

    private JComboBox<String> cboChucVu;

    private JTable tblNhanVien;
    private DefaultTableModel model;

    private JButton btnThem;
    private JButton btnSua;
    private JButton btnXoa;
    private JButton btnLamMoi;

    private NhanVienDAO nhanVienDAO;

    public NhanVienPanel() {

        nhanVienDAO = new NhanVienDAO();

        setLayout(new BorderLayout());

        khoiTaoGiaoDien();

        taiDanhSachNhanVien();

        lamMoiForm();
    }
    
    // ================= KHỞI TẠO GIAO DIỆN =================

    private void khoiTaoGiaoDien() {

        JPanel pnlMain = new JPanel(new BorderLayout(15, 15));

        pnlMain.setBackground(new Color(245, 247, 250));

        pnlMain.setBorder(BorderFactory.createEmptyBorder(
                20, 20, 20, 20));

        // Tiêu đề
        JLabel lblTieuDe = new JLabel(
                "QUẢN LÝ NHÂN VIÊN",
                SwingConstants.CENTER);

        lblTieuDe.setFont(new Font("Arial", Font.BOLD, 24));
        lblTieuDe.setForeground(new Color(35, 70, 120));

        pnlMain.add(lblTieuDe, BorderLayout.NORTH);

        // Khu vực nội dung
        JPanel pnlContent = new JPanel(new BorderLayout(15, 0));
        pnlContent.setOpaque(false);

        // Form nhập thông tin nhân viên
JPanel pnlFormNhanVien = taoFormNhanVien();

JScrollPane scrollForm = new JScrollPane(pnlFormNhanVien);

scrollForm.setPreferredSize(new Dimension(390, 650));

scrollForm.setVerticalScrollBarPolicy(
        JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
);

scrollForm.setHorizontalScrollBarPolicy(
        JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
);

scrollForm.setBorder(null);

pnlContent.add(scrollForm, BorderLayout.WEST);

// Bảng danh sách nhân viên
pnlContent.add(taoBangNhanVien(), BorderLayout.CENTER);

        pnlMain.add(pnlContent, BorderLayout.CENTER);

        add(pnlMain, BorderLayout.CENTER);
    }

    // ================= FORM NHÂN VIÊN =================

    private JPanel taoFormNhanVien() {

        JPanel pnlForm = new JPanel(new GridBagLayout());

        pnlForm.setBackground(Color.WHITE);

        pnlForm.setPreferredSize(new Dimension(350, 700));

        pnlForm.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(220, 225, 230)),
                BorderFactory.createEmptyBorder(
                        20, 20, 20, 20)));

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblThongTin = new JLabel("Thông tin nhân viên");

        lblThongTin.setFont(
                new Font("Arial", Font.BOLD, 18));

        lblThongTin.setForeground(
                new Color(35, 70, 120));

        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 15, 0);

        pnlForm.add(lblThongTin, gbc);

        // Các ô nhập thông tin
        txtMaNhanVien = taoTextField();
        txtHoTen = taoTextField();
        txtSoDienThoai = taoTextField();
        txtDiaChi = taoTextField();
        txtNgaySinh = taoTextField();

        txtMaNhanVien.setEditable(false);
        txtMaNhanVien.setBackground(
                new Color(240, 243, 247));

        cboChucVu = new JComboBox<>(new String[]{
            "Nhân Viên",
            "Quản Lý",
            "Phó Giám Đốc",
            "Giám Đốc"
        });

        cboChucVu.setFont(
                new Font("Arial", Font.PLAIN, 14));

        // Thêm từng trường
        themTruong(pnlForm, gbc, 1,
                "Mã nhân viên:", txtMaNhanVien);

        themTruong(pnlForm, gbc, 2,
                "Họ tên:", txtHoTen);

        themTruong(pnlForm, gbc, 3,
                "Số điện thoại:", txtSoDienThoai);

        themTruong(pnlForm, gbc, 4,
                "Địa chỉ:", txtDiaChi);

        themTruong(pnlForm, gbc, 5,
                "Ngày sinh (yyyy-MM-dd):", txtNgaySinh);

        themTruong(pnlForm, gbc, 6,
                "Chức vụ:", cboChucVu);

        // Các nút chức năng
        JPanel pnlButton = new JPanel(
                new GridLayout(2, 2, 10, 10));

        pnlButton.setOpaque(false);

        btnThem = taoButton("Thêm", new Color(46, 125, 50));
        btnThem.addActionListener(e -> themNhanVien());
        btnSua = taoButton("Sửa", new Color(25, 118, 210));
        btnSua.addActionListener(e -> suaNhanVien());
        btnXoa = taoButton("Xóa", new Color(198, 40, 40));
        btnXoa.addActionListener(e -> xoaNhanVien());
        btnLamMoi = taoButton("Làm mới", new Color(96, 125, 139));
        btnLamMoi.addActionListener(e -> {
    lamMoiForm();
});

        pnlButton.add(btnThem);
        pnlButton.add(btnSua);
        pnlButton.add(btnXoa);
        pnlButton.add(btnLamMoi);

        gbc.gridx = 0;
        gbc.gridy = 13;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 0, 0, 0);

        pnlForm.add(pnlButton, gbc);

        // Đẩy form lên phía trên
        gbc.gridy = 14;
        gbc.weighty = 1;
        gbc.fill = GridBagConstraints.VERTICAL;

        pnlForm.add(Box.createVerticalGlue(), gbc);

        return pnlForm;
    }

    // ================= BẢNG DANH SÁCH NHÂN VIÊN =================

    private JPanel taoBangNhanVien() {

        JPanel pnlBang = new JPanel(new BorderLayout());

        pnlBang.setBackground(Color.WHITE);

        pnlBang.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(220, 225, 230)),
                BorderFactory.createEmptyBorder(
                        15, 15, 15, 15)));

        JLabel lblDanhSach = new JLabel(
                "Danh sách nhân viên");

        lblDanhSach.setFont(
                new Font("Arial", Font.BOLD, 18));

        lblDanhSach.setForeground(
                new Color(35, 70, 120));

        lblDanhSach.setBorder(
                BorderFactory.createEmptyBorder(
                        0, 0, 15, 0));

        pnlBang.add(lblDanhSach, BorderLayout.NORTH);

        String[] columns = {
            "Mã NV",
            "Họ tên",
            "Số điện thoại",
            "Địa chỉ",
            "Ngày sinh",
            "Chức vụ"
        };

        model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblNhanVien = new JTable(model);
        tblNhanVien.getSelectionModel().addListSelectionListener(e -> {

    if (!e.getValueIsAdjusting()) {

        int selectedRow = tblNhanVien.getSelectedRow();

        if (selectedRow >= 0) {

            txtMaNhanVien.setText(
                    model.getValueAt(selectedRow, 0).toString()
            );

            txtHoTen.setText(
                    model.getValueAt(selectedRow, 1).toString()
            );

            txtSoDienThoai.setText(
                    model.getValueAt(selectedRow, 2).toString()
            );

            txtDiaChi.setText(
                    model.getValueAt(selectedRow, 3).toString()
            );

            txtNgaySinh.setText(
                    model.getValueAt(selectedRow, 4).toString()
            );

            cboChucVu.setSelectedItem(
                    model.getValueAt(selectedRow, 5).toString()
            );
        }
    }
});

        tblNhanVien.setRowHeight(30);

        tblNhanVien.setFont(
                new Font("Arial", Font.PLAIN, 13));

        tblNhanVien.setSelectionBackground(
                new Color(200, 220, 245));

        tblNhanVien.setSelectionForeground(Color.BLACK);

        tblNhanVien.setAutoResizeMode(
                JTable.AUTO_RESIZE_ALL_COLUMNS);

        JTableHeader header = tblNhanVien.getTableHeader();

        header.setFont(
                new Font("Arial", Font.BOLD, 13));

        header.setBackground(
                new Color(35, 70, 120));

        header.setForeground(Color.WHITE);

        JScrollPane scrollPane =
                new JScrollPane(tblNhanVien);

        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        new Color(220, 225, 230)));

        pnlBang.add(scrollPane, BorderLayout.CENTER);

        return pnlBang;
    }

    // ================= HÀM TẠO Ô NHẬP =================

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

    // ================= HÀM TẠO NÚT =================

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

    // ================= THÊM TRƯỜNG VÀO FORM =================

    private void themTruong(
            JPanel panel,
            GridBagConstraints gbc,
            int row,
            String label,
            JComponent component) {

        JLabel lbl = new JLabel(label);

        lbl.setFont(new Font("Arial", Font.PLAIN, 13));

        gbc.gridx = 0;
        gbc.gridy = row * 2 - 1;
        gbc.gridwidth = 2;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.insets = new Insets(8, 0, 3, 0);

        panel.add(lbl, gbc);

        gbc.gridy = row * 2;
        gbc.insets = new Insets(0, 0, 8, 0);

        panel.add(component, gbc);

        gbc.insets = new Insets(8, 0, 8, 0);
    }
// Hiển thị danh sách nhân viên từ database
private void taiDanhSachNhanVien() {
    model.setRowCount(0);

    try {
        ArrayList<NhanVien> danhSach = nhanVienDAO.getAllNhanVien();

        for (NhanVien nv : danhSach) {
            model.addRow(new Object[]{
                nv.getMaNhanVien(),
                nv.getHoTen(),
                nv.getSoDienThoai(),
                nv.getDiaChi(),
                nv.getNgaySinh(),
                nv.getChucVu()
            });
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(
                this,
                "Lỗi tải danh sách nhân viên: " + e.getMessage(),
                "Lỗi",
                JOptionPane.ERROR_MESSAGE
        );
    }
}

// Làm mới form nhập thông tin
private void lamMoiForm() {
    try {
        int maMoi = nhanVienDAO.getMaNhanVienMoi();

        txtMaNhanVien.setText(String.valueOf(maMoi));
        txtHoTen.setText("");
        txtSoDienThoai.setText("");
        txtDiaChi.setText("");
        txtNgaySinh.setText("");

        cboChucVu.setSelectedIndex(0);

        tblNhanVien.clearSelection();

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(
                this,
                "Lỗi lấy mã nhân viên mới: " + e.getMessage(),
                "Lỗi",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
// ================= THÊM NHÂN VIÊN =================

private void themNhanVien() {

    try {
        // Kiểm tra thông tin bắt buộc
        if (txtHoTen.getText().trim().isEmpty()
                || txtSoDienThoai.getText().trim().isEmpty()
                || txtDiaChi.getText().trim().isEmpty()
                || txtNgaySinh.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Vui lòng nhập đầy đủ thông tin nhân viên!"
            );

            return;
        }

        // Tạo đối tượng nhân viên
        NhanVien nv = new NhanVien();

        nv.setMaNhanVien(
                Integer.parseInt(txtMaNhanVien.getText().trim())
        );

        nv.setHoTen(txtHoTen.getText().trim());

        nv.setSoDienThoai(
                txtSoDienThoai.getText().trim()
        );

        nv.setDiaChi(txtDiaChi.getText().trim());

        // Ngày sinh nhập theo định dạng yyyy-MM-dd
        nv.setNgaySinh(
                Date.valueOf(txtNgaySinh.getText().trim())
        );

        nv.setChucVu(
                cboChucVu.getSelectedItem().toString()
        );

        // Lưu nhân viên vào database
        nhanVienDAO.themNhanVien(nv);

        JOptionPane.showMessageDialog(
                this,
                "Thêm nhân viên thành công!"
        );

        // Tải lại bảng và làm mới form
        taiDanhSachNhanVien();
        lamMoiForm();

    } catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(
                this,
                "Mã nhân viên không hợp lệ!"
        );

    } catch (IllegalArgumentException e) {

        JOptionPane.showMessageDialog(
                this,
                "Ngày sinh không hợp lệ. Hãy nhập theo dạng yyyy-MM-dd\n"
                + "Ví dụ: 2006-05-26"
        );

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(
                this,
                "Lỗi thêm nhân viên: " + e.getMessage(),
                "Lỗi",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
// ================= SỬA NHÂN VIÊN =================

private void suaNhanVien() {

    try {
        // Phải chọn nhân viên từ bảng trước
        if (tblNhanVien.getSelectedRow() == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Vui lòng chọn nhân viên cần sửa!"
            );

            return;
        }

        // Kiểm tra thông tin bắt buộc
        if (txtHoTen.getText().trim().isEmpty()
                || txtSoDienThoai.getText().trim().isEmpty()
                || txtDiaChi.getText().trim().isEmpty()
                || txtNgaySinh.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Vui lòng nhập đầy đủ thông tin nhân viên!"
            );

            return;
        }

        NhanVien nv = new NhanVien();

        nv.setMaNhanVien(
                Integer.parseInt(txtMaNhanVien.getText().trim())
        );

        nv.setHoTen(txtHoTen.getText().trim());

        nv.setSoDienThoai(
                txtSoDienThoai.getText().trim()
        );

        nv.setDiaChi(txtDiaChi.getText().trim());

        nv.setNgaySinh(
                Date.valueOf(txtNgaySinh.getText().trim())
        );

        nv.setChucVu(
                cboChucVu.getSelectedItem().toString()
        );

        // Cập nhật database
        nhanVienDAO.suaNhanVien(nv);

        JOptionPane.showMessageDialog(
                this,
                "Cập nhật nhân viên thành công!"
        );

        taiDanhSachNhanVien();
        lamMoiForm();

    } catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(
                this,
                "Mã nhân viên không hợp lệ!"
        );

    } catch (IllegalArgumentException e) {

        JOptionPane.showMessageDialog(
                this,
                "Ngày sinh không hợp lệ. Hãy nhập theo dạng yyyy-MM-dd\n"
                + "Ví dụ: 2006-05-26"
        );

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(
                this,
                "Lỗi sửa nhân viên: " + e.getMessage(),
                "Lỗi",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
// ================= XÓA NHÂN VIÊN =================

private void xoaNhanVien() {

    // Kiểm tra đã chọn nhân viên chưa
    int selectedRow = tblNhanVien.getSelectedRow();

    if (selectedRow == -1) {

        JOptionPane.showMessageDialog(
                this,
                "Vui lòng chọn nhân viên cần xóa!"
        );

        return;
    }

    // Lấy mã nhân viên được chọn
    int maNhanVien = Integer.parseInt(
            model.getValueAt(selectedRow, 0).toString()
    );

    // Hỏi xác nhận trước khi xóa
    int confirm = JOptionPane.showConfirmDialog(
            this,
            "Bạn có chắc chắn muốn xóa nhân viên mã "
                    + maNhanVien + " không?",
            "Xác nhận xóa",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
    );

    if (confirm != JOptionPane.YES_OPTION) {
        return;
    }

    try {

        nhanVienDAO.xoaNhanVien(maNhanVien);

        JOptionPane.showMessageDialog(
                this,
                "Xóa nhân viên thành công!"
        );

        taiDanhSachNhanVien();
        lamMoiForm();

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(
                this,
                "Lỗi xóa nhân viên: " + e.getMessage(),
                "Lỗi",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
}
