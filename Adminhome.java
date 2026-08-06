import java.awt.*;
import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class Adminhome extends javax.swing.JFrame {

    public Adminhome() {
        UITheme.applyGlobalDefaults();
        initComponents();
        setTitle("Billing System - Admin Dashboard");
        setSize(850, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private void initComponents() {
        getContentPane().setBackground(UITheme.BG_LIGHT);
        getContentPane().setLayout(new BorderLayout());

        JPanel headerPanel = UITheme.createHeaderPanel(
            "Admin Dashboard",
            "Welcome back " + (Global.email != null ? Global.email : "Admin") + " | Manage your store categories, products, bills, and settings"
        );
        getContentPane().add(headerPanel, BorderLayout.NORTH);

        JPanel gridPanel = new JPanel(new GridLayout(2, 3, 20, 20));
        gridPanel.setBackground(UITheme.BG_LIGHT);
        gridPanel.setBorder(new EmptyBorder(30, 40, 30, 40));

        JButton btnCategories = createDashboardButton("Categories", "Manage product categories", UITheme.PRIMARY);
        btnCategories.addActionListener(e -> new Managecategories().setVisible(true));

        JButton btnProducts = createDashboardButton("Products", "Add & update products", UITheme.PRIMARY);
        btnProducts.addActionListener(e -> new Manageproducts().setVisible(true));

        JButton btnGenerateBill = createDashboardButton("Generate Bill", "Create & print customer bills", UITheme.ACCENT);
        btnGenerateBill.addActionListener(e -> new Generatebill().setVisible(true));

        JButton btnBillHistory = createDashboardButton("Bill History", "View past transaction logs", UITheme.ACCENT);
        btnBillHistory.addActionListener(e -> new billhistory().setVisible(true));

        JButton btnChangePassword = createDashboardButton("Change Password", "Update account password", UITheme.TEXT_DARK);
        btnChangePassword.addActionListener(e -> new changepassword().setVisible(true));

        JButton btnLogout = createDashboardButton("Logout", "Exit to admin login screen", UITheme.DANGER);
        btnLogout.addActionListener(e -> performLogout());

        gridPanel.add(btnCategories);
        gridPanel.add(btnProducts);
        gridPanel.add(btnGenerateBill);
        gridPanel.add(btnBillHistory);
        gridPanel.add(btnChangePassword);
        gridPanel.add(btnLogout);

        getContentPane().add(gridPanel, BorderLayout.CENTER);
    }

    private JButton createDashboardButton(String title, String description, Color accentColor) {
        JButton button = new JButton("<html><center><font size='4' color='#0F172A'><b>" + title + "</b></font><br><font size='2' color='#1E293B'><b>" + description + "</b></font></center></html>");
        button.setFont(UITheme.FONT_BOLD);
        button.setBackground(UITheme.CARD_BG);
        button.setForeground(UITheme.TEXT_DARK);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(new CompoundBorder(
            new LineBorder(UITheme.BORDER_COLOR, 2, true),
            new EmptyBorder(15, 15, 15, 15)
        ));

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(new Color(226, 232, 240));
                button.setBorder(new CompoundBorder(
                    new LineBorder(accentColor, 2, true),
                    new EmptyBorder(15, 15, 15, 15)
                ));
            }
            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(UITheme.CARD_BG);
                button.setBorder(new CompoundBorder(
                    new LineBorder(UITheme.BORDER_COLOR, 2, true),
                    new EmptyBorder(15, 15, 15, 15)
                ));
            }
        });

        return button;
    }

    private void performLogout() {
        int result = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to logout?",
            "Confirm Logout",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        if (result == JOptionPane.YES_OPTION) {
            dispose();
            Adminlogin login = new Adminlogin();
            login.setVisible(true);
        }
    }

    public static void main(String args[]) {
        SwingUtilities.invokeLater(() -> new Adminhome().setVisible(true));
    }
}