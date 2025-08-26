import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class StockImportUI extends JFrame {
    private JTextField txtMaPhieu, txtNgayNhap, txtSoLuong, txtDonGia, txtTongTien, txtMaNV;
    private JComboBox<String> cbMaSach;
    private JTable table;
    private DefaultTableModel model;
    private List<StockImport> importList = new ArrayList<>();
    private List<Book> allBooks = new ArrayList<>();

    public StockImportUI() {
        setTitle("Quản Lý Nhập Kho");
        setSize(850, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Panel nhập liệu
        JPanel input = new JPanel(new GridLayout(4, 4, 10, 10));
        txtMaPhieu = new JTextField(); txtNgayNhap = new JTextField();
        txtSoLuong = new JTextField(); txtDonGia = new JTextField();
        txtTongTien = new JTextField(); txtMaNV = new JTextField();
        txtTongTien.setEditable(false);

        cbMaSach = new JComboBox<>();

        input.add(new JLabel("Mã phiếu nhập")); input.add(txtMaPhieu);
        input.add(new JLabel("Ngày nhập")); input.add(txtNgayNhap);
        input.add(new JLabel("Mã sách")); input.add(cbMaSach);
        input.add(new JLabel("Số lượng nhập")); input.add(txtSoLuong);
        input.add(new JLabel("Đơn giá nhập")); input.add(txtDonGia);
        input.add(new JLabel("Tổng tiền")); input.add(txtTongTien);
        input.add(new JLabel("Mã nhân viên")); input.add(txtMaNV);
        add(input, BorderLayout.NORTH);

        // Bảng hiển thị
        model = new DefaultTableModel(new String[]{"Mã phiếu", "Ngày", "Mã sách", "Số lượng", "Đơn giá", "Tổng tiền", "Mã NV"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Panel nút
        JPanel btnPanel = new JPanel();
        JButton btnThem = new JButton("Thêm");
        JButton btnSua = new JButton("Sửa");
        JButton btnXoa = new JButton("Xóa");
        JButton btnTim = new JButton("Tìm kiếm");
        JButton btnBack = new JButton("Quay lại");

        btnPanel.add(btnThem); btnPanel.add(btnSua);
        btnPanel.add(btnXoa); btnPanel.add(btnTim);
        btnPanel.add(btnBack);
        add(btnPanel, BorderLayout.SOUTH);

        // Load Book list
        allBooks = BookIO.loadBooks();
        if (allBooks != null) {
            for (Book b : allBooks) {
                cbMaSach.addItem(b.getMaSach());
            }
        }

        // Tự tính tổng tiền khi nhập số lượng hoặc đơn giá
        txtSoLuong.addCaretListener(e -> updateTongTien());
        txtDonGia.addCaretListener(e -> updateTongTien());

        // Chọn dòng để sửa
        table.getSelectionModel().addListSelectionListener(e -> {
            int r = table.getSelectedRow();
            if (r >= 0) {
                txtMaPhieu.setText(model.getValueAt(r, 0).toString());
                txtNgayNhap.setText(model.getValueAt(r, 1).toString());
                cbMaSach.setSelectedItem(model.getValueAt(r, 2).toString());
                txtSoLuong.setText(model.getValueAt(r, 3).toString());
                txtDonGia.setText(model.getValueAt(r, 4).toString());
                txtTongTien.setText(model.getValueAt(r, 5).toString());
                txtMaNV.setText(model.getValueAt(r, 6).toString());
            }
        });

        // Thêm
        btnThem.addActionListener(e -> {
            String maSach = (String) cbMaSach.getSelectedItem();
            int soLuong = Integer.parseInt(txtSoLuong.getText());
            double donGia = Double.parseDouble(txtDonGia.getText());
            double tong = soLuong * donGia;

            // Cập nhật tồn kho
            for (Book b : allBooks) {
                if (b.getMaSach().equals(maSach)) {
                    b.setSoLuong(b.getSoLuong() + soLuong);
                    break;
                }
            }
            BookIO.saveBooks(allBooks);

            StockImport sp = new StockImport(
                txtMaPhieu.getText(), txtNgayNhap.getText(), maSach,
                soLuong, donGia, tong, txtMaNV.getText()
            );
            importList.add(sp);
            StockImportIO.save(importList);

            model.addRow(new Object[]{
                sp.getMaPhieu(), sp.getNgayNhap(), sp.getMaSach(),
                sp.getSoLuong(), sp.getDonGia(), sp.getTongTien(), sp.getMaNV()
            });
        });

        // Sửa
        btnSua.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r >= 0) {
                StockImport sp = new StockImport(
                    txtMaPhieu.getText(), txtNgayNhap.getText(), (String) cbMaSach.getSelectedItem(),
                    Integer.parseInt(txtSoLuong.getText()),
                    Double.parseDouble(txtDonGia.getText()),
                    Double.parseDouble(txtTongTien.getText()),
                    txtMaNV.getText()
                );
                importList.set(r, sp);
                StockImportIO.save(importList);

                model.setValueAt(sp.getMaPhieu(), r, 0);
                model.setValueAt(sp.getNgayNhap(), r, 1);
                model.setValueAt(sp.getMaSach(), r, 2);
                model.setValueAt(sp.getSoLuong(), r, 3);
                model.setValueAt(sp.getDonGia(), r, 4);
                model.setValueAt(sp.getTongTien(), r, 5);
                model.setValueAt(sp.getMaNV(), r, 6);
            }
        });

        // Xóa
        btnXoa.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r >= 0) {
                importList.remove(r);
                model.removeRow(r);
                StockImportIO.save(importList);
            }
        });

        // Tìm
        btnTim.addActionListener(e -> {
            String keyword = JOptionPane.showInputDialog(this, "Nhập mã phiếu cần tìm:");
            if (keyword == null || keyword.trim().isEmpty()) return;

            for (int i = 0; i < model.getRowCount(); i++) {
                if (model.getValueAt(i, 0).toString().equalsIgnoreCase(keyword.trim())) {
                    table.setRowSelectionInterval(i, i);
                    table.scrollRectToVisible(table.getCellRect(i, 0, true));
                    return;
                }
            }

            JOptionPane.showMessageDialog(this, "Không tìm thấy mã phiếu.");
        });

        // Quay lại
        btnBack.addActionListener(e -> {
            dispose();
            new MainMenuUI();
        });

        setVisible(true);
    }

    private void updateTongTien() {
        try {
            int sl = Integer.parseInt(txtSoLuong.getText());
            double dg = Double.parseDouble(txtDonGia.getText());
            txtTongTien.setText(String.valueOf(sl * dg));
        } catch (Exception e) {
            txtTongTien.setText("");
        }
    }
}
