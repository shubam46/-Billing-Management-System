import java.awt.*;
import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class Settlebill extends javax.swing.JFrame {

    private JTextField txtCustomer;
    private JComboBox<String> cbPaymentType;
    private JButton btnSettle;
    private JButton btnBack;

    public Settlebill() {
        UITheme.applyGlobalDefaults();
        initComponents();
        setTitle("Billing System - Settle Bill");
        setSize(500, 460);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    private void initComponents() {
        getContentPane().setBackground(UITheme.BG_LIGHT);
        getContentPane().setLayout(new BorderLayout());

        JPanel headerPanel = UITheme.createHeaderPanel(
            "Settle Bill",
            "Enter customer details and select payment method"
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

        JLabel lblCustomer = new JLabel("Customer Name / Phone");
        lblCustomer.setFont(UITheme.FONT_BOLD);
        lblCustomer.setForeground(UITheme.TEXT_DARK);
        gbc.gridy = 0;
        cardPanel.add(lblCustomer, gbc);

        txtCustomer = new JTextField(20);
        UITheme.styleTextField(txtCustomer);
        gbc.gridy = 1;
        cardPanel.add(txtCustomer, gbc);

        JLabel lblType = new JLabel("Payment Method");
        lblType.setFont(UITheme.FONT_BOLD);
        lblType.setForeground(UITheme.TEXT_DARK);
        gbc.gridy = 2;
        cardPanel.add(lblType, gbc);

        cbPaymentType = new JComboBox<>(new String[]{"Select Payment Method", "Cash", "Card", "Online"});
        cbPaymentType.setFont(UITheme.FONT_REGULAR);
        gbc.gridy = 3;
        cardPanel.add(cbPaymentType, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonPanel.setOpaque(false);

        btnBack = new JButton("Back");
        UITheme.styleSecondaryButton(btnBack);
        btnBack.addActionListener(e -> {
            dispose();
            Generatebill obj = new Generatebill();
            obj.setVisible(true);
        });

        btnSettle = new JButton("Settle Payment");
        UITheme.styleSuccessButton(btnSettle);
        btnSettle.addActionListener(e -> performSettle());

        buttonPanel.add(btnBack);
        buttonPanel.add(btnSettle);

        gbc.gridy = 4;
        gbc.insets = new Insets(24, 8, 8, 8);
        cardPanel.add(buttonPanel, gbc);

        JPanel outerWrapper = new JPanel(new GridBagLayout());
        outerWrapper.setBackground(UITheme.BG_LIGHT);
        outerWrapper.add(cardPanel);

        getContentPane().add(outerWrapper, BorderLayout.CENTER);
    }

    private void performSettle() {
        String num = txtCustomer.getText().trim();
        String type = (String) cbPaymentType.getSelectedItem();

        if (num.isEmpty() || "Select Payment Method".equals(type)) {
            JOptionPane.showMessageDialog(this, "Please enter customer info and select a valid payment method", "Notice", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String ans = myclient.pay(num, type);
        if ("success".equalsIgnoreCase(ans)) {
            JOptionPane.showMessageDialog(this, "Bill settled & added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            dispose();
            Generatebill obj = new Generatebill();
            obj.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Server says: " + ans, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String args[]) {
        SwingUtilities.invokeLater(() -> new Settlebill().setVisible(true));
    }
}
