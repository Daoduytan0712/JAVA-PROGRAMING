import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class InvoiceManagementUI extends JFrame {
    private JTextField txtMaHD, txtMaKH, txtMaNV, txtNgayBan, txtTongTien;
    private JTable table;
    private DefaultTableModel model;
    private JList<Book> bookListUI;
    private DefaultListModel<Book> bookListModel;
    private List<Book> allBooks = new ArrayList<>();
    private List<Invoice> invoiceList = new ArrayList<>();

    public InvoiceManagementUI() {
        setTitle("Quản Lý Hóa Đơn");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Panel nhập liệu
        JPanel input = new JPanel(new GridLayout(3, 4, 10, 10));
        txtMaHD = new JTextField();
        txtMaKH = new JTextField();
        txtMaNV = new JTextField();
        txtNgayBan = new JTextField();
        txtTongTien = new JTextField();
        txtTongTien.setEditable(false);

        input.add(new JLabel("Mã HĐ")); input.add(txtMaHD);
        input.add(new JLabel("Mã KH")); input.add(txtMaKH);
        input.add(new JLabel("Mã NV")); input.add(txtMaNV);
        input.add(new JLabel("Ngày bán")); input.add(txtNgayBan);
        input.add(new JLabel("Tổng tiền")); input.add(txtTongTien);
        add(input, BorderLayout.NORTH);

        // JList sách
        bookListModel = new DefaultListModel<>();
        bookListUI = new JList<>(bookListModel);
        bookListUI.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        JScrollPane bookPane = new JScrollPane(bookListUI);
        bookPane.setBorder(BorderFactory.createTitledBorder("Chọn sách mua"));
        add(bookPane, BorderLayout.EAST);

        // Bảng hóa đơn
        model = new DefaultTableModel(new String[]{"Mã HĐ", "Mã KH", "Mã NV", "Ngày bán", "Tổng tiền"}, 0) {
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

        btnPanel.add(btnThem);
        btnPanel.add(btnSua);
        btnPanel.add(btnXoa);
        btnPanel.add(btnTim);
        btnPanel.add(btnBack);
        add(btnPanel, BorderLayout.SOUTH);

        // Load sách từ BookIO
        allBooks = BookIO.loadBooks();
        if (allBooks != null) {
            for (Book b : allBooks) bookListModel.addElement(b);
        }

        // Load hóa đơn
        List<Invoice> loaded = InvoiceIO.load();
        if (loaded != null) {
            invoiceList = loaded;
            for (Invoice i : invoiceList) {
                model.addRow(new Object[]{i.getMaHD(), i.getMaKH(), i.getMaNV(), i.getNgayBan(), i.getTongTien()});
            }
        }

        // Khi chọn sách → tính tổng tiền
        bookListUI.addListSelectionListener(e -> {
            double total = 0;
            for (Book b : bookListUI.getSelectedValuesList()) {
                total += b.getGiaBan();
            }
            txtTongTien.setText(String.valueOf(total));
        });

        // Chọn dòng → đổ lên form
        table.getSelectionModel().addListSelectionListener(e -> {
            int r = table.getSelectedRow();
            if (r >= 0) {
                txtMaHD.setText(model.getValueAt(r, 0).toString());
                txtMaKH.setText(model.getValueAt(r, 1).toString());
                txtMaNV.setText(model.getValueAt(r, 2).toString());
                txtNgayBan.setText(model.getValueAt(r, 3).toString());
                txtTongTien.setText(model.getValueAt(r, 4).toString());
            }
        });

        // Thêm hóa đơn
        btnThem.addActionListener(e -> {
            List<Book> selectedBooks = bookListUI.getSelectedValuesList();
            List<String> maSachDaMua = new ArrayList<>();
            double total = 0;

            for (Book b : selectedBooks) {
                if (b.getSoLuong() > 0) {
                    maSachDaMua.add(b.getMaSach());
                    total += b.getGiaBan();
                    b.setSoLuong(b.getSoLuong() - 1);
                } else {
                    JOptionPane.showMessageDialog(this, "Sách \"" + b.getTenSach() + "\" đã hết hàng!");
                    return;
                }
            }

            BookIO.saveBooks(allBooks);

            Invoice i = new Invoice(
                txtMaHD.getText(), txtMaKH.getText(), txtMaNV.getText(),
                maSachDaMua, total, txtNgayBan.getText()
            );
            invoiceList.add(i);
            InvoiceIO.save(invoiceList);

            model.addRow(new Object[]{i.getMaHD(), i.getMaKH(), i.getMaNV(), i.getNgayBan(), i.getTongTien()});
            JOptionPane.showMessageDialog(this, "Đã thêm hóa đơn và cập nhật tồn kho.");
        });

        // Sửa hóa đơn
        btnSua.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r >= 0) {
                Invoice i = new Invoice(
                    txtMaHD.getText(), txtMaKH.getText(), txtMaNV.getText(),
                    new ArrayList<>(), Double.parseDouble(txtTongTien.getText()), txtNgayBan.getText()
                );
                invoiceList.set(r, i);
                InvoiceIO.save(invoiceList);
                model.setValueAt(i.getMaHD(), r, 0);
                model.setValueAt(i.getMaKH(), r, 1);
                model.setValueAt(i.getMaNV(), r, 2);
                model.setValueAt(i.getNgayBan(), r, 3);
                model.setValueAt(i.getTongTien(), r, 4);
            }
        });

        // Xóa hóa đơn
        btnXoa.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r >= 0) {
                invoiceList.remove(r);
                model.removeRow(r);
                InvoiceIO.save(invoiceList);
            }
        });

        // Tìm hóa đơn
        btnTim.addActionListener(e -> {
            String keyword = JOptionPane.showInputDialog(this, "Nhập mã hóa đơn:");
            if (keyword == null || keyword.trim().isEmpty()) return;
            for (int i = 0; i < model.getRowCount(); i++) {
                if (model.getValueAt(i, 0).toString().equalsIgnoreCase(keyword.trim())) {
                    table.setRowSelectionInterval(i, i);
                    table.scrollRectToVisible(table.getCellRect(i, 0, true));
                    return;
                }
            }
            JOptionPane.showMessageDialog(this, "Không tìm thấy hóa đơn.");
        });

        // Quay lại
        btnBack.addActionListener(e -> {
            dispose();
            new MainMenuUI();
        });

        setVisible(true);
    }
}
