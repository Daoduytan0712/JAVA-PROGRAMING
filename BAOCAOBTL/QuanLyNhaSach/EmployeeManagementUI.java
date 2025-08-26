import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class EmployeeManagementUI extends JFrame {
    private JTextField txtMaNV, txtHoTen, txtGioiTinh, txtNgaySinh, txtSDT, txtChucVu;
    private JTable table;
    private DefaultTableModel model;
    private List<Employee> employeeList = new ArrayList<>();

    public EmployeeManagementUI() {
        setTitle("Quản Lý Nhân Viên");
        setSize(800, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Panel nhập liệu
        JPanel input = new JPanel(new GridLayout(3, 4, 10, 10));
        txtMaNV = new JTextField(); txtHoTen = new JTextField();
        txtGioiTinh = new JTextField(); txtNgaySinh = new JTextField();
        txtSDT = new JTextField(); txtChucVu = new JTextField();

        input.add(new JLabel("Mã NV")); input.add(txtMaNV);
        input.add(new JLabel("Họ tên")); input.add(txtHoTen);
        input.add(new JLabel("Giới tính")); input.add(txtGioiTinh);
        input.add(new JLabel("Ngày sinh")); input.add(txtNgaySinh);
        input.add(new JLabel("SĐT")); input.add(txtSDT);
        input.add(new JLabel("Chức vụ")); input.add(txtChucVu);

        add(input, BorderLayout.NORTH);

        // Bảng
        model = new DefaultTableModel(new String[]{"Mã NV", "Họ tên", "Giới tính", "Ngày sinh", "SĐT", "Chức vụ"}, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Nút chức năng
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


        // Load dữ liệu từ JSON
        List<Employee> loaded = EmployeeIO.load();
        if (loaded != null) {
            employeeList = loaded;
            for (Employee e : employeeList)
                model.addRow(new Object[]{e.getMaNV(), e.getHoTen(), e.getGioiTinh(), e.getNgaySinh(), e.getSoDienThoai(), e.getChucVu()});
        }

        // Thêm
        btnThem.addActionListener(e -> {
            Employee emp = new Employee(
                txtMaNV.getText(), txtHoTen.getText(), txtGioiTinh.getText(),
                txtNgaySinh.getText(), txtSDT.getText(), txtChucVu.getText()
            );
            employeeList.add(emp);
            EmployeeIO.save(employeeList);
            model.addRow(new Object[]{emp.getMaNV(), emp.getHoTen(), emp.getGioiTinh(), emp.getNgaySinh(), emp.getSoDienThoai(), emp.getChucVu()});
        });

        // Sửa
        btnSua.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                Employee emp = new Employee(
                    txtMaNV.getText(), txtHoTen.getText(), txtGioiTinh.getText(),
                    txtNgaySinh.getText(), txtSDT.getText(), txtChucVu.getText()
                );
                employeeList.set(row, emp);
                for (int i = 0; i < 6; i++) {
                    model.setValueAt(new Object[]{
                        emp.getMaNV(), emp.getHoTen(), emp.getGioiTinh(),
                        emp.getNgaySinh(), emp.getSoDienThoai(), emp.getChucVu()
                    }[i], row, i);
                }
                EmployeeIO.save(employeeList);
                JOptionPane.showMessageDialog(this, "Đã cập nhật nhân viên.");
            } else {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn dòng để sửa.");
            }
        });

        // Xóa
        btnXoa.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int confirm = JOptionPane.showConfirmDialog(this, "Xóa nhân viên này?", "Xác nhận", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    employeeList.remove(row);
                    model.removeRow(row);
                    EmployeeIO.save(employeeList);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn dòng để xóa.");
            }
        });

        // Tìm kiếm
        btnTim.addActionListener(e -> {
            String keyword = JOptionPane.showInputDialog(this, "Nhập mã hoặc tên nhân viên:");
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
            JOptionPane.showMessageDialog(this, "Không tìm thấy nhân viên.");
        });

        // Đổ dữ liệu lên ô nhập khi chọn dòng
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                txtMaNV.setText(model.getValueAt(row, 0).toString());
                txtHoTen.setText(model.getValueAt(row, 1).toString());
                txtGioiTinh.setText(model.getValueAt(row, 2).toString());
                txtNgaySinh.setText(model.getValueAt(row, 3).toString());
                txtSDT.setText(model.getValueAt(row, 4).toString());
                txtChucVu.setText(model.getValueAt(row, 5).toString());
            }
        });
        btnBack.addActionListener(e -> {
                dispose(); // đóng cửa sổ hiện tại
                new MainMenuUI(); // mở lại menu chính
        });


        setVisible(true);
    }
}
