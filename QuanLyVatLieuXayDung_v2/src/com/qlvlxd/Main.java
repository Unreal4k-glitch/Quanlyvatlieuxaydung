
package com.qlvlxd;
import com.qlvlxd.view.KhachHangPanel;
import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;
import com.qlvlxd.view.SanPhamPanel;
import com.qlvlxd.view.QuanLyNhaCungCap;
import com.qlvlxd.view.NhanVienPanel;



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
                createPlaceholderPanel("Quản lý hóa đơn"),
                "invoice"
        );

        contentPanel.add(
                createPlaceholderPanel("Thống kê"),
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

        JPanel panel = new JPanel(
                new BorderLayout()
        );

        panel.setBackground(BACKGROUND_COLOR);

        JLabel title = new JLabel("Tổng quan");

        title.setFont(
                new Font("Segoe UI", Font.BOLD, 26)
        );

        title.setForeground(TEXT_COLOR);

        title.setBorder(
                BorderFactory.createEmptyBorder(
                        0, 0, 20, 0
                )
        );

        JPanel dashboardContent = new JPanel();

        dashboardContent.setBackground(BACKGROUND_COLOR);

        dashboardContent.setLayout(
                new BoxLayout(
                        dashboardContent,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel welcome = new JLabel(
                "Chào mừng đến với hệ thống quản lý"
        );

        welcome.setFont(
                new Font("Segoe UI", Font.BOLD, 22)
        );

        welcome.setForeground(TEXT_COLOR);

        JLabel description = new JLabel(
                "Phần mềm quản lý cửa hàng vật liệu xây dựng"
        );

        description.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );

        description.setForeground(
                new Color(100, 116, 139)
        );

        dashboardContent.add(welcome);

        dashboardContent.add(
                Box.createVerticalStrut(10)
        );

        dashboardContent.add(description);

        panel.add(title, BorderLayout.NORTH);

        panel.add(
                dashboardContent,
                BorderLayout.CENTER
        );

        return panel;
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
}
