
package com.qlvlxd.view;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.math.BigDecimal;
import com.qlvlxd.model.SanPham;

public class SanPhamFormDialog extends JDialog {

    private JTextField txtTenSanPham;
    private JTextField txtDanhMuc;
    private JTextField txtDonViTinh;
    private JTextField txtGiaBan;
    private JTextArea txtMoTa;

    private JLabel lblHinhAnh;
    private File fileHinhAnh;

    private boolean xacNhan = false;

    public SanPhamFormDialog(Frame parent) {
        super(parent, "Thêm sản phẩm", true);

        taoGiaoDien();

        setSize(550, 600);
        setLocationRelativeTo(parent);
        setResizable(false);
    }
    
public SanPhamFormDialog(Frame parent, SanPham sp) {
    super(parent, "Sửa sản phẩm", true);

    taoGiaoDien();

    // Điền thông tin sản phẩm hiện tại
    txtTenSanPham.setText(sp.getTenSanPham());
    txtDanhMuc.setText(sp.getDanhMuc());
    txtDonViTinh.setText(sp.getDonViTinh());
    txtGiaBan.setText(sp.getGiaBan().toPlainString());
    txtMoTa.setText(sp.getMoTa());

    // Hiển thị ảnh hiện tại
    if (sp.getHinhAnh() != null
            && !sp.getHinhAnh().trim().isEmpty()) {

        fileHinhAnh = new File(sp.getHinhAnh());

        if (fileHinhAnh.exists()) {
            ImageIcon icon = new ImageIcon(
                    fileHinhAnh.getAbsolutePath()
            );

            Image anh = icon.getImage().getScaledInstance(
                    240, 150, Image.SCALE_SMOOTH
            );

            lblHinhAnh.setText("");
            lblHinhAnh.setIcon(new ImageIcon(anh));
        }
    }

    setSize(550, 600);
    setLocationRelativeTo(parent);
    setResizable(false);
}


    private void taoGiaoDien() {
        JPanel panelChinh = new JPanel(new BorderLayout(10, 10));
        panelChinh.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel panelNhap = new JPanel(new GridLayout(0, 2, 10, 10));

        txtTenSanPham = new JTextField();
        txtDanhMuc = new JTextField();
        txtDonViTinh = new JTextField();
        txtGiaBan = new JTextField();

        txtMoTa = new JTextArea(2, 20);
        txtMoTa.setLineWrap(true);
        txtMoTa.setWrapStyleWord(true);

        panelNhap.add(new JLabel("Tên sản phẩm:"));
        panelNhap.add(txtTenSanPham);

        panelNhap.add(new JLabel("Danh mục:"));
        panelNhap.add(txtDanhMuc);

        panelNhap.add(new JLabel("Đơn vị tính:"));
        panelNhap.add(txtDonViTinh);

        panelNhap.add(new JLabel("Giá bán:"));
        panelNhap.add(txtGiaBan);

        panelNhap.add(new JLabel("Mô tả:"));
        panelNhap.add(new JScrollPane(txtMoTa));

        
JPanel panelAnh = new JPanel(new BorderLayout(8, 8));

panelAnh.setBorder(
        BorderFactory.createEmptyBorder(5, 0, 5, 0)
);

// Khung xem trước ảnh
lblHinhAnh = new JLabel(
        "Chưa chọn ảnh",
        SwingConstants.CENTER
);

lblHinhAnh.setPreferredSize(
        new Dimension(260, 160)
);

lblHinhAnh.setOpaque(true);
lblHinhAnh.setBackground(Color.WHITE);

lblHinhAnh.setBorder(
        BorderFactory.createLineBorder(
                new Color(200, 210, 220)
        )
);

// Đặt khung ảnh ở chính giữa
JPanel panelAnhGiua = new JPanel(
        new FlowLayout(FlowLayout.CENTER)
);

panelAnhGiua.setBackground(
        panelAnh.getBackground()
);

panelAnhGiua.add(lblHinhAnh);

// Nút chọn ảnh
JButton btnChonAnh = new JButton(
        "Chọn ảnh sản phẩm"
);

btnChonAnh.addActionListener(e -> chonAnh());

panelAnh.add(
        panelAnhGiua,
        BorderLayout.CENTER
);

panelAnh.add(
        btnChonAnh,
        BorderLayout.SOUTH
);


        JPanel panelNut = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        JButton btnLuu = new JButton("Lưu");
        JButton btnHuy = new JButton("Hủy");

        btnLuu.addActionListener(e -> luuThongTin());
        btnHuy.addActionListener(e -> dispose());

        panelNut.add(btnLuu);
        panelNut.add(btnHuy);

        panelChinh.add(panelNhap, BorderLayout.NORTH);
        panelChinh.add(panelAnh, BorderLayout.CENTER);
        panelChinh.add(panelNut, BorderLayout.SOUTH);

        setContentPane(panelChinh);
    }

    
private void chonAnh() {

    JFileChooser chooser = new JFileChooser();

    chooser.setDialogTitle(
            "Chọn ảnh sản phẩm"
    );

    int ketQua = chooser.showOpenDialog(this);

    if (ketQua == JFileChooser.APPROVE_OPTION) {

        fileHinhAnh = chooser.getSelectedFile();

        ImageIcon icon = new ImageIcon(
                fileHinhAnh.getAbsolutePath()
        );

        int chieuRongGoc = icon.getIconWidth();
        int chieuCaoGoc = icon.getIconHeight();

        if (chieuRongGoc <= 0 || chieuCaoGoc <= 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "File đã chọn không phải ảnh hợp lệ!"
            );
            return;
        }

        // Giữ nguyên tỷ lệ ảnh
        double tiLe = Math.min(
                240.0 / chieuRongGoc,
                150.0 / chieuCaoGoc
        );

        int chieuRongMoi = (int) (
                chieuRongGoc * tiLe
        );

        int chieuCaoMoi = (int) (
                chieuCaoGoc * tiLe
        );

        Image anh = icon.getImage().getScaledInstance(
                chieuRongMoi,
                chieuCaoMoi,
                Image.SCALE_SMOOTH
        );

        lblHinhAnh.setText("");

        lblHinhAnh.setIcon(
                new ImageIcon(anh)
        );
    }
}


    private void luuThongTin() {
        if (txtTenSanPham.getText().trim().isEmpty()
                || txtDanhMuc.getText().trim().isEmpty()
                || txtDonViTinh.getText().trim().isEmpty()
                || txtGiaBan.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Vui lòng nhập đầy đủ thông tin sản phẩm!"
            );
            return;
        }

        try {
            BigDecimal gia = new BigDecimal(txtGiaBan.getText().trim());

            if (gia.compareTo(BigDecimal.ZERO) < 0) {
                JOptionPane.showMessageDialog(this, "Giá bán không được âm!");
                return;
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Giá bán phải là số hợp lệ, ví dụ: 25000"
            );
            return;
        }

        xacNhan = true;
        dispose();
    }

    public boolean isXacNhan() {
        return xacNhan;
    }

    public String getTenSanPham() {
        return txtTenSanPham.getText().trim();
    }

    public String getDanhMuc() {
        return txtDanhMuc.getText().trim();
    }

    public String getDonViTinh() {
        return txtDonViTinh.getText().trim();
    }

    public BigDecimal getGiaBan() {
        return new BigDecimal(txtGiaBan.getText().trim());
    }

    public String getMoTa() {
        return txtMoTa.getText().trim();
    }

    public File getFileHinhAnh() {
        return fileHinhAnh;
    }
}
