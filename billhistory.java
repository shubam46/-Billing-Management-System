import java.awt.*;
import java.util.ArrayList;
import java.util.StringTokenizer;
import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.AbstractTableModel;

public class billhistory extends javax.swing.JFrame {

    private ArrayList<booking> al;
    private MyTableModel tm;

    private ArrayList<bookingdetail> al2;
    private MyTableModel2 tm2;

    private JTable table1;
    private JTable table2;
    private JButton btnFetch;
    private JButton btnBack;

    public billhistory() {
        UITheme.applyGlobalDefaults();
        al = new ArrayList<>();
        tm = new MyTableModel();

        al2 = new ArrayList<>();
        tm2 = new MyTableModel2();

        initComponents();
        setTitle("Billing System - Bill History & Transaction Logs");
        setSize(1060, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        table1.setModel(tm);
        table2.setModel(tm2);

        getdata();
    }

    public void getdata() {
        al.clear();
        String ans = myclient.booking();
        if (ans != null && !ans.trim().isEmpty()) {
            StringTokenizer st = new StringTokenizer(ans, "$");
            while (st.hasMoreTokens()) {
                StringTokenizer st2 = new StringTokenizer(st.nextToken(), ";;");
                if (st2.countTokens() >= 4) {
                    String id = st2.nextToken();
                    String num = st2.nextToken();
                    String type = st2.nextToken();
                    String total = st2.nextToken();
                    al.add(new booking(id, num, type, total));
                }
            }
        }
        tm.fireTableDataChanged();
    }

    class MyTableModel extends AbstractTableModel {
        private final String[] cols = {"Bill ID", "Customer Name / Mobile", "Payment Mode", "Total Amount"};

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
            booking obj = al.get(i);
            switch (j) {
                case 0: return obj.id;
                case 1: return obj.name;
                case 2: return obj.type;
                case 3: return obj.total;
                default: return null;
            }
        }
    }

    class MyTableModel2 extends AbstractTableModel {
        private final String[] cols = {"Item Name", "Price", "Quantity"};

        @Override
        public int getRowCount() {
            return al2.size();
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
            bookingdetail obj = al2.get(i);
            switch (j) {
                case 0: return obj.name;
                case 1: return obj.price;
                case 2: return obj.quantity;
                default: return null;
            }
        }
    }

    private void initComponents() {
        getContentPane().setBackground(UITheme.BG_LIGHT);
        getContentPane().setLayout(new BorderLayout());

        JPanel headerPanel = UITheme.createHeaderPanel(
            "Bill History",
            "View past billing records and detailed itemized receipts"
        );
        getContentPane().add(headerPanel, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        contentPanel.setBackground(UITheme.BG_LIGHT);
        contentPanel.setBorder(new EmptyBorder(16, 20, 16, 20));

        JPanel cardLeft = new JPanel(new BorderLayout(0, 10));
        cardLeft.setBackground(UITheme.CARD_BG);
        cardLeft.setBorder(new CompoundBorder(
            new LineBorder(UITheme.BORDER_COLOR, 1, true),
            new EmptyBorder(14, 14, 14, 14)
        ));

        JLabel lblLeftTitle = new JLabel("All Transactions");
        lblLeftTitle.setFont(UITheme.FONT_HEADER);
        lblLeftTitle.setForeground(UITheme.PRIMARY);

        table1 = new JTable();
        UITheme.styleTable(table1);
        JScrollPane sp1 = new JScrollPane(table1);
        sp1.setBorder(new LineBorder(UITheme.BORDER_COLOR, 1, true));

        JPanel leftFooter = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        leftFooter.setOpaque(false);

        btnBack = new JButton("Back");
        UITheme.styleSecondaryButton(btnBack);
        btnBack.addActionListener(e -> {
            dispose();
            Adminhome obj = new Adminhome();
            obj.setVisible(true);
        });

        btnFetch = new JButton("View Item Details");
        UITheme.stylePrimaryButton(btnFetch);
        btnFetch.addActionListener(e -> fetchBillDetails());

        leftFooter.add(btnBack);
        leftFooter.add(btnFetch);

        cardLeft.add(lblLeftTitle, BorderLayout.NORTH);
        cardLeft.add(sp1, BorderLayout.CENTER);
        cardLeft.add(leftFooter, BorderLayout.SOUTH);

        JPanel cardRight = new JPanel(new BorderLayout(0, 10));
        cardRight.setBackground(UITheme.CARD_BG);
        cardRight.setBorder(new CompoundBorder(
            new LineBorder(UITheme.BORDER_COLOR, 1, true),
            new EmptyBorder(14, 14, 14, 14)
        ));

        JLabel lblRightTitle = new JLabel("Itemized Receipt Details");
        lblRightTitle.setFont(UITheme.FONT_HEADER);
        lblRightTitle.setForeground(UITheme.TEXT_DARK);

        table2 = new JTable();
        UITheme.styleTable(table2);
        JScrollPane sp2 = new JScrollPane(table2);
        sp2.setBorder(new LineBorder(UITheme.BORDER_COLOR, 1, true));

        cardRight.add(lblRightTitle, BorderLayout.NORTH);
        cardRight.add(sp2, BorderLayout.CENTER);

        contentPanel.add(cardLeft);
        contentPanel.add(cardRight);

        getContentPane().add(contentPanel, BorderLayout.CENTER);
    }

    private void fetchBillDetails() {
        al2.clear();
        int row = table1.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a bill record from the left table first", "Notice", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String val = (String) table1.getValueAt(row, 0);
        String ans = myclient.bookingdetail(val);
        if (ans != null && !ans.trim().isEmpty()) {
            StringTokenizer st = new StringTokenizer(ans, "$");
            while (st.hasMoreTokens()) {
                StringTokenizer st2 = new StringTokenizer(st.nextToken(), ";;");
                if (st2.countTokens() >= 3) {
                    String name = st2.nextToken();
                    String quantity = st2.nextToken();
                    String price = st2.nextToken();
                    al2.add(new bookingdetail(name, quantity, price));
                }
            }
        }
        tm2.fireTableDataChanged();
    }

    public static void main(String args[]) {
        SwingUtilities.invokeLater(() -> new billhistory().setVisible(true));
    }
}
