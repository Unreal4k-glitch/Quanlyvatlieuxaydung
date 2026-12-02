
package com.qlvlxd;
import com.qlvlxd.view.KhachHangPanel;
import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;
import com.qlvlxd.view.SanPhamPanel;
import com.qlvlxd.view.QuanLyNhaCungCap;
import com.qlvlxd.view.NhanVienPanel;
import com.qlvlxd.view.HoaDonPanel;
import com.qlvlxd.view.ThongKePanel;
import com.qlvlxd.dao.ThongKeDAO;
import java.text.DecimalFormat;
import com.qlvlxd.dao.ThongKeDAO;
import java.text.DecimalFormat;



public class Main {

    // Màu sắc giao diện
    private static final Color SIDEBAR_COLOR =
            new Color(25, 41, 80);

    private static final Color ACTIVE_COLOR =
            new Color(37, 99, 235);

    private static final Color BACKGROUND_COLOR =
            new Color(243, 245, 248);

    private static final Color TEXT_COLOR =
            new Color(30, 41, 59);

    private static final Color WHITE =
            Color.WHITE;

    // Cửa sổ chính
    private JFrame frame;

    // Khu vực chứa các giao diện
    private JPanel contentPanel;

    // CardLayout dùng để chuyển giao diện
    private CardLayout cardLayout;
    // DAO dùng để lấy dữ liệu thống kê
private ThongKeDAO thongKeDAO = new ThongKeDAO();

// Các nhãn hiển thị số liệu trên trang chủ
private JLabel lblDashboardDoanhThu;
private JLabel lblDashboardHoaDon;
private JLabel lblDashboardSanPham;

    // Lưu các nút menu
    private Map<String, JButton> menuButtons =
            new LinkedHashMap<>();

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Main().createGUI();
        });
    }

    private void createGUI() {

        frame = new JFrame("QuanLyVatLieuXayDung");

        frame.setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        frame.setSize(1200, 750);

        frame.setMinimumSize(
                new Dimension(1000, 650)
        );

        frame.setLocationRelativeTo(null);

        frame.setLayout(new BorderLayout());

        // Tạo thanh menu bên trái
        JPanel sidebar = createSidebar();

        // Tạo khu vực nội dung bên phải
        JPanel mainPanel = createMainPanel();

        frame.add(sidebar, BorderLayout.WEST);

        frame.add(mainPanel, BorderLayout.CENTER);

        // Mở cửa sổ ở trạng thái phóng to
        frame.setExtendedState(
                JFrame.MAXIMIZED_BOTH
        );

        frame.setVisible(true);
    }

    // ================= SIDEBAR =================

    private JPanel createSidebar() {

        JPanel sidebar = new JPanel();

        sidebar.setPreferredSize(
                new Dimension(210, 0)
        );

        sidebar.setBackground(SIDEBAR_COLOR);

        sidebar.setLayout(
                new BoxLayout(sidebar, BoxLayout.Y_AXIS)
        );

        sidebar.setBorder(
                BorderFactory.createEmptyBorder(
                        20, 15, 20, 15
                )
        );

        // Tên ứng dụng
        JLabel logo = new JLabel("VLXD MANAGEMER");

        logo.setFont(
                new Font("Segoe UI", Font.BOLD, 20)
        );

        logo.setForeground(WHITE);

        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(logo);

        sidebar.add(Box.createVerticalStrut(8));

        // Dòng mô tả
        JLabel subtitle = new JLabel("QUẢN LÝ CỬA HÀNG");

        subtitle.setFont(
                new Font("Segoe UI", Font.PLAIN, 10)
        );

        subtitle.setForeground(
                new Color(190, 203, 225)
        );

        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(subtitle);

        sidebar.add(Box.createVerticalStrut(25));

        // Đường phân cách
        JSeparator separator = new JSeparator();

        separator.setForeground(
                new Color(65, 82, 120)
        );

        separator.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 1)
        );

        sidebar.add(separator);

        sidebar.add(Box.createVerticalStrut(20));

        // Sáu mục menu
        // Bảy mục menu
addMenuButton(sidebar, "Trang chủ", "home");

addMenuButton(sidebar, "Sản phẩm", "product");

addMenuButton(sidebar, "Nhân viên", "employee");

addMenuButton(sidebar, "Khách hàng", "customer");

addMenuButton(sidebar, "Nhà cung cấp", "supplier");

addMenuButton(sidebar, "Hóa đơn", "invoice");

addMenuButton(sidebar, "Thống kê", "statistics");

        return sidebar;
    }

    // Tạo từng nút menu
    private void addMenuButton(
            JPanel sidebar,
            String buttonText,
            String cardName) {

        JButton button = new JButton(buttonText);

        button.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );

        button.setForeground(WHITE);

        button.setBackground(SIDEBAR_COLOR);

        button.setFocusPainted(false);

        button.setBorderPainted(false);

        button.setOpaque(true);

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        button.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        button.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 45)
        );

        button.setPreferredSize(
                new Dimension(180, 45)
        );

        button.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Click menu sẽ chuyển giao diện
        button.addActionListener(e -> {

            cardLayout.show(contentPanel, cardName);

            updateActiveMenu(cardName);

        });

        menuButtons.put(cardName, button);

        sidebar.add(button);

        sidebar.add(Box.createVerticalStrut(8));
    }

    // Đổi màu nút menu đang được chọn
    private void updateActiveMenu(String activeCard) {

        for (Map.Entry<String, JButton> entry
                : menuButtons.entrySet()) {

            JButton button = entry.getValue();

            if (entry.getKey().equals(activeCard)) {

                button.setBackground(ACTIVE_COLOR);

            } else {

                button.setBackground(SIDEBAR_COLOR);
            }
        }
    }

    // ================= MAIN CONTENT =================

    private JPanel createMainPanel() {

        JPanel mainPanel = new JPanel(
                new BorderLayout()
        );

        mainPanel.setBackground(BACKGROUND_COLOR);

        // Thanh tiêu đề phía trên
        JPanel header = new JPanel(
                new BorderLayout()
        );

        header.setBackground(WHITE);

        header.setPreferredSize(
                new Dimension(0, 65)
        );

        header.setBorder(
                BorderFactory.createEmptyBorder(
                        15, 25, 15, 25
                )
        );

        JLabel headerTitle = new JLabel("Home");

        headerTitle.setFont(
                new Font("Segoe UI", Font.BOLD, 22)
        );

        headerTitle.setForeground(TEXT_COLOR);

        header.add(
                headerTitle,
                BorderLayout.WEST
        );

        // Khu vực chứa các giao diện
        cardLayout = new CardLayout();

        contentPanel = new JPanel(cardLayout);

        contentPanel.setBackground(BACKGROUND_COLOR);

        contentPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        25, 25, 25, 25
                )
        );

        // Thêm từng giao diện vào CardLayout
        contentPanel.add(
                createDashboardPanel(),
                "home"
        );

        contentPanel.add(
        new SanPhamPanel(),
        "product"
);
        contentPanel.add(
        new NhanVienPanel(),
        "employee"
);
        contentPanel.add(
        new KhachHangPanel(),
        "customer"
);

        

        contentPanel.add(
        new QuanLyNhaCungCap(),
        "supplier"
);

        
        contentPanel.add(
                new HoaDonPanel(),
                "invoice"
        );


        contentPanel.add(
        new ThongKePanel(),
        "statistics"
);

        mainPanel.add(
                header,
                BorderLayout.NORTH
        );

        mainPanel.add(
                contentPanel,
                BorderLayout.CENTER
        );

        return mainPanel;
    }

    // ================= DASHBOARD =================

    
private JPanel createDashboardPanel() {

    JPanel panel = new JPanel(new BorderLayout(20, 20));
    panel.setBackground(BACKGROUND_COLOR);
    panel.setBorder(
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
    );

    // Phần lời chào
    JPanel pnlLoiChao = new JPanel();
    pnlLoiChao.setLayout(
            new BoxLayout(pnlLoiChao, BoxLayout.Y_AXIS)
    );
    pnlLoiChao.setOpaque(false);

    JLabel lblTieuDe = new JLabel("Tổng quan");
    lblTieuDe.setFont(
            new Font("Segoe UI", Font.BOLD, 28)
    );
    lblTieuDe.setForeground(TEXT_COLOR);

    JLabel lblChaoMung = new JLabel(
            "Chào mừng đến với hệ thống quản lý"
    );
    lblChaoMung.setFont(
            new Font("Segoe UI", Font.BOLD, 20)
    );
    lblChaoMung.setForeground(
            new Color(51, 65, 85)
    );

    JLabel lblMoTa = new JLabel(
            "Phần mềm quản lý cửa hàng vật liệu xây dựng"
    );
    lblMoTa.setFont(
            new Font("Segoe UI", Font.PLAIN, 14)
    );
    lblMoTa.setForeground(
            new Color(100, 116, 139)
    );

    pnlLoiChao.add(lblTieuDe);
    pnlLoiChao.add(Box.createVerticalStrut(20));
    pnlLoiChao.add(lblChaoMung);
    pnlLoiChao.add(Box.createVerticalStrut(8));
    pnlLoiChao.add(lblMoTa);

    // Nút làm mới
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
            e -> loadDashboardThongKe()
    );

    JPanel pnlTop = new JPanel(new BorderLayout());
    pnlTop.setOpaque(false);
    pnlTop.add(pnlLoiChao, BorderLayout.CENTER);
    pnlTop.add(btnLamMoi, BorderLayout.EAST);

    panel.add(pnlTop, BorderLayout.NORTH);
    // Panel chứa banner và nội dung trang chủ
JPanel pnlCenter = new JPanel();

pnlCenter.setLayout(
        new BoxLayout(pnlCenter, BoxLayout.Y_AXIS)
);
pnlCenter.setAlignmentX(Component.CENTER_ALIGNMENT);

pnlCenter.setBackground(BACKGROUND_COLOR);

// Thêm banner lên trên
pnlCenter.add(createBanner());
// Khoảng cách giữa banner và phần giới thiệu
pnlCenter.add(Box.createVerticalStrut(20));

// Thêm phần giới thiệu chung
pnlCenter.add(createIntroPanel());

// Khoảng cách giữa banner và nội dung
pnlCenter.add(Box.createVerticalStrut(20));

// Thêm nội dung trang chủ bên dưới banner
// Thêm banner vào panel trung tâm


// Đưa panel trung gian vào trang chủ
JScrollPane scrollPane = new JScrollPane(pnlCenter);

scrollPane.setVerticalScrollBarPolicy(
    JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
);

scrollPane.setHorizontalScrollBarPolicy(
    JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
);

scrollPane.setBorder(null);

panel.add(scrollPane, BorderLayout.CENTER);

    // Các thẻ thống kê
    JPanel pnlCards = new JPanel(
            new GridLayout(1, 3, 20, 20)
    );
    pnlCards.setOpaque(false);

    lblDashboardDoanhThu = new JLabel("0 VNĐ");
    lblDashboardHoaDon = new JLabel("0");
    lblDashboardSanPham = new JLabel("0");

    pnlCards.add(
            createDashboardCard(
                    "TỔNG DOANH THU",
                    lblDashboardDoanhThu,
                    new Color(46, 204, 113)
            )
    );

    pnlCards.add(
            createDashboardCard(
                    "SỐ HÓA ĐƠN",
                    lblDashboardHoaDon,
                    new Color(52, 152, 219)
            )
    );

    pnlCards.add(
            createDashboardCard(
                    "SẢN PHẨM ĐÃ BÁN",
                    lblDashboardSanPham,
                    new Color(243, 156, 18)
            )
    );

    JPanel pnlNoiDung = new JPanel(new BorderLayout());
    pnlNoiDung.setOpaque(false);
    pnlNoiDung.add(pnlCards, BorderLayout.NORTH);

    

    loadDashboardThongKe();

    return panel;
}

private JPanel createDashboardCard(
        String tieuDe,
        JLabel lblGiaTri,
        Color mau
) {
    JPanel card = new JPanel(new BorderLayout(10, 20));

    card.setBackground(Color.WHITE);
    card.setBorder(
            BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(
                            new Color(220, 225, 230)
                    ),
                    BorderFactory.createEmptyBorder(
                            22, 22, 22, 22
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

    card.add(lblTen, BorderLayout.NORTH);
    card.add(lblGiaTri, BorderLayout.CENTER);

    return card;
}

private void loadDashboardThongKe() {
    try {
        DecimalFormat df = new DecimalFormat("#,##0");

        lblDashboardDoanhThu.setText(
                df.format(thongKeDAO.getTongDoanhThu())
                + " VNĐ"
        );

        lblDashboardHoaDon.setText(
                df.format(thongKeDAO.getSoHoaDon())
        );

        lblDashboardSanPham.setText(
                df.format(
                        thongKeDAO.getTongSanPhamDaBan()
                )
        );

    } catch (Exception e) {
        JOptionPane.showMessageDialog(
                frame,
                "Không thể tải dữ liệu trang chủ!\n"
                + e.getMessage(),
                "Lỗi",
                JOptionPane.ERROR_MESSAGE
        );

        e.printStackTrace();
    }
}


    // ================= PLACEHOLDER =================

    private JPanel createPlaceholderPanel(String titleText) {

        JPanel panel = new JPanel(
                new BorderLayout()
        );

        panel.setBackground(BACKGROUND_COLOR);

        JLabel title = new JLabel(titleText);

        title.setFont(
                new Font("Segoe UI", Font.BOLD, 26)
        );

        title.setForeground(TEXT_COLOR);

        title.setBorder(
                BorderFactory.createEmptyBorder(
                        0, 0, 20, 0
                )
        );

        JLabel message = new JLabel(
                "Giao diện chức năng sẽ được xây dựng ở bước tiếp theo.",
                SwingConstants.CENTER
        );

        message.setFont(
                new Font("Segoe UI", Font.PLAIN, 16)
        );

        message.setForeground(
                new Color(100, 116, 139)
        );

        panel.add(title, BorderLayout.NORTH);

        panel.add(message, BorderLayout.CENTER);

        return panel;
    }
    
private JLabel createBanner() {
    String imagePath = "images/banner.png";

    ImageIcon originalIcon = new ImageIcon(imagePath);

    // Lấy ảnh gốc
    Image originalImage = originalIcon.getImage();

    // Thu nhỏ ảnh, giữ nguyên tỷ lệ
    int bannerWidth = 900;
    int bannerHeight = 503;

    Image scaledImage = originalImage.getScaledInstance(
        bannerWidth,
        bannerHeight,
        Image.SCALE_SMOOTH
    );

    ImageIcon bannerIcon = new ImageIcon(scaledImage);

    JLabel lblBanner = new JLabel(bannerIcon);

// Căn ảnh vào giữa
lblBanner.setHorizontalAlignment(SwingConstants.CENTER);

// Căn JLabel vào giữa panel
lblBanner.setAlignmentX(Component.CENTER_ALIGNMENT);

return lblBanner;
}

private JPanel createIntroPanel() {
    JPanel panel = new JPanel();
    panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
    panel.setBackground(Color.WHITE);
    panel.setAlignmentX(Component.CENTER_ALIGNMENT);
    panel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

    // Tiêu đề giới thiệu
    JLabel lblTitle = new JLabel(
        "GIỚI THIỆU HỆ THỐNG QUẢN LÝ VẬT LIỆU XÂY DỰNG"
    );
    lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
    lblTitle.setForeground(new Color(35, 75, 120));
    lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

    // Nội dung giới thiệu
    JTextArea txtIntro = new JTextArea(
        "Phần mềm quản lý vật liệu xây dựng được xây dựng nhằm hỗ trợ "
        + "cửa hàng quản lý hoạt động kinh doanh một cách thuận tiện và hiệu quả.\n\n"
        + "Hệ thống giúp theo dõi thông tin sản phẩm, nhân viên, khách hàng, "
        + "nhà cung cấp và hóa đơn. Đồng thời, chức năng thống kê hỗ trợ "
        + "người quản lý nắm bắt tình hình doanh thu và hoạt động bán hàng."
    );

    txtIntro.setFont(new Font("Arial", Font.PLAIN, 15));
    txtIntro.setForeground(new Color(80, 80, 80));
    txtIntro.setBackground(Color.WHITE);
    txtIntro.setLineWrap(true);
    txtIntro.setWrapStyleWord(true);
    txtIntro.setEditable(false);
    txtIntro.setFocusable(false);

    // Các ô giới thiệu chức năng
    JPanel pnlFeatures = new JPanel(new GridLayout(1, 3, 15, 0));
    pnlFeatures.setBackground(Color.WHITE);

    pnlFeatures.add(createFeatureCard(
        "QUẢN LÝ SẢN PHẨ",
        "Theo dõi thông tin và danh sách vật liệu xây dựng."
    ));

    pnlFeatures.add(createFeatureCard(
        "QUẢN LÝ KHÁCH HÀNG",
        "Lưu trữ và quản lý thông tin khách hàng."
    ));

    pnlFeatures.add(createFeatureCard(
        "QUẢN LÝ HÓA ĐƠN",
        "Hỗ trợ lập hóa đơn và theo dõi giao dịch."
    ));

    panel.add(lblTitle);
    panel.add(Box.createVerticalStrut(15));
    panel.add(txtIntro);
    panel.add(Box.createVerticalStrut(20));
    panel.add(pnlFeatures);

    return panel;
}

private JPanel createFeatureCard(String title, String description) {
    JPanel card = new JPanel();
    card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
    card.setBackground(new Color(245, 248, 252));
    card.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(220, 230, 240)),
        BorderFactory.createEmptyBorder(15, 15, 15, 15)
    ));

    JLabel lblTitle = new JLabel(title);
    lblTitle.setFont(new Font("Arial", Font.BOLD, 15));
    lblTitle.setForeground(new Color(35, 75, 120));
    lblTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

    JLabel lblDescription = new JLabel(
        "<html><div style='width:200px;'>"
        + description
        + "</div></html>"
    );
    lblDescription.setFont(new Font("Arial", Font.PLAIN, 13));
    lblDescription.setForeground(new Color(90, 90, 90));
    lblDescription.setAlignmentX(Component.LEFT_ALIGNMENT);

    card.add(lblTitle);
    card.add(Box.createVerticalStrut(10));
    card.add(lblDescription);

    return card;
}

}
