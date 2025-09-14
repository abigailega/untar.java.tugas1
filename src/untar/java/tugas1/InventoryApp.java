package untar.java.tugas1;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class InventoryApp extends JFrame {
    private JTextField txtCode, txtName, txtQty, txtPrice;
    private JButton btnTambah, btnHapus;
    private JTable table;
    private ProductTableModel tableModel;
    private ArrayList<ProductModel> products;

    public InventoryApp() {
        setTitle("Inventory App (Memory Only)");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Data source
        products = new ArrayList<>();
        tableModel = new ProductTableModel(products);
        table = new JTable(tableModel);

        // Panel input dengan GridBagLayout
        JPanel panelInput = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        JLabel lblCode = new JLabel("Kode:");
        JLabel lblName = new JLabel("Nama:");
        JLabel lblQty = new JLabel("Qty:");
        JLabel lblPrice = new JLabel("Harga:");

        txtCode = new JTextField(15);
        txtName = new JTextField(15);
        txtQty = new JTextField(15);
        txtPrice = new JTextField(15);

        btnTambah = new JButton("Tambah");

        // Baris 0
        gbc.gridx = 0;
        gbc.gridy = 0;
        panelInput.add(lblCode, gbc);
        gbc.gridx = 1;
        panelInput.add(txtCode, gbc);

        // Baris 1
        gbc.gridx = 0;
        gbc.gridy = 1;
        panelInput.add(lblName, gbc);
        gbc.gridx = 1;
        panelInput.add(txtName, gbc);

        // Baris 2
        gbc.gridx = 0;
        gbc.gridy = 2;
        panelInput.add(lblQty, gbc);
        gbc.gridx = 1;
        panelInput.add(txtQty, gbc);

        // Baris 3
        gbc.gridx = 0;
        gbc.gridy = 3;
        panelInput.add(lblPrice, gbc);
        gbc.gridx = 1;
        panelInput.add(txtPrice, gbc);

        // Tombol Tambah (baris 4, spanning 2 kolom)
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panelInput.add(btnTambah, gbc);

        // Tombol Hapus
        btnHapus = new JButton("Hapus Produk Terpilih");

        // Layout utama
        setLayout(new BorderLayout(10, 10));
        add(panelInput, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(btnHapus, BorderLayout.SOUTH);

        // Action listener Tambah
        btnTambah.addActionListener(e -> {
            try {
                String code = txtCode.getText();
                String name = txtName.getText();
                int qty = Integer.parseInt(txtQty.getText());
                double price = Double.parseDouble(txtPrice.getText());

                if (code.isEmpty() || name.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Kode dan Nama tidak boleh kosong!");
                    return;
                }

                ProductModel product = new ProductModel(code, name, qty, price);
                tableModel.addProduct(product);

                txtCode.setText("");
                txtName.setText("");
                txtQty.setText("");
                txtPrice.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Qty dan Harga harus berupa angka!");
            }
        });

        // Action listener Hapus
        btnHapus.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                tableModel.removeProduct(selectedRow);
            } else {
                JOptionPane.showMessageDialog(this, "Pilih produk yang ingin dihapus!");
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new InventoryApp().setVisible(true));
    }
}