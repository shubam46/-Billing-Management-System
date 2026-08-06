import java.awt.*;
import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class changepassword extends javax.swing.JFrame {

    private JPasswordField oldpf;
    private JPasswordField newpf;
    private JPasswordField confirmpf;
    private JButton btnChange;
    private JButton btnBack;

    public changepassword() {
        UITheme.applyGlobalDefaults();
        initComponents();
        setTitle("Billing System - Change Password");
        setSize(520, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    private void initComponents() {
        getContentPane().setBackground(UITheme.BG_LIGHT);
        getContentPane().setLayout(new BorderLayout());

        JPanel headerPanel = UITheme.createHeaderPanel(
            "Change Password",
            "Update your administrative account credentials"
        );
        getContentPane().add(headerPanel, BorderLayout.NORTH);

        JPanel cardPanel = new JPanel(new GridBagLayout());
        cardPanel.setBackground(UITheme.CARD_BG);
        cardPanel.setBorder(new CompoundBorder(
            new LineBorder(UITheme.BORDER_COLOR, 1, true),
            new EmptyBorder(24, 32, 24, 32)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        JLabel lblOld = new JLabel("Current Password");
        lblOld.setFont(UITheme.FONT_BOLD);
        lblOld.setForeground(UITheme.TEXT_DARK);
        gbc.gridy = 0;
        cardPanel.add(lblOld, gbc);

        oldpf = new JPasswordField(20);
        UITheme.stylePasswordField(oldpf);
        gbc.gridy = 1;
        cardPanel.add(oldpf, gbc);

        JLabel lblNew = new JLabel("New Password");
        lblNew.setFont(UITheme.FONT_BOLD);
        lblNew.setForeground(UITheme.TEXT_DARK);
        gbc.gridy = 2;
        cardPanel.add(lblNew, gbc);

        newpf = new JPasswordField(20);
        UITheme.stylePasswordField(newpf);
        gbc.gridy = 3;
        cardPanel.add(newpf, gbc);

        JLabel lblConfirm = new JLabel("Confirm New Password");
        lblConfirm.setFont(UITheme.FONT_BOLD);
        lblConfirm.setForeground(UITheme.TEXT_DARK);
        gbc.gridy = 4;
        cardPanel.add(lblConfirm, gbc);

        confirmpf = new JPasswordField(20);
        UITheme.stylePasswordField(confirmpf);
        gbc.gridy = 5;
        cardPanel.add(confirmpf, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonPanel.setOpaque(false);

        btnBack = new JButton("Back");
        UITheme.styleSecondaryButton(btnBack);
        btnBack.addActionListener(e -> {
            dispose();
            Adminhome obj = new Adminhome();
            obj.setVisible(true);
        });

        btnChange = new JButton("Update Password");
        UITheme.stylePrimaryButton(btnChange);
        btnChange.addActionListener(e -> performChangePassword());

        buttonPanel.add(btnBack);
        buttonPanel.add(btnChange);

        gbc.gridy = 6;
        gbc.insets = new Insets(20, 8, 8, 8);
        cardPanel.add(buttonPanel, gbc);

        JPanel outerWrapper = new JPanel(new GridBagLayout());
        outerWrapper.setBackground(UITheme.BG_LIGHT);
        outerWrapper.add(cardPanel);

        getContentPane().add(outerWrapper, BorderLayout.CENTER);
    }

    private void performChangePassword() {
        String oldpass = new String(oldpf.getPassword());
        String newpass = new String(newpf.getPassword());
        String confirmpass = new String(confirmpf.getPassword());

        if (oldpass.equals(newpass)) {
            JOptionPane.showMessageDialog(this, "Old password cannot be the same as new password", "Notice", JOptionPane.WARNING_MESSAGE);
        } else if (newpass.equals(confirmpass) && !newpass.equals(oldpass)) {
            int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to change password?",
                "Confirm Password Change",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
            );
            if (choice == JOptionPane.YES_OPTION) {
                String ans = myclient.changepass(newpass, oldpass);
                if ("success".equalsIgnoreCase(ans)) {
                    JOptionPane.showMessageDialog(this, "Password changed successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    dispose();
                    Adminlogin obj = new Adminlogin();
                    obj.setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid current password", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            if (!newpass.equals(confirmpass)) {
                JOptionPane.showMessageDialog(this, "New password does not match confirm password", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String args[]) {
        SwingUtilities.invokeLater(() -> new changepassword().setVisible(true));
    }
}
