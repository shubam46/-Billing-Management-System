import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.StringTokenizer;
import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.AbstractTableModel;

public class Generatebill extends javax.swing.JFrame {

    private ArrayList<cart> al;
    private MyTableModel tm;

    private JPanel jp1;
    private JPanel jp2;
    private JTable table;
    private JLabel lblTotalValue;
    private JButton btnSettleBill;
    private JButton btnDeleteCartItem;
    private JButton btnBack;

    private int total = 0;

    public Generatebill() {
        UITheme.applyGlobalDefaults();
        al = new ArrayList<>();
        tm = new MyTableModel();
        initComponents();
        setTitle("Billing System - Point of Sale & Bill Generation");
        setSize(1240, 680);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        table.setModel(tm);

        getcat();
    }

    public void getcat() {
        jp1.removeAll();
        int y = 10;
        String ans = myclient.getcategory();
        if (ans != null && !ans.trim().isEmpty()) {
            StringTokenizer st = new StringTokenizer(ans, "$");
            while (st.hasMoreTokens()) {
                StringTokenizer st2 = new StringTokenizer(st.nextToken(), ";;");
                if (st2.hasMoreTokens()) {
                    String name = st2.nextToken();
                    String desc = st2.hasMoreTokens() ? st2.nextToken() : "";
                    String photo = st2.hasMoreTokens() ? st2.nextToken() : "";

                    JButton bt = new JButton(name);
                    bt.setBounds(15, y, 230, 90);
                    y += 105;

                    UITheme.stylePrimaryButton(bt);
                    bt.setHorizontalTextPosition(SwingConstants.CENTER);
                    bt.setVerticalTextPosition(SwingConstants.BOTTOM);

                    if (photo != null && !photo.isEmpty()) {
                        try {
                            ImageIcon ic = new ImageIcon(photo);
                            Image ic1 = ic.getImage().getScaledInstance(180, 50, Image.SCALE_SMOOTH);
                            bt.setIcon(new ImageIcon(ic1));
                        } catch (Exception ignored) {}
                    }

                    bt.addActionListener(e -> getproducts(name));
                    jp1.add(bt);
                }
            }
        }
        jp1.repaint();
        jp1.revalidate();
        jp1.setPreferredSize(new Dimension(260, y));
    }

    public void getproducts(String name) {
        jp2.removeAll();
        int y = 10;
        String ans = myclient.getproductbill(name);
        if (ans != null && !ans.trim().isEmpty()) {
            StringTokenizer st = new StringTokenizer(ans, "$");
            while (st.hasMoreTokens()) {
                StringTokenizer st2 = new StringTokenizer(st.nextToken(), ";;");
                if (st2.countTokens() >= 5) {
                    String Name = st2.nextToken();
                    String Price = st2.nextToken();
                    String Qty = st2.nextToken();
                    String Photo = st2.nextToken();
                    int id = Integer.parseInt(st2.nextToken());

                    JButton bt = new JButton(Name + " (" + Price + ")");
                    bt.setBounds(15, y, 230, 90);
                    y += 105;

                    UITheme.styleSuccessButton(bt);
                    bt.setHorizontalTextPosition(SwingConstants.CENTER);
                    bt.setVerticalTextPosition(SwingConstants.BOTTOM);

                    if (Photo != null && !Photo.isEmpty()) {
                        try {
                            ImageIcon ic = new ImageIcon(Photo);
                            Image ic1 = ic.getImage().getScaledInstance(180, 50, Image.SCALE_SMOOTH);
                            bt.setIcon(new ImageIcon(ic1));
                        } catch (Exception ignored) {}
                    }

                    bt.addActionListener(e -> getcart(id, Qty, Price, Name));
                    jp2.add(bt);
                }
            }
        }
        jp2.repaint();
        jp2.revalidate();
        jp2.setPreferredSize(new Dimension(260, y));
    }

    public void getcart(int id, String Qty, String Price, String Name) {
        int price1 = Integer.parseInt(Price);
        String ans = JOptionPane.showInputDialog(this, "Enter Quantity for " + Name + ":", "1");
        if (ans == null || ans.trim().isEmpty()) return;

        try {
            int qty1 = Integer.parseInt(Qty);
            int qty2 = Integer.parseInt(ans.trim());

            if (qty1 >= qty2) {
                total += price1 * qty2;
                lblTotalValue.setText("Total: ₹ " + total);
                Global.gtotal = total;

                String ans1 = myclient.addcart(id, qty2, price1, Name);
                if ("success".equalsIgnoreCase(ans1)) {
                    al.clear();
                    String ans3 = myclient.getcart();
                    if (ans3 != null && !ans3.trim().isEmpty()) {
                        StringTokenizer st3 = new StringTokenizer(ans3, "$");
                        while (st3.hasMoreTokens()) {
                            StringTokenizer st4 = new StringTokenizer(st3.nextToken(), ";;");
                            if (st4.countTokens() >= 3) {
                                String Name2 = st4.nextToken();
                                int quantity = Integer.parseInt(st4.nextToken());
                                int Price2 = Integer.parseInt(st4.nextToken());
                                al.add(new cart(quantity, Price2, Name2));
                            }
                        }
                    }
                    tm.fireTableDataChanged();
                    JOptionPane.showMessageDialog(this, "Product added to cart successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, ans1, "Notice", JOptionPane.WARNING_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Requested quantity exceeds available stock (" + qty1 + ")", "Out of Stock", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid quantity entered", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    class MyTableModel extends AbstractTableModel {
        private final String[] cols = {"Item Name", "Price", "Qty"};

        @Override
        public int getRowCount() {
            return al.size();
        }

        @Override
        public int getColumnCount() {
            return cols.length;
        }

        @Override
        public String getColumnName(int j) {
            return cols[j];
        }

        @Override
        public Object getValueAt(int i, int j) {
            cart obj = al.get(i);
            switch (j) {
                case 0: return obj.Name;
                case 1: return obj.Price;
                case 2: return obj.quantity;
                default: return null;
            }
        }
    }

    private void initComponents() {
        getContentPane().setBackground(UITheme.BG_LIGHT);
        getContentPane().setLayout(new BorderLayout());

        JPanel headerPanel = UITheme.createHeaderPanel(
            "Point of Sale & Billing",
            "Select category -> Select product -> Add to Cart & Settle Bill"
        );
        getContentPane().add(headerPanel, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel(new GridLayout(1, 3, 16, 0));
        mainPanel.setBackground(UITheme.BG_LIGHT);
        mainPanel.setBorder(new EmptyBorder(16, 20, 16, 20));

        JPanel cardCat = new JPanel(new BorderLayout(0, 10));
        cardCat.setBackground(UITheme.CARD_BG);
        cardCat.setBorder(new CompoundBorder(
            new LineBorder(UITheme.BORDER_COLOR, 1, true),
            new EmptyBorder(12, 12, 12, 12)
        ));
        JLabel lblCatTitle = new JLabel("1. Select Category");
        lblCatTitle.setFont(UITheme.FONT_HEADER);
        lblCatTitle.setForeground(UITheme.PRIMARY);
        cardCat.add(lblCatTitle, BorderLayout.NORTH);

        jp1 = new JPanel(null);
        jp1.setBackground(UITheme.CARD_BG);
        JScrollPane sp1 = new JScrollPane(jp1);
        sp1.setBorder(BorderFactory.createEmptyBorder());
        cardCat.add(sp1, BorderLayout.CENTER);

        JPanel cardProd = new JPanel(new BorderLayout(0, 10));
        cardProd.setBackground(UITheme.CARD_BG);
        cardProd.setBorder(new CompoundBorder(
            new LineBorder(UITheme.BORDER_COLOR, 1, true),
            new EmptyBorder(12, 12, 12, 12)
        ));
        JLabel lblProdTitle = new JLabel("2. Select Product");
        lblProdTitle.setFont(UITheme.FONT_HEADER);
        lblProdTitle.setForeground(UITheme.PRIMARY);
        cardProd.add(lblProdTitle, BorderLayout.NORTH);

        jp2 = new JPanel(null);
        jp2.setBackground(UITheme.CARD_BG);
        JScrollPane sp2 = new JScrollPane(jp2);
        sp2.setBorder(BorderFactory.createEmptyBorder());
        cardProd.add(sp2, BorderLayout.CENTER);

        JPanel cardCart = new JPanel(new BorderLayout(0, 10));
        cardCart.setBackground(UITheme.CARD_BG);
        cardCart.setBorder(new CompoundBorder(
            new LineBorder(UITheme.BORDER_COLOR, 1, true),
            new EmptyBorder(12, 12, 12, 12)
        ));
        JLabel lblCartTitle = new JLabel("3. Billing Cart Summary");
        lblCartTitle.setFont(UITheme.FONT_HEADER);
        lblCartTitle.setForeground(UITheme.PRIMARY);
        cardCart.add(lblCartTitle, BorderLayout.NORTH);

        table = new JTable(tm);
        UITheme.styleTable(table);
        JScrollPane spTable = new JScrollPane(table);
        spTable.setBorder(new LineBorder(UITheme.BORDER_COLOR, 1, true));
        cardCart.add(spTable, BorderLayout.CENTER);

        JPanel cartFooter = new JPanel(new BorderLayout(10, 10));
        cartFooter.setOpaque(false);

        lblTotalValue = new JLabel("Total: ₹ 0", SwingConstants.RIGHT);
        lblTotalValue.setFont(UITheme.FONT_TITLE);
        lblTotalValue.setForeground(UITheme.ACCENT);

        JPanel btnBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        btnBar.setOpaque(false);

        btnBack = new JButton("Back");
        UITheme.styleSecondaryButton(btnBack);
        btnBack.addActionListener(e -> {
            dispose();
            Adminhome obj = new Adminhome();
            obj.setVisible(true);
        });

        btnSettleBill = new JButton("Settle Bill");
        UITheme.stylePrimaryButton(btnSettleBill);
        btnSettleBill.addActionListener(e -> {
            Settlebill obj = new Settlebill();
            obj.setVisible(true);
        });

        btnBar.add(btnBack);
        btnBar.add(btnSettleBill);

        cartFooter.add(lblTotalValue, BorderLayout.NORTH);
        cartFooter.add(btnBar, BorderLayout.SOUTH);

        cardCart.add(cartFooter, BorderLayout.SOUTH);

        mainPanel.add(cardCat);
        mainPanel.add(cardProd);
        mainPanel.add(cardCart);

        getContentPane().add(mainPanel, BorderLayout.CENTER);
    }

    public static void main(String args[]) {
        SwingUtilities.invokeLater(() -> new Generatebill().setVisible(true));
    }
}
