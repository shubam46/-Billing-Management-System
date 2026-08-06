import java.awt.*;
import java.io.File;
import java.util.ArrayList;
import java.util.StringTokenizer;
import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.AbstractTableModel;

public class Manageproducts extends javax.swing.JFrame {

    private ArrayList<Products> al;
    private MyTableModel tm;

    private JTextField txtName;
    private JComboBox<String> cbCategory;
    private JTextArea txtDesc;
    private JTextField txtPrice;
    private JTextField txtQty;
    private JLabel lblImagePreview;
    private JTable table;
    private File selectedFile;

    private JButton btnChoosePhoto;
    private JButton btnAddProduct;
    private JButton btnQtyMinus;
    private JButton btnQtyPlus;
    private JButton btnBack;

    private int quantity = 0;

    public Manageproducts() {
        UITheme.applyGlobalDefaults();
        al = new ArrayList<>();
        tm = new MyTableModel();
        initComponents();
        setTitle("Billing System - Manage Products");
        setSize(1100, 680);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        getcat();
        getproducts();
    }

    public void getcat() {
        cbCategory.removeAllItems();
        cbCategory.addItem("Select Category");
        String ans = myclient.getcategory();
        if (ans != null && !ans.trim().isEmpty()) {
            StringTokenizer st = new StringTokenizer(ans, "$");
            while (st.hasMoreTokens()) {
                StringTokenizer st2 = new StringTokenizer(st.nextToken(), ";;");
                if (st2.hasMoreTokens()) {
                    String name = st2.nextToken();
                    cbCategory.addItem(name);
                }
            }
        }
    }

    public void getproducts() {
        al.clear();
        String ans = myclient.getproduct();
        if (ans != null && !ans.trim().isEmpty()) {
            StringTokenizer st = new StringTokenizer(ans, "$");
            while (st.hasMoreTokens()) {
                StringTokenizer st2 = new StringTokenizer(st.nextToken(), ";;");
                if (st2.countTokens() >= 6) {
                    String name = st2.nextToken();
                    String catid = st2.nextToken();
                    String desc = st2.nextToken();
                    String price = st2.nextToken();
                    String qty = st2.nextToken();
                    String photo = st2.nextToken();
                    al.add(new Products(name, catid, desc, price, qty, photo));
                }
            }
        }
        tm.fireTableDataChanged();
    }

    class MyTableModel extends AbstractTableModel {
        private final String[] columnNames = {"Product Name", "Category", "Description", "Price", "Qty", "Photo Path"};

        @Override
        public int getRowCount() {
            return al.size();
        }

        @Override
        public int getColumnCount() {
            return columnNames.length;
        }

        @Override
        public String getColumnName(int col) {
            return columnNames[col];
        }

        @Override
        public Object getValueAt(int row, int col) {
            Products p = al.get(row);
            switch (col) {
                case 0: return p.Name;
                case 1: return p.Catid;
                case 2: return p.Desc;
                case 3: return p.Price;
                case 4: return p.Qty;
                case 5: return p.Photo;
                default: return null;
            }
        }
    }

    private void initComponents() {
        getContentPane().setBackground(UITheme.BG_LIGHT);
        getContentPane().setLayout(new BorderLayout());

        JPanel headerPanel = UITheme.createHeaderPanel(
            "Manage Products",
            "Add new store items, set stock quantities, prices, and preview inventory"
        );
        getContentPane().add(headerPanel, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel(new BorderLayout(20, 0));
        contentPanel.setBackground(UITheme.BG_LIGHT);
        contentPanel.setBorder(new EmptyBorder(16, 20, 16, 20));

        JPanel formCard = new JPanel(new GridBagLayout());
        formCard.setBackground(UITheme.CARD_BG);
        formCard.setBorder(new CompoundBorder(
            new LineBorder(UITheme.BORDER_COLOR, 1, true),
            new EmptyBorder(16, 20, 16, 20)
        ));
        formCard.setPreferredSize(new Dimension(440, 520));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        JLabel lblFormTitle = new JLabel("Add New Product");
        lblFormTitle.setFont(UITheme.FONT_HEADER);
        lblFormTitle.setForeground(UITheme.PRIMARY);
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        formCard.add(lblFormTitle, gbc);

        gbc.gridwidth = 1;

        JLabel lblName = new JLabel("Product Name");
        lblName.setFont(UITheme.FONT_BOLD);
        gbc.gridy = 1;
        formCard.add(lblName, gbc);

        txtName = new JTextField(15);
        UITheme.styleTextField(txtName);
        gbc.gridy = 2;
        formCard.add(txtName, gbc);

        JLabel lblCategory = new JLabel("Category");
        lblCategory.setFont(UITheme.FONT_BOLD);
        gbc.gridy = 3;
        formCard.add(lblCategory, gbc);

        cbCategory = new JComboBox<>();
        cbCategory.setFont(UITheme.FONT_REGULAR);
        gbc.gridy = 4;
        formCard.add(cbCategory, gbc);

        JLabel lblDesc = new JLabel("Description");
        lblDesc.setFont(UITheme.FONT_BOLD);
        gbc.gridy = 5;
        formCard.add(lblDesc, gbc);

        txtDesc = new JTextArea(2, 15);
        txtDesc.setFont(UITheme.FONT_REGULAR);
        txtDesc.setLineWrap(true);
        txtDesc.setWrapStyleWord(true);
        JScrollPane spDesc = new JScrollPane(txtDesc);
        spDesc.setBorder(new LineBorder(UITheme.BORDER_COLOR, 1, true));
        gbc.gridy = 6;
        formCard.add(spDesc, gbc);

        JLabel lblPrice = new JLabel("Price ($ / ₹)");
        lblPrice.setFont(UITheme.FONT_BOLD);
        gbc.gridy = 7;
        formCard.add(lblPrice, gbc);

        txtPrice = new JTextField(15);
        UITheme.styleTextField(txtPrice);
        gbc.gridy = 8;
        formCard.add(txtPrice, gbc);

        JLabel lblQty = new JLabel("Stock Quantity");
        lblQty.setFont(UITheme.FONT_BOLD);
        gbc.gridy = 9;
        formCard.add(lblQty, gbc);

        JPanel qtyRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        qtyRow.setOpaque(false);

        btnQtyMinus = new JButton("-");
        UITheme.styleSecondaryButton(btnQtyMinus);
        btnQtyMinus.addActionListener(e -> {
            if (quantity > 0) {
                quantity--;
                txtQty.setText(String.valueOf(quantity));
            }
        });

        txtQty = new JTextField("0", 4);
        txtQty.setHorizontalAlignment(JTextField.CENTER);
        UITheme.styleTextField(txtQty);

        btnQtyPlus = new JButton("+");
        UITheme.styleSecondaryButton(btnQtyPlus);
        btnQtyPlus.addActionListener(e -> {
            try {
                quantity = Integer.parseInt(txtQty.getText().trim());
            } catch (Exception ex) {
                quantity = 0;
            }
            quantity++;
            txtQty.setText(String.valueOf(quantity));
        });

        qtyRow.add(btnQtyMinus);
        qtyRow.add(txtQty);
        qtyRow.add(btnQtyPlus);

        gbc.gridy = 10;
        formCard.add(qtyRow, gbc);

        JLabel lblPhoto = new JLabel("Product Photo");
        lblPhoto.setFont(UITheme.FONT_BOLD);
        gbc.gridy = 11;
        formCard.add(lblPhoto, gbc);

        JPanel photoRow = new JPanel(new BorderLayout(10, 0));
        photoRow.setOpaque(false);

        lblImagePreview = new JLabel("No Image", SwingConstants.CENTER);
        lblImagePreview.setPreferredSize(new Dimension(80, 50));
        lblImagePreview.setBorder(new LineBorder(UITheme.BORDER_COLOR, 1, true));
        lblImagePreview.setFont(UITheme.FONT_SUBTITLE);
        lblImagePreview.setForeground(UITheme.TEXT_MUTED);

        btnChoosePhoto = new JButton("Browse...");
        UITheme.styleSecondaryButton(btnChoosePhoto);
        btnChoosePhoto.addActionListener(e -> choosePhoto());

        photoRow.add(lblImagePreview, BorderLayout.CENTER);
        photoRow.add(btnChoosePhoto, BorderLayout.EAST);

        gbc.gridy = 12;
        formCard.add(photoRow, gbc);

        JPanel actionRow = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actionRow.setOpaque(false);

        btnBack = new JButton("Back");
        UITheme.styleSecondaryButton(btnBack);
        btnBack.addActionListener(e -> {
            dispose();
            Adminhome obj = new Adminhome();
            obj.setVisible(true);
        });

        btnAddProduct = new JButton("Add Product");
        UITheme.stylePrimaryButton(btnAddProduct);
        btnAddProduct.addActionListener(e -> addProduct());

        actionRow.add(btnBack);
        actionRow.add(btnAddProduct);

        gbc.gridy = 13;
        gbc.insets = new Insets(14, 5, 5, 5);
        formCard.add(actionRow, gbc);

        JPanel tableCard = new JPanel(new BorderLayout(0, 10));
        tableCard.setBackground(UITheme.CARD_BG);
        tableCard.setBorder(new CompoundBorder(
            new LineBorder(UITheme.BORDER_COLOR, 1, true),
            new EmptyBorder(16, 16, 16, 16)
        ));

        JLabel lblTableTitle = new JLabel("Products Inventory");
        lblTableTitle.setFont(UITheme.FONT_HEADER);
        lblTableTitle.setForeground(UITheme.TEXT_DARK);
        tableCard.add(lblTableTitle, BorderLayout.NORTH);

        table = new JTable(tm);
        UITheme.styleTable(table);
        JScrollPane spTable = new JScrollPane(table);
        spTable.setBorder(new LineBorder(UITheme.BORDER_COLOR, 1, true));
        tableCard.add(spTable, BorderLayout.CENTER);

        contentPanel.add(formCard, BorderLayout.WEST);
        contentPanel.add(tableCard, BorderLayout.CENTER);

        getContentPane().add(contentPanel, BorderLayout.CENTER);
    }

    private void choosePhoto() {
        JFileChooser jfc = new JFileChooser();
        int ans = jfc.showOpenDialog(this);
        if (ans == JFileChooser.APPROVE_OPTION) {
            selectedFile = jfc.getSelectedFile();
            ImageIcon ic = new ImageIcon(selectedFile.getPath());
            Image img = ic.getImage().getScaledInstance(
                Math.max(80, lblImagePreview.getWidth()),
                Math.max(50, lblImagePreview.getHeight()),
                Image.SCALE_SMOOTH
            );
            lblImagePreview.setIcon(new ImageIcon(img));
            lblImagePreview.setText("");
        }
    }

    private void addProduct() {
        String name = txtName.getText().trim();
        String catName = (String) cbCategory.getSelectedItem();
        String desc = txtDesc.getText().trim();
        String price = txtPrice.getText().trim();
        String qty = txtQty.getText().trim();

        if (name.isEmpty() || desc.isEmpty() || price.isEmpty() || selectedFile == null || "Select Category".equals(catName)) {
            JOptionPane.showMessageDialog(this, "Please fill in all required fields and select an image", "Notice", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String ans = myclient.addproduct(name, catName, desc, price, qty, selectedFile);
        if ("success".equalsIgnoreCase(ans)) {
            JOptionPane.showMessageDialog(this, "Product added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            getproducts();
        } else if ("fails".equalsIgnoreCase(ans)) {
            JOptionPane.showMessageDialog(this, "Product already exists", "Duplicate Error", JOptionPane.ERROR_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Error adding product", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String args[]) {
        SwingUtilities.invokeLater(() -> new Manageproducts().setVisible(true));
    }
}
