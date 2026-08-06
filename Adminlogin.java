import java.awt.*;
import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class Adminlogin extends javax.swing.JFrame {

    private JLabel lblTitle;
    private JLabel lblSubtitle;
    private JLabel lblEmail;
    private JLabel lblPassword;
    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JButton btnLogin;

    public Adminlogin() {
        UITheme.applyGlobalDefaults();
        // Automatically start the backend HTTP server listener if not running
        myserver.autoStart();

        initComponents();
        setTitle("Billing System - Admin Login");
        setSize(480, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private void initComponents() {
        getContentPane().setBackground(UITheme.BG_LIGHT);
        getContentPane().setLayout(new GridBagLayout());

        JPanel cardPanel = new JPanel();
        cardPanel.setBackground(UITheme.CARD_BG);
        cardPanel.setBorder(new CompoundBorder(
            new LineBorder(UITheme.BORDER_COLOR, 1, true),
            new EmptyBorder(32, 40, 32, 40)
        ));
        cardPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        lblTitle = new JLabel("Admin Login", SwingConstants.CENTER);
        lblTitle.setFont(UITheme.FONT_TITLE);
        lblTitle.setForeground(UITheme.PRIMARY);
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        cardPanel.add(lblTitle, gbc);

        lblSubtitle = new JLabel("Enter your credentials to manage the billing system", SwingConstants.CENTER);
        lblSubtitle.setFont(UITheme.FONT_SUBTITLE);
        lblSubtitle.setForeground(UITheme.TEXT_MUTED);
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 8, 20, 8);
        cardPanel.add(lblSubtitle, gbc);

        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.gridwidth = 1;

        lblEmail = new JLabel("Email / Username");
        lblEmail.setFont(UITheme.FONT_BOLD);
        lblEmail.setForeground(UITheme.TEXT_DARK);
        gbc.gridy = 2;
        gbc.gridx = 0;
        cardPanel.add(lblEmail, gbc);

        txtEmail = new JTextField(20);
        UITheme.styleTextField(txtEmail);
        gbc.gridy = 3;
        cardPanel.add(txtEmail, gbc);

        lblPassword = new JLabel("Password");
        lblPassword.setFont(UITheme.FONT_BOLD);
        lblPassword.setForeground(UITheme.TEXT_DARK);
        gbc.gridy = 4;
        cardPanel.add(lblPassword, gbc);

        txtPassword = new JPasswordField(20);
        UITheme.stylePasswordField(txtPassword);
        gbc.gridy = 5;
        cardPanel.add(txtPassword, gbc);

        btnLogin = new JButton("Login");
        UITheme.stylePrimaryButton(btnLogin);
        btnLogin.addActionListener(e -> performLogin());
        gbc.gridy = 6;
        gbc.insets = new Insets(20, 8, 8, 8);
        cardPanel.add(btnLogin, gbc);

        getRootPane().setDefaultButton(btnLogin);

        getContentPane().add(cardPanel);
        pack();
        setSize(480, 480);
    }

    private void performLogin() {
        String email = txtEmail.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both Email and Password.", "Notice", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String ans = myclient.adminlogin(email, password);
        if ("success".equalsIgnoreCase(ans)) {
            JOptionPane.showMessageDialog(this, "Login Successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
            Global.email = email;
            dispose();
            Adminhome obj = new Adminhome();
            obj.setVisible(true);
        } else if ("fail".equalsIgnoreCase(ans)) {
            JOptionPane.showMessageDialog(this, "Invalid credentials. Please check your email and password.", "Login Failed", JOptionPane.ERROR_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, ans, "System Response", JOptionPane.WARNING_MESSAGE);
        }
    }

    public static void main(String args[]) {
        SwingUtilities.invokeLater(() -> new Adminlogin().setVisible(true));
    }
}
