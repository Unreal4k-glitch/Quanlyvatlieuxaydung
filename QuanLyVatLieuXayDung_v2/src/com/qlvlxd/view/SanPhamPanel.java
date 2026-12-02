
package com.qlvlxd.view;

import com.qlvlxd.dao.SanPhamDAO;
import com.qlvlxd.model.SanPham;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.List;

public class SanPhamPanel extends JPanel {

    private JTable tblSanPham;
    private DefaultTableModel tableModel;

    private JButton btnThem;
    private JButton btnSua;
    private JButton btnXoa;

    public SanPhamPanel() {

        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(245, 247, 250));

        setBorder(BorderFactory.createEmptyBorder(
                20, 20, 20, 20));

        taoGiaoDien();
        taiDanhSachSanPham();
    }

    private void taoGiaoDien() {

        // ================= TIÊU ĐỀ =================

        JLabel lblTieuDe = new JLabel(
                "QUẢN LÝ SẢN PHẨM");

        lblTieuDe.setFont(
                new Font("Segoe UI", Font.BOLD, 24));

        lblTieuDe.setForeground(
                new Color(25, 55, 95));

        add(lblTieuDe, BorderLayout.NORTH);

        // ================= BẢNG SẢN PHẨM =================

        String[] columns = {
            "Ảnh",
            "Mã SP",
            "Tên sản phẩm",
            "Danh mục",
            "Đơn vị",
            "Giá bán"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(
                    int row, int column) {

                return false;
            }
        };

        tblSanPham = new JTable(tableModel);

        tblSanPham.setRowHeight(75);

        tblSanPham.setFont(
                new Font("Segoe UI", Font.PLAIN, 14));

        tblSanPham.setSelectionBackground(
                new Color(220, 235, 250));

        tblSanPham.setSelectionForeground(Color.BLACK);

        tblSanPham.setShowGrid(false);

        tblSanPham.setIntercellSpacing(
                new Dimension(0, 0));

        // Tiêu đề bảng

        tblSanPham.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 14));

        tblSanPham.getTableHeader().setBackground(
                new Color(30, 75, 125));

        tblSanPham.getTableHeader().setForeground(
                Color.WHITE);

        tblSanPham.getTableHeader().setPreferredSize(
                new Dimension(0, 40));

        // Renderer hiển thị ảnh

        DefaultTableCellRenderer imageRenderer =
                new DefaultTableCellRenderer() {

            @Override
            protected void setValue(Object value) {

                setText("");

                if (value instanceof ImageIcon) {
                    setIcon((ImageIcon) value);
                } else {
                    setIcon(null);
                }

                setHorizontalAlignment(
                        JLabel.CENTER);

                setVerticalAlignment(
                        JLabel.CENTER);
            }
        };

        tblSanPham.getColumnModel()
                .getColumn(0)
                .setCellRenderer(imageRenderer);

        // Điều chỉnh độ rộng cột

        tblSanPham.getColumnModel()
                .getColumn(0)
                .setPreferredWidth(90);

        tblSanPham.getColumnModel()
                .getColumn(1)
                .setPreferredWidth(70);

        tblSanPham.getColumnModel()
                .getColumn(2)
                .setPreferredWidth(250);

        tblSanPham.getColumnModel()
                .getColumn(3)
                .setPreferredWidth(150);

        tblSanPham.getColumnModel()
                .getColumn(4)
                .setPreferredWidth(100);

        tblSanPham.getColumnModel()
                .getColumn(5)
                .setPreferredWidth(130);

        // Đưa bảng vào thanh cuộn

        JScrollPane scrollPane =
                new JScrollPane(tblSanPham);

        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        new Color(220, 225, 230)));

        // ================= THANH CHỨC NĂNG =================

        JPanel panelChucNang = new JPanel(
                new FlowLayout(
                        FlowLayout.LEFT, 12, 10));

        panelChucNang.setBackground(
                new Color(245, 247, 250));

        // Nút thêm

        btnThem = new JButton(
                "+ Thêm sản phẩm");

        btnThem.addActionListener(e -> themSanPham());

        // Nút sửa

        btnSua = new JButton(
                "Sửa sản phẩm");
        btnSua.addActionListener(e -> suaSanPham());

        // Nút xóa

        btnXoa = new JButton(
                "Xóa sản phẩm");
        btnXoa.addActionListener(e -> xoaSanPham());

        // Font chung

        Font buttonFont =
                new Font("Segoe UI", Font.BOLD, 14);

        btnThem.setFont(buttonFont);
        btnSua.setFont(buttonFont);
        btnXoa.setFont(buttonFont);

        // Màu chữ

        btnThem.setForeground(Color.WHITE);
        btnSua.setForeground(Color.WHITE);
        btnXoa.setForeground(Color.WHITE);

        // Màu nền

        btnThem.setBackground(
                new Color(22, 163, 74));

        btnSua.setBackground(
                new Color(37, 99, 235));

        btnXoa.setBackground(
                new Color(220, 38, 38));

        // Tắt viền focus

        btnThem.setFocusPainted(false);
        btnSua.setFocusPainted(false);
        btnXoa.setFocusPainted(false);

        // Tắt viền nút

        btnThem.setBorderPainted(false);
        btnSua.setBorderPainted(false);
        btnXoa.setBorderPainted(false);

        // Con trỏ chuột

        btnThem.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        btnSua.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        btnXoa.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        // Kích thước nút

        btnThem.setPreferredSize(
                new Dimension(165, 40));

        btnSua.setPreferredSize(
                new Dimension(165, 40));

        btnXoa.setPreferredSize(
                new Dimension(165, 40));

        // Thêm nút vào panel chức năng

        panelChucNang.add(btnThem);
        panelChucNang.add(btnSua);
        panelChucNang.add(btnXoa);

        // ================= PANEL DANH SÁCH =================

        JPanel panelDanhSach =
                new JPanel(new BorderLayout(0, 10));

        panelDanhSach.setBackground(
                new Color(245, 247, 250));

        panelDanhSach.add(
                panelChucNang,
                BorderLayout.NORTH);

        panelDanhSach.add(
                scrollPane,
                BorderLayout.CENTER);

        add(panelDanhSach, BorderLayout.CENTER);
    }

    // ================= THÊM SẢN PHẨM =================

    private void themSanPham() {

        SanPhamFormDialog dialog =
                new SanPhamFormDialog(
                        (Frame) SwingUtilities
                                .getWindowAncestor(this));

        dialog.setVisible(true);

        // Người dùng nhấn Hủy thì dừng
        if (!dialog.isXacNhan()) {
            return;
        }

        String duongDanAnh = null;

        try {

            // Nếu người dùng có chọn ảnh
            if (dialog.getFileHinhAnh() != null) {

                File thuMucAnh = new File("images");

                if (!thuMucAnh.exists()) {
                    thuMucAnh.mkdirs();
                }

                File fileNguon = dialog.getFileHinhAnh();

                String tenGoc = fileNguon.getName();

                String duoiFile = ".jpg";

                int viTriCham = tenGoc.lastIndexOf(".");

                if (viTriCham >= 0) {
                    duoiFile = tenGoc.substring(viTriCham);
                }

                String tenFile =
                        "SP_" + System.currentTimeMillis()
                        + duoiFile;

                File fileDich =
                        new File(thuMucAnh, tenFile);

                Files.copy(
                        fileNguon.toPath(),
                        fileDich.toPath(),
                        StandardCopyOption.REPLACE_EXISTING
                );

                duongDanAnh = "images/" + tenFile;
            }

            // Tạo đối tượng sản phẩm mới
            SanPham sanPhamMoi = new SanPham(
                    0,
                    dialog.getTenSanPham(),
                    dialog.getDanhMuc(),
                    dialog.getDonViTinh(),
                    dialog.getGiaBan(),
                    dialog.getMoTa(),
                    duongDanAnh
            );

            // Gọi DAO để lưu vào database
            SanPhamDAO dao = new SanPhamDAO();

            boolean ketQua =
                    dao.themSanPham(sanPhamMoi);

            if (ketQua) {

                JOptionPane.showMessageDialog(
                        this,
                        "Thêm sản phẩm thành công!"
                );

                // Tải lại bảng
                taiDanhSachSanPham();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Thêm sản phẩm thất bại!\n"
                        + "Vui lòng kiểm tra database."
                );
            }

        } catch (Exception ex) {

            ex.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Có lỗi khi thêm sản phẩm:\n"
                    + ex.getMessage()
            );
        }
    }

    // ================= TẢI DANH SÁCH SẢN PHẨM =================

    private void taiDanhSachSanPham() {

        tableModel.setRowCount(0);

        SanPhamDAO dao = new SanPhamDAO();

        List<SanPham> danhSach =
                dao.layDanhSachSanPham();

        for (SanPham sp : danhSach) {

            ImageIcon anh =
                    taoAnhSanPham(sp.getHinhAnh());

            Object[] row = {
                anh,
                sp.getMaSanPham(),
                sp.getTenSanPham(),
                sp.getDanhMuc(),
                sp.getDonViTinh(),
                sp.getGiaBan()
            };

            tableModel.addRow(row);
        }
    }

    // ================= TẠO ẢNH SẢN PHẨM =================

    private ImageIcon taoAnhSanPham(
            String duongDan) {

        if (duongDan == null
                || duongDan.trim().isEmpty()) {

            return new ImageIcon(
                    new BufferedImage(
                            60, 60,
                            BufferedImage.TYPE_INT_RGB));
        }

        File file = new File(duongDan);

        if (!file.exists()) {

            System.out.println(
                    "Khong tim thay anh: "
                    + duongDan);

            return new ImageIcon(
                    new BufferedImage(
                            60, 60,
                            BufferedImage.TYPE_INT_RGB));
        }

        ImageIcon icon =
                new ImageIcon(duongDan);

        Image image =
                icon.getImage().getScaledInstance(
                        60, 60,
                        Image.SCALE_SMOOTH);

        return new ImageIcon(image);
    }
    
private void suaSanPham() {

    // Kiểm tra người dùng đã chọn sản phẩm chưa
    int dongChon = tblSanPham.getSelectedRow();

    if (dongChon == -1) {
        JOptionPane.showMessageDialog(
                this,
                "Vui lòng chọn sản phẩm cần sửa!"
        );
        return;
    }

    // Chuyển dòng được chọn về dòng trong model
    dongChon = tblSanPham.convertRowIndexToModel(dongChon);

    // Lấy mã sản phẩm
    int maSanPham = (int) tableModel.getValueAt(
            dongChon, 1
    );

    // Tìm sản phẩm đầy đủ từ database
    SanPhamDAO dao = new SanPhamDAO();

    List<SanPham> danhSach = dao.layDanhSachSanPham();

    SanPham sanPhamChon = null;

    for (SanPham sp : danhSach) {
        if (sp.getMaSanPham() == maSanPham) {
            sanPhamChon = sp;
            break;
        }
    }

    if (sanPhamChon == null) {
        JOptionPane.showMessageDialog(
                this,
                "Không tìm thấy sản phẩm trong database!"
        );
        return;
    }

    // Mở form sửa với thông tin hiện tại
    SanPhamFormDialog dialog =
            new SanPhamFormDialog(
                    (Frame) SwingUtilities.getWindowAncestor(this),
                    sanPhamChon
            );

    dialog.setVisible(true);

    // Người dùng nhấn Hủy
    if (!dialog.isXacNhan()) {
        return;
    }

    String duongDanAnh = sanPhamChon.getHinhAnh();

    try {

        // Nếu người dùng chọn ảnh mới
        if (dialog.getFileHinhAnh() != null) {

            File thuMucAnh = new File("images");

            if (!thuMucAnh.exists()) {
                thuMucAnh.mkdirs();
            }

            File fileNguon = dialog.getFileHinhAnh();

            String tenGoc = fileNguon.getName();

            String duoiFile = ".jpg";

            int viTriCham = tenGoc.lastIndexOf(".");

            if (viTriCham >= 0) {
                duoiFile = tenGoc.substring(viTriCham);
            }

            String tenFile =
                    "SP_" + System.currentTimeMillis()
                    + duoiFile;

            File fileDich =
                    new File(thuMucAnh, tenFile);

            Files.copy(
                    fileNguon.toPath(),
                    fileDich.toPath(),
                    StandardCopyOption.REPLACE_EXISTING
            );

            duongDanAnh = "images/" + tenFile;
        }

        // Tạo đối tượng chứa thông tin đã sửa
        SanPham sanPhamCapNhat = new SanPham(
                sanPhamChon.getMaSanPham(),
                dialog.getTenSanPham(),
                dialog.getDanhMuc(),
                dialog.getDonViTinh(),
                dialog.getGiaBan(),
                dialog.getMoTa(),
                duongDanAnh
        );

        // Cập nhật database
        boolean ketQua = dao.suaSanPham(sanPhamCapNhat);

        if (ketQua) {

            JOptionPane.showMessageDialog(
                    this,
                    "Cập nhật sản phẩm thành công!"
            );

            taiDanhSachSanPham();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Cập nhật sản phẩm thất bại!"
            );
        }

    } catch (Exception ex) {

        ex.printStackTrace();

        JOptionPane.showMessageDialog(
                this,
                "Có lỗi khi sửa sản phẩm:\n"
                + ex.getMessage()
        );
    }
}

private void xoaSanPham() {

    // Kiểm tra đã chọn sản phẩm chưa
    int dongChon = tblSanPham.getSelectedRow();

    if (dongChon == -1) {
        JOptionPane.showMessageDialog(
                this,
                "Vui lòng chọn sản phẩm cần xóa!"
        );
        return;
    }

    // Chuyển về dòng trong tableModel
    dongChon = tblSanPham.convertRowIndexToModel(dongChon);

    // Lấy mã sản phẩm
    int maSanPham = (int) tableModel.getValueAt(
            dongChon, 1
    );

    String tenSanPham = (String) tableModel.getValueAt(
            dongChon, 2
    );

    // Hỏi xác nhận trước khi xóa
    int xacNhan = JOptionPane.showConfirmDialog(
            this,
            "Bạn có chắc chắn muốn xóa sản phẩm:\n"
            + tenSanPham + " (Mã: " + maSanPham + ")?",
            "Xác nhận xóa sản phẩm",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
    );

    // Nếu người dùng chọn No thì dừng
    if (xacNhan != JOptionPane.YES_OPTION) {
        return;
    }

    // Gọi DAO để xóa
    SanPhamDAO dao = new SanPhamDAO();

    boolean ketQua = dao.xoaSanPham(maSanPham);

    if (ketQua) {

        JOptionPane.showMessageDialog(
                this,
                "Xóa sản phẩm thành công!"
        );

        // Tải lại bảng
        taiDanhSachSanPham();

    } else {

        JOptionPane.showMessageDialog(
                this,
                "Xóa sản phẩm thất bại!\n"
                + "Sản phẩm có thể đang được sử dụng "
                + "trong phiếu nhập hoặc hóa đơn."
        );
    }
}

}
