import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class CustomerManagementUI extends JFrame {
    private JTextField txtMaKH, txtHoTen, txtSDT, txtDiaChi;
    private JTable table;
    private DefaultTableModel model;
    private List<Customer> customerList = new ArrayList<>();

    public CustomerManagementUI() {
        setTitle("Quản Lý Khách Hàng");
        setSize(700, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Panel nhập
        JPanel input = new JPanel(new GridLayout(2, 4, 10, 10));
        txtMaKH = new JTextField(); txtHoTen = new JTextField();
        txtSDT = new JTextField(); txtDiaChi = new JTextField();

        input.add(new JLabel("Mã KH")); input.add(txtMaKH);
        input.add(new JLabel("Họ tên")); input.add(txtHoTen);
        input.add(new JLabel("SĐT")); input.add(txtSDT);
        input.add(new JLabel("Địa chỉ")); input.add(txtDiaChi);
        add(input, BorderLayout.NORTH);

        // Bảng
        model = new DefaultTableModel(new String[]{"Mã KH", "Họ tên", "SĐT", "Địa chỉ"}, 0) {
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

        // Load dữ liệu
        List<Customer> loaded = CustomerIO.load();
        if (loaded != null) {
            customerList = loaded;
            for (Customer c : customerList)
                model.addRow(new Object[]{c.getMaKH(), c.getHoTen(), c.getSoDienThoai(), c.getDiaChi()});
        }

        // Chọn dòng → đổ vào ô nhập
        table.getSelectionModel().addListSelectionListener(e -> {
            int r = table.getSelectedRow();
            if (r >= 0) {
                txtMaKH.setText(model.getValueAt(r, 0).toString());
                txtHoTen.setText(model.getValueAt(r, 1).toString());
                txtSDT.setText(model.getValueAt(r, 2).toString());
                txtDiaChi.setText(model.getValueAt(r, 3).toString());
            }
        });

        // Thêm
        btnThem.addActionListener(e -> {
            Customer c = new Customer(
                txtMaKH.getText(), txtHoTen.getText(), txtSDT.getText(), txtDiaChi.getText()
            );
            customerList.add(c);
            CustomerIO.save(customerList);
            model.addRow(new Object[]{c.getMaKH(), c.getHoTen(), c.getSoDienThoai(), c.getDiaChi()});
        });

        // Sửa
        btnSua.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r >= 0) {
                Customer c = new Customer(
                    txtMaKH.getText(), txtHoTen.getText(), txtSDT.getText(), txtDiaChi.getText()
                );
                customerList.set(r, c);
                model.setValueAt(c.getMaKH(), r, 0);
                model.setValueAt(c.getHoTen(), r, 1);
                model.setValueAt(c.getSoDienThoai(), r, 2);
                model.setValueAt(c.getDiaChi(), r, 3);
                CustomerIO.save(customerList);
            }
        });

        // Xóa
        btnXoa.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r >= 0) {
                int confirm = JOptionPane.showConfirmDialog(this, "Xóa khách hàng này?", "Xác nhận", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    customerList.remove(r);
                    model.removeRow(r);
                    CustomerIO.save(customerList);
                }
            }
        });

        // Tìm kiếm
        btnTim.addActionListener(e -> {
            String keyword = JOptionPane.showInputDialog(this, "Nhập mã hoặc tên khách hàng:");
            if (keyword == null || keyword.trim().isEmpty()) return;
            keyword = keyword.toLowerCase().trim();

            for (int i = 0; i < model.getRowCount(); i++) {
                String ma = model.getValueAt(i, 0).toString().toLowerCase();
                String ten = model.getValueAt(i, 1).toString().toLowerCase();
                if (ma.contains(keyword) || ten.contains(keyword)) {
                    table.setRowSelectionInterval(i, i);
                    table.scrollRectToVisible(table.getCellRect(i, 0, true));
                    return;
                }
            }

            JOptionPane.showMessageDialog(this, "Không tìm thấy khách hàng.");
        });

        // Quay lại
        btnBack.addActionListener(e -> {
            dispose(); // đóng màn hình khách hàng
            new MainMenuUI(); // mở lại menu chính
        });

        setVisible(true);
    }
}
