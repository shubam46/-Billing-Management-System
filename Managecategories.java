import java.awt.*;
import java.io.File;
import java.util.ArrayList;
import java.util.StringTokenizer;
import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.AbstractTableModel;

public class Managecategories extends javax.swing.JFrame {

    private ArrayList<Categories> al;
    private MyTableModel tm;

    private JTextField txtName;
    private JTextArea txtDesc;
    private JLabel lblImagePreview;
    private JTable table;
    private File selectedFile;

    private JButton btnChoosePhoto;
    private JButton btnAdd;
    private JButton btnDelete;
    private JButton btnBack;

    public Managecategories() {
        UITheme.applyGlobalDefaults();
        al = new ArrayList<>();
        tm = new MyTableModel();
        initComponents();
        setTitle("Billing System - Manage Categories");
        setSize(980, 640);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        getcat();
    }

    public void getcat() {
        al.clear();
        String ans = myclient.getcategory();
        if (ans != null && !ans.trim().isEmpty()) {
            StringTokenizer st = new StringTokenizer(ans, "$");
            while (st.hasMoreTokens()) {
                StringTokenizer st2 = new StringTokenizer(st.nextToken(), ";;");
                if (st2.countTokens() >= 3) {
                    String name = st2.nextToken();
                    String desc = st2.nextToken();
                    String photo = st2.nextToken();
                    al.add(new Categories(name, desc, photo));
                }
            }
        }
        tm.fireTableDataChanged();
    }

    class MyTableModel extends AbstractTableModel {
        private final String[] columnNames = {"Name", "Description", "Photo Path"};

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
            Categories cat = al.get(row);
            switch (col) {
                case 0: return cat.name;
                case 1: return cat.desc;
                case 2: return cat.photo;
                default: return null;
            }
        }
    }

    private void initComponents() {
        getContentPane().setBackground(UITheme.BG_LIGHT);
        getContentPane().setLayout(new BorderLayout());

        JPanel headerPanel = UITheme.createHeaderPanel(
            "Manage Categories",
            "Add, view, and remove product categories for your inventory"
        );
        getContentPane().add(headerPanel, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        contentPanel.setBackground(UITheme.BG_LIGHT);
        contentPanel.setBorder(new EmptyBorder(20, 24, 20, 24));

        JPanel formCard = new JPanel(new GridBagLayout());
        formCard.setBackground(UITheme.CARD_BG);
        formCard.setBorder(new CompoundBorder(
            new LineBorder(UITheme.BORDER_COLOR, 1, true),
            new EmptyBorder(20, 24, 20, 24)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        JLabel lblFormTitle = new JLabel("Add New Category");
        lblFormTitle.setFont(UITheme.FONT_HEADER);
        lblFormTitle.setForeground(UITheme.PRIMARY);
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        formCard.add(lblFormTitle, gbc);

        gbc.gridwidth = 1;

        JLabel lblName = new JLabel("Category Name");
        lblName.setFont(UITheme.FONT_BOLD);
        gbc.gridy = 1;
        gbc.gridx = 0;
        formCard.add(lblName, gbc);

        txtName = new JTextField(15);
        UITheme.styleTextField(txtName);
        gbc.gridy = 2;
        formCard.add(txtName, gbc);

        JLabel lblDesc = new JLabel("Description");
        lblDesc.setFont(UITheme.FONT_BOLD);
        gbc.gridy = 3;
        formCard.add(lblDesc, gbc);

        txtDesc = new JTextArea(3, 15);
        txtDesc.setFont(UITheme.FONT_REGULAR);
        txtDesc.setLineWrap(true);
        txtDesc.setWrapStyleWord(true);
        JScrollPane spDesc = new JScrollPane(txtDesc);
        spDesc.setBorder(new LineBorder(UITheme.BORDER_COLOR, 1, true));
        gbc.gridy = 4;
        formCard.add(spDesc, gbc);

        JLabel lblPhoto = new JLabel("Category Image");
        lblPhoto.setFont(UITheme.FONT_BOLD);
        gbc.gridy = 5;
        formCard.add(lblPhoto, gbc);

        JPanel photoRow = new JPanel(new BorderLayout(10, 0));
        photoRow.setOpaque(false);

        lblImagePreview = new JLabel("No Image", SwingConstants.CENTER);
        lblImagePreview.setPreferredSize(new Dimension(100, 80));
        lblImagePreview.setBorder(new LineBorder(UITheme.BORDER_COLOR, 1, true));
        lblImagePreview.setFont(UITheme.FONT_SUBTITLE);
        lblImagePreview.setForeground(UITheme.TEXT_MUTED);

        btnChoosePhoto = new JButton("Browse...");
        UITheme.styleSecondaryButton(btnChoosePhoto);
        btnChoosePhoto.addActionListener(e -> chooseImage());

        photoRow.add(lblImagePreview, BorderLayout.CENTER);
        photoRow.add(btnChoosePhoto, BorderLayout.EAST);

        gbc.gridy = 6;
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

        btnAdd = new JButton("Add Category");
        UITheme.stylePrimaryButton(btnAdd);
        btnAdd.addActionListener(e -> addCategory());

        actionRow.add(btnBack);
        actionRow.add(btnAdd);

        gbc.gridy = 7;
        gbc.insets = new Insets(16, 6, 6, 6);
        formCard.add(actionRow, gbc);

        JPanel tableCard = new JPanel(new BorderLayout(0, 10));
        tableCard.setBackground(UITheme.CARD_BG);
        tableCard.setBorder(new CompoundBorder(
            new LineBorder(UITheme.BORDER_COLOR, 1, true),
            new EmptyBorder(16, 16, 16, 16)
        ));

        table = new JTable(tm);
        UITheme.styleTable(table);
        JScrollPane spTable = new JScrollPane(table);
        spTable.setBorder(new LineBorder(UITheme.BORDER_COLOR, 1, true));

        JPanel tableHeaderPanel = new JPanel(new BorderLayout());
        tableHeaderPanel.setOpaque(false);

        JLabel lblTableTitle = new JLabel("Existing Categories");
        lblTableTitle.setFont(UITheme.FONT_HEADER);
        lblTableTitle.setForeground(UITheme.TEXT_DARK);

        btnDelete = new JButton("Delete Selected");
        UITheme.styleDangerButton(btnDelete);
        btnDelete.addActionListener(e -> deleteSelectedCategory());

        tableHeaderPanel.add(lblTableTitle, BorderLayout.WEST);
        tableHeaderPanel.add(btnDelete, BorderLayout.EAST);

        tableCard.add(tableHeaderPanel, BorderLayout.NORTH);
        tableCard.add(spTable, BorderLayout.CENTER);

        contentPanel.add(formCard);
        contentPanel.add(tableCard);

        getContentPane().add(contentPanel, BorderLayout.CENTER);
    }

    private void chooseImage() {
        JFileChooser jfc = new JFileChooser();
        int ans = jfc.showOpenDialog(this);
        if (ans == JFileChooser.APPROVE_OPTION) {
            selectedFile = jfc.getSelectedFile();
            ImageIcon ic = new ImageIcon(selectedFile.getPath());
            Image img = ic.getImage().getScaledInstance(
                Math.max(100, lblImagePreview.getWidth()),
                Math.max(80, lblImagePreview.getHeight()),
                Image.SCALE_SMOOTH
            );
            lblImagePreview.setIcon(new ImageIcon(img));
            lblImagePreview.setText("");
        }
    }

    private void addCategory() {
        String name = txtName.getText().trim();
        String desc = txtDesc.getText().trim();

        if (name.isEmpty() || desc.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all required fields", "Notice", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String ans = myclient.addcategory(name, desc, selectedFile);
        if ("success".equalsIgnoreCase(ans)) {
            JOptionPane.showMessageDialog(this, "Category added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            if (selectedFile != null) {
                al.add(new Categories(name, desc, selectedFile.getPath()));
            } else {
                al.add(new Categories(name, desc, ""));
            }
            tm.fireTableDataChanged();
            getcat();
        } else if ("fails".equalsIgnoreCase(ans)) {
            JOptionPane.showMessageDialog(this, "Category already exists", "Duplicate Error", JOptionPane.ERROR_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Error adding category", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteSelectedCategory() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a category to delete from the table", "Notice", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String name = (String) table.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete category: " + name + "?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            String ans = myclient.delcat(name);
            if ("success".equalsIgnoreCase(ans)) {
                JOptionPane.showMessageDialog(this, "Category deleted successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                getcat();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete category", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String args[]) {
        SwingUtilities.invokeLater(() -> new Managecategories().setVisible(true));
    }
}
