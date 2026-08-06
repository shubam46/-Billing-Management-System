import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

public class UITheme {

    // Rich Dark High-Contrast Color Palette
    public static final Color PRIMARY = new Color(30, 58, 138);        // Deep Navy Blue (#1E3A8A)
    public static final Color PRIMARY_HOVER = new Color(23, 37, 84);   // Ultra Dark Navy (#172554)
    public static final Color SECONDARY = new Color(51, 65, 85);       // Dark Slate Gray (#334155)
    public static final Color ACCENT = new Color(6, 95, 70);           // Deep Emerald (#065F46)
    public static final Color DANGER = new Color(153, 27, 27);         // Deep Red (#991B1B)
    public static final Color BG_LIGHT = new Color(241, 245, 249);     // Off-white slate (#F1F5F9)
    public static final Color CARD_BG = new Color(255, 255, 255);      // Pure White
    public static final Color TEXT_DARK = new Color(15, 23, 42);       // Deep Charcoal Black (#0F172A)
    public static final Color TEXT_MUTED = new Color(30, 41, 59);      // Slate Black (#1E293B)
    public static final Color BORDER_COLOR = new Color(148, 163, 184); // Slate Border (#94A3B8)

    // Typography
    public static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 22);
    public static final Font FONT_SUBTITLE = new Font("Segoe UI", Font.BOLD, 13);
    public static final Font FONT_HEADER = new Font("Segoe UI", Font.BOLD, 15);
    public static final Font FONT_BOLD = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font FONT_REGULAR = new Font("Segoe UI", Font.BOLD, 13);

    public static void applyGlobalDefaults() {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {}
    }

    public static void styleButton(JButton btn, Color bg, Color fg) {
        btn.setFont(FONT_BOLD);
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(true);
        btn.setBorder(new CompoundBorder(
            new LineBorder(bg.darker(), 2, true),
            new EmptyBorder(10, 20, 10, 20)
        ));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        Color hoverBg = bg.darker();
        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (btn.isEnabled()) btn.setBackground(hoverBg);
            }
            @Override
            public void mouseExited(MouseEvent e) {
                if (btn.isEnabled()) btn.setBackground(bg);
            }
        });
    }

    public static void stylePrimaryButton(JButton btn) {
        styleButton(btn, PRIMARY, Color.WHITE);
    }

    public static void styleSecondaryButton(JButton btn) {
        styleButton(btn, SECONDARY, Color.WHITE);
    }

    public static void styleDangerButton(JButton btn) {
        styleButton(btn, DANGER, Color.WHITE);
    }

    public static void styleSuccessButton(JButton btn) {
        styleButton(btn, ACCENT, Color.WHITE);
    }

    public static void styleTextField(JTextField tf) {
        tf.setFont(FONT_BOLD);
        tf.setForeground(TEXT_DARK);
        tf.setBackground(CARD_BG);
        tf.setBorder(new CompoundBorder(
            new LineBorder(BORDER_COLOR, 2, true),
            new EmptyBorder(8, 12, 8, 12)
        ));
    }

    public static void stylePasswordField(JPasswordField pf) {
        pf.setFont(FONT_BOLD);
        pf.setForeground(TEXT_DARK);
        pf.setBackground(CARD_BG);
        pf.setBorder(new CompoundBorder(
            new LineBorder(BORDER_COLOR, 2, true),
            new EmptyBorder(8, 12, 8, 12)
        ));
    }

    public static void styleTable(JTable table) {
        table.setFont(FONT_BOLD);
        table.setForeground(TEXT_DARK);
        table.setRowHeight(34);
        table.setGridColor(BORDER_COLOR);
        table.setSelectionBackground(new Color(191, 219, 254)); // Soft Blue Selection
        table.setSelectionForeground(TEXT_DARK);

        JTableHeader header = table.getTableHeader();
        header.setFont(FONT_HEADER);
        header.setBackground(PRIMARY);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 38));

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.LEFT);
        centerRenderer.setForeground(TEXT_DARK);
        table.setDefaultRenderer(Object.class, centerRenderer);
    }

    public static JPanel createHeaderPanel(String titleText, String subtitleText) {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(PRIMARY);
        headerPanel.setBorder(new EmptyBorder(16, 24, 16, 24));

        JLabel titleLabel = new JLabel(titleText);
        titleLabel.setFont(FONT_TITLE);
        titleLabel.setForeground(Color.WHITE);

        JLabel subtitleLabel = new JLabel(subtitleText);
        subtitleLabel.setFont(FONT_SUBTITLE);
        subtitleLabel.setForeground(new Color(241, 245, 249));

        headerPanel.add(titleLabel, BorderLayout.NORTH);
        headerPanel.add(subtitleLabel, BorderLayout.SOUTH);

        return headerPanel;
    }
}