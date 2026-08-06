import java.awt.*;
import java.io.IOException;
import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class Serveronoff extends javax.swing.JFrame {

    private static myserver serverObj;

    private JLabel lblStatusBadge;
    private JButton btnStart;
    private JButton btnStop;
    private JButton btnLogin;

    public Serveronoff() {
        UITheme.applyGlobalDefaults();
        initComponents();
        setTitle("Billing System - Server Control Center");
        setSize(540, 460);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private void initComponents() {
        getContentPane().setBackground(UITheme.BG_LIGHT);
        getContentPane().setLayout(new BorderLayout());

        JPanel headerPanel = UITheme.createHeaderPanel(
            "Backend Server Manager",
            "Start or Stop the socket listener (Port 9000) for client connections"
        );
        getContentPane().add(headerPanel, BorderLayout.NORTH);

        JPanel cardPanel = new JPanel(new GridBagLayout());
        cardPanel.setBackground(UITheme.CARD_BG);
        cardPanel.setBorder(new CompoundBorder(
            new LineBorder(UITheme.BORDER_COLOR, 1, true),
            new EmptyBorder(24, 32, 24, 32)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        lblStatusBadge = new JLabel(serverObj != null ? "SERVER RUNNING (PORT 9000)" : "SERVER STOPPED", SwingConstants.CENTER);
        lblStatusBadge.setFont(UITheme.FONT_TITLE);
        lblStatusBadge.setForeground(serverObj != null ? UITheme.ACCENT : UITheme.DANGER);
        lblStatusBadge.setOpaque(true);
        lblStatusBadge.setBackground(serverObj != null ? new Color(209, 250, 229) : new Color(254, 226, 226));
        lblStatusBadge.setBorder(new EmptyBorder(12, 24, 12, 24));
        gbc.gridy = 0;
        cardPanel.add(lblStatusBadge, gbc);

        JLabel lblNotice = new JLabel("Click 'START SERVER' first before clicking 'OPEN ADMIN LOGIN'", SwingConstants.CENTER);
        lblNotice.setFont(UITheme.FONT_SUBTITLE);
        lblNotice.setForeground(UITheme.TEXT_MUTED);
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 10, 20, 10);
        cardPanel.add(lblNotice, gbc);

        gbc.insets = new Insets(10, 10, 10, 10);

        JPanel toggleRow = new JPanel(new GridLayout(1, 2, 16, 0));
        toggleRow.setOpaque(false);

        btnStart = new JButton("START SERVER");
        UITheme.styleSuccessButton(btnStart);
        btnStart.setEnabled(serverObj == null);
        btnStart.addActionListener(e -> startServer());

        btnStop = new JButton("STOP SERVER");
        UITheme.styleDangerButton(btnStop);
        btnStop.setEnabled(serverObj != null);
        btnStop.addActionListener(e -> stopServer());

        toggleRow.add(btnStart);
        toggleRow.add(btnStop);

        gbc.gridy = 2;
        cardPanel.add(toggleRow, gbc);

        btnLogin = new JButton("OPEN ADMIN LOGIN");
        UITheme.stylePrimaryButton(btnLogin);
        btnLogin.addActionListener(e -> {
            if (serverObj == null) {
                int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Server is not running on Port 9000 yet! Do you want to start it now?",
                    "Start Server First",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
                );
                if (choice == JOptionPane.YES_OPTION) {
                    startServer();
                } else {
                    return;
                }
            }
            Adminlogin obj = new Adminlogin();
            obj.setVisible(true);
        });

        gbc.gridy = 3;
        gbc.insets = new Insets(20, 10, 10, 10);
        cardPanel.add(btnLogin, gbc);

        JPanel outerWrapper = new JPanel(new GridBagLayout());
        outerWrapper.setBackground(UITheme.BG_LIGHT);
        outerWrapper.add(cardPanel);

        getContentPane().add(outerWrapper, BorderLayout.CENTER);
    }

    private void startServer() {
        try {
            if (serverObj == null) {
                serverObj = new myserver(9000);
            }
            lblStatusBadge.setText("SERVER RUNNING (PORT 9000)");
            lblStatusBadge.setForeground(UITheme.ACCENT);
            lblStatusBadge.setBackground(new Color(209, 250, 229));

            btnStart.setEnabled(false);
            btnStop.setEnabled(true);
            JOptionPane.showMessageDialog(this, "Backend HTTP Server is ON (Listening on Port 9000)", "Server Online", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Server start error: " + ex.getMessage(), "Server Warning", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void stopServer() {
        if (serverObj != null) {
            serverObj.shutdown();
            serverObj = null;
        }
        lblStatusBadge.setText("SERVER STOPPED");
        lblStatusBadge.setForeground(UITheme.DANGER);
        lblStatusBadge.setBackground(new Color(254, 226, 226));

        btnStart.setEnabled(true);
        btnStop.setEnabled(false);
        JOptionPane.showMessageDialog(this, "Server stopped successfully", "Server Offline", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String args[]) {
        SwingUtilities.invokeLater(() -> new Serveronoff().setVisible(true));
    }
}