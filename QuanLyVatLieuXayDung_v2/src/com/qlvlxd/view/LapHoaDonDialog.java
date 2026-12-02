
package com.qlvlxd.view;

import com.qlvlxd.dao.KhachHangDAO;
import com.qlvlxd.dao.NhanVienDAO;
import com.qlvlxd.dao.SanPhamDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.List;
import com.qlvlxd.model.KhachHang;
import com.qlvlxd.model.NhanVien;
import com.qlvlxd.model.SanPham;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import com.qlvlxd.model.HoaDon;
import com.qlvlxd.model.ChiTietHoaDon;
import com.qlvlxd.dao.HoaDonDAO;

import java.sql.Timestamp;
import java.util.ArrayList;

public class LapHoaDonDialog extends JDialog {

    private JComboBox<ComboItem> cboKhachHang;
    private JComboBox<ComboItem> cboNhanVien;
    private JComboBox<String> cboThanhToan;
    private JComboBox<ComboItem> cboSanPham;

    private JTextField txtSoLuong;
    private JTextField txtGiamGia;

    private JLabel lblTongTien;
    private JLabel lblThanhToan;

    private JTable tblChiTiet;
    private DefaultTableModel modelChiTiet;

    private final DecimalFormat df = new DecimalFormat("#,##0");

    public LapHoaDonDialog(Window owner) {
        super(owner, "Lập hóa đơn", ModalityType.APPLICATION_MODAL);

        setSize(900, 650);
        setLocationRelativeTo(owner);
        setResizable(false);

        khoiTaoGiaoDien();
        loadDuLieu();
    }

    private void khoiTaoGiaoDien() {
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(new Color(245, 247, 250));

        JLabel lblTitle = new JLabel("LẬP HÓA ĐƠN");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitle.setForeground(new Color(35, 55, 80));

        mainPanel.add(lblTitle, BorderLayout.NORTH);

        // Thông tin hóa đơn
        JPanel pnlThongTin = new JPanel(new GridLayout(3, 2, 12, 12));
        pnlThongTin.setBackground(Color.WHITE);
        pnlThongTin.setBorder(
                BorderFactory.createTitledBorder("Thông tin hóa đơn"));

        cboKhachHang = new JComboBox<>();
        cboNhanVien = new JComboBox<>();

        cboThanhToan = new JComboBox<>(new String[]{
            "Tiền mặt",
            "Chuyển khoản"
        });

        pnlThongTin.add(new JLabel("Khách hàng:"));
        pnlThongTin.add(cboKhachHang);

        pnlThongTin.add(new JLabel("Nhân viên:"));
        pnlThongTin.add(cboNhanVien);

        pnlThongTin.add(new JLabel("Thanh toán:"));
        pnlThongTin.add(cboThanhToan);

        // Chọn sản phẩm
        JPanel pnlChonSP = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlChonSP.setBackground(Color.WHITE);
        pnlChonSP.setBorder(
                BorderFactory.createTitledBorder("Thêm sản phẩm"));

        cboSanPham = new JComboBox<>();
        cboSanPham.setPreferredSize(new Dimension(300, 30));

        txtSoLuong = new JTextField("1", 6);

        JButton btnThem = new JButton("Thêm vào hóa đơn");

        pnlChonSP.add(new JLabel("Sản phẩm:"));
        pnlChonSP.add(cboSanPham);
        pnlChonSP.add(new JLabel("Số lượng:"));
        pnlChonSP.add(txtSoLuong);
        pnlChonSP.add(btnThem);

        // Bảng chi tiết hóa đơn
        String[] columns = {
            "Mã sản phẩm",
            "Tên sản phẩm",
            "Đơn vị",
            "Đơn giá",
            "Số lượng",
            "Thành tiền"
        };

        modelChiTiet = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblChiTiet = new JTable(modelChiTiet);
        tblChiTiet.setRowHeight(28);

        JScrollPane scrollPane = new JScrollPane(tblChiTiet);

        
        JPanel pnlCenter = new JPanel(new BorderLayout(10, 10));
        pnlCenter.setOpaque(false);

        // Thông tin khách hàng, nhân viên
        pnlCenter.add(pnlThongTin, BorderLayout.NORTH);

        // Bảng chi tiết sản phẩm chiếm khu vực chính
        pnlCenter.add(scrollPane, BorderLayout.CENTER);

        // Khu vực chọn sản phẩm nằm bên dưới bảng
        pnlChonSP.setPreferredSize(new Dimension(100, 65));
        pnlCenter.add(pnlChonSP, BorderLayout.SOUTH);


        // Phần tổng tiền
        JPanel pnlTongTien = new JPanel(new GridLayout(3, 2, 10, 8));
        pnlTongTien.setBackground(Color.WHITE);
        pnlTongTien.setBorder(
                BorderFactory.createTitledBorder("Thanh toán"));

        lblTongTien = new JLabel("0");
        txtGiamGia = new JTextField("0");
        txtGiamGia.getDocument().addDocumentListener(
        new DocumentListener() {

            @Override
            public void insertUpdate(DocumentEvent e) {
                recalculTongTien();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                recalculTongTien();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                recalculTongTien();
            }
        }
);
        lblThanhToan = new JLabel("0");

        pnlTongTien.add(new JLabel("Tổng tiền:"));
        pnlTongTien.add(lblTongTien);

        pnlTongTien.add(new JLabel("Giảm giá:"));
        pnlTongTien.add(txtGiamGia);

        pnlTongTien.add(new JLabel("Thanh toán:"));
        pnlTongTien.add(lblThanhToan);

        JButton btnLuu = new JButton("Lưu hóa đơn");
        JButton btnDong = new JButton("Đóng");

        JPanel pnlButtons = new JPanel(
                new FlowLayout(FlowLayout.RIGHT));
        pnlButtons.setOpaque(false);
        pnlButtons.add(btnLuu);
        pnlButtons.add(btnDong);

        JPanel pnlBottom = new JPanel(new BorderLayout(10, 10));
        pnlBottom.setOpaque(false);
        pnlBottom.add(pnlTongTien, BorderLayout.CENTER);
        pnlBottom.add(pnlButtons, BorderLayout.SOUTH);

        mainPanel.add(pnlCenter, BorderLayout.CENTER);
        mainPanel.add(pnlBottom, BorderLayout.SOUTH);

        add(mainPanel);

        btnDong.addActionListener(e -> dispose());

        btnThem.addActionListener(e -> themSanPhamVaoBang());

        btnLuu.addActionListener(e -> luuHoaDon());
    }
    
    private void luuHoaDon() {

        // Kiểm tra khách hàng
        ComboItem khachHang =
                (ComboItem) cboKhachHang.getSelectedItem();

        if (khachHang == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Vui lòng chọn khách hàng!"
            );
            return;
        }

        // Kiểm tra nhân viên
        ComboItem nhanVien =
                (ComboItem) cboNhanVien.getSelectedItem();

        if (nhanVien == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Vui lòng chọn nhân viên!"
            );
            return;
        }

        // Kiểm tra bảng chi tiết
        if (modelChiTiet.getRowCount() == 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Hóa đơn chưa có sản phẩm!"
            );
            return;
        }

        try {
            BigDecimal tongTien = new BigDecimal(
                    lblTongTien.getText().replace(",", "").trim()
            );

            BigDecimal giamGia = new BigDecimal(
                    txtGiamGia.getText()
                            .replace(",", "")
                            .trim()
            );

            if (giamGia.compareTo(BigDecimal.ZERO) < 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Giảm giá không được nhỏ hơn 0!"
                );
                return;
            }

            if (giamGia.compareTo(tongTien) > 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Giảm giá không được lớn hơn tổng tiền!"
                );
                return;
            }

            BigDecimal thanhToan = tongTien.subtract(giamGia);

            // Tạo đối tượng hóa đơn
            HoaDon hd = new HoaDon();

            hd.setMaKhachHang(khachHang.id);
            hd.setMaNhanVien(nhanVien.id);
            hd.setNgayLap(new Timestamp(System.currentTimeMillis()));
            hd.setPhuongThucThanhToan(
                    cboThanhToan.getSelectedItem().toString()
            );
            hd.setTongTien(tongTien);
            hd.setGiamGia(giamGia);
            hd.setThanhToan(thanhToan);

            // Tạo danh sách chi tiết hóa đơn
            ArrayList<ChiTietHoaDon> danhSachChiTiet =
                    new ArrayList<>();

            for (int i = 0; i < modelChiTiet.getRowCount(); i++) {

                ChiTietHoaDon ct = new ChiTietHoaDon();

                int maSanPham = Integer.parseInt(
                        modelChiTiet.getValueAt(i, 0).toString()
                );

                BigDecimal donGia = new BigDecimal(
                        modelChiTiet.getValueAt(i, 3)
                                .toString()
                                .replace(",", "")
                );

                int soLuong = Integer.parseInt(
                        modelChiTiet.getValueAt(i, 4).toString()
                );

                BigDecimal thanhTienCT = new BigDecimal(
                        modelChiTiet.getValueAt(i, 5)
                                .toString()
                                .replace(",", "")
                );

                ct.setMaSanPham(maSanPham);
                ct.setSoLuong(soLuong);
                ct.setDonGiaBan(donGia);
                ct.setThanhTien(thanhTienCT);

                danhSachChiTiet.add(ct);
            }

            // Lưu vào database
            HoaDonDAO hoaDonDAO = new HoaDonDAO();

            boolean ketQua = hoaDonDAO.luuHoaDon(
                    hd,
                    danhSachChiTiet
            );

            if (ketQua) {
                JOptionPane.showMessageDialog(
                        this,
                        "Lưu hóa đơn thành công!\n"
                        + "Mã hóa đơn: " + hd.getMaHoaDon(),
                        "Thông báo",
                        JOptionPane.INFORMATION_MESSAGE
                );

                dispose();
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Vui lòng nhập giảm giá là số hợp lệ!",
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Không thể lưu hóa đơn!\n" + e.getMessage(),
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }

    
    private void themSanPhamVaoBang() {

        ComboItem sanPham = (ComboItem) cboSanPham.getSelectedItem();

        if (sanPham == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Vui lòng chọn sản phẩm!"
            );
            return;
        }

        int soLuong;

        try {
            soLuong = Integer.parseInt(
                    txtSoLuong.getText().trim()
            );

            if (soLuong <= 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Số lượng phải lớn hơn 0!"
                );
                return;
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Số lượng phải là số nguyên hợp lệ!"
            );
            return;
        }

        BigDecimal donGia = sanPham.price;

        if (donGia == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Sản phẩm chưa có giá bán!"
            );
            return;
        }

        // Kiểm tra sản phẩm đã có trong bảng chưa
        for (int i = 0; i < modelChiTiet.getRowCount(); i++) {

            int maSPTrongBang =
                    Integer.parseInt(
                            modelChiTiet.getValueAt(i, 0).toString()
                    );

            if (maSPTrongBang == sanPham.id) {

                int soLuongCu =
                        Integer.parseInt(
                                modelChiTiet.getValueAt(i, 4).toString()
                        );

                int soLuongMoi = soLuongCu + soLuong;

                BigDecimal thanhTienMoi =
                        donGia.multiply(
                                BigDecimal.valueOf(soLuongMoi)
                        );

                modelChiTiet.setValueAt(
                        soLuongMoi,
                        i,
                        4
                );

                modelChiTiet.setValueAt(
                        df.format(thanhTienMoi),
                        i,
                        5
                );

                recalculTongTien();

                txtSoLuong.setText("1");
                return;
            }
        }

        // Thêm sản phẩm mới vào bảng
        BigDecimal thanhTien =
                donGia.multiply(BigDecimal.valueOf(soLuong));

        modelChiTiet.addRow(new Object[]{
            sanPham.id,
            sanPham.name,
            sanPham.unit,
            df.format(donGia),
            soLuong,
            df.format(thanhTien)
        });

        recalculTongTien();

        txtSoLuong.setText("1");
    }

    private void loadDuLieu() {
        try {
            // ================= KHÁCH HÀNG =================
            KhachHangDAO khDAO = new KhachHangDAO();

            List<KhachHang> dsKH =
                    khDAO.layDanhSachKhachHang();

            for (KhachHang kh : dsKH) {
                cboKhachHang.addItem(
                        new ComboItem(
                                kh.getMaKhachHang(),
                                kh.getTenKhachHang()
                        )
                );
            }

            // ================= NHÂN VIÊN =================
            NhanVienDAO nvDAO = new NhanVienDAO();

            List<com.qlvlxd.model.NhanVien> dsNV =
                    nvDAO.getAllNhanVien();

            for (NhanVien nv : dsNV) {
                cboNhanVien.addItem(
                        new ComboItem(
                                nv.getMaNhanVien(),
                                nv.getHoTen()
                        )
                );
            }

            // ================= SẢN PHẨM =================
            SanPhamDAO spDAO = new SanPhamDAO();

            List<SanPham> dsSP =
                    spDAO.layDanhSachSanPham();

            for (SanPham sp : dsSP) {
                cboSanPham.addItem(
                        new ComboItem(
                                sp.getMaSanPham(),
                                sp.getTenSanPham(),
                                sp.getGiaBan(),
                                sp.getDonViTinh()
                        )
                );
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Không thể tải dữ liệu!\n" + e.getMessage(),
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }
    
    private void recalculTongTien() {

        BigDecimal tongTien = BigDecimal.ZERO;

        for (int i = 0; i < modelChiTiet.getRowCount(); i++) {

            String thanhTienText =
                    modelChiTiet.getValueAt(i, 5).toString();

            thanhTienText = thanhTienText.replace(",", "");

            BigDecimal thanhTien =
                    new BigDecimal(thanhTienText);

            tongTien = tongTien.add(thanhTien);
        }

        lblTongTien.setText(df.format(tongTien));

        BigDecimal giamGia = BigDecimal.ZERO;

        try {
            String giamGiaText =
                    txtGiamGia.getText().trim().replace(",", "");

            if (!giamGiaText.isEmpty()) {
                giamGia = new BigDecimal(giamGiaText);
            }

            if (giamGia.compareTo(BigDecimal.ZERO) < 0) {
                giamGia = BigDecimal.ZERO;
            }

        } catch (NumberFormatException e) {
            giamGia = BigDecimal.ZERO;
        }

        BigDecimal thanhToan = tongTien.subtract(giamGia);

        if (thanhToan.compareTo(BigDecimal.ZERO) < 0) {
            thanhToan = BigDecimal.ZERO;
        }

        lblThanhToan.setText(df.format(thanhToan));
    }



    private static class ComboItem {
        int id;
        String name;
        BigDecimal price;
        String unit;

        ComboItem(int id, String name) {
            this.id = id;
            this.name = name;
        }

        ComboItem(int id, String name, BigDecimal price, String unit) {
            this.id = id;
            this.name = name;
            this.price = price;
            this.unit = unit;
        }

        @Override
        public String toString() {
            return id + " - " + name;
        }
    }
}
