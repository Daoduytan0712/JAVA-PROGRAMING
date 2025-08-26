
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

public class BookManagementUI extends JFrame {

    private JTextField txtMaSach, txtTenSach, txtTacGia, txtNhaXuatBan, txtNamXuatBan, txtTheLoai, txtGiaBan, txtSoLuong;
    private JTable table;
    private DefaultTableModel tableModel;
    private List<Book> bookList = new ArrayList<>();

    public BookManagementUI() {
        setTitle("Quản Lý Nhà Sách");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Panel nhập liệu
        JPanel inputPanel = new JPanel(new GridLayout(4, 4, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Thông Tin Sách"));

        txtMaSach = new JTextField();
        txtTenSach = new JTextField();
        txtTacGia = new JTextField();
        txtNhaXuatBan = new JTextField();
        txtNamXuatBan = new JTextField();
        txtTheLoai = new JTextField();
        txtGiaBan = new JTextField();
        txtSoLuong = new JTextField();

        inputPanel.add(new JLabel("Mã sách:"));
        inputPanel.add(txtMaSach);
        inputPanel.add(new JLabel("Tên sách:"));
        inputPanel.add(txtTenSach);
        inputPanel.add(new JLabel("Tác giả:"));
        inputPanel.add(txtTacGia);
        inputPanel.add(new JLabel("Nhà xuất bản:"));
        inputPanel.add(txtNhaXuatBan);
        inputPanel.add(new JLabel("Năm xuất bản:"));
        inputPanel.add(txtNamXuatBan);
        inputPanel.add(new JLabel("Thể loại:"));
        inputPanel.add(txtTheLoai);
        inputPanel.add(new JLabel("Giá bán:"));
        inputPanel.add(txtGiaBan);
        inputPanel.add(new JLabel("Số lượng tồn kho:"));
        inputPanel.add(txtSoLuong);

        add(inputPanel, BorderLayout.NORTH);

        // Bảng hiển thị
        String[] columnNames = {
            "Mã sách", "Tên sách", "Tác giả", "NXB", "Năm", "Thể loại", "Giá", "Tồn kho"
        };
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Không cho sửa bất kỳ ô nào
            }
        };

        table = new JTable(tableModel); // Không cần setEnabled(false)

        add(new JScrollPane(table), BorderLayout.CENTER);

        // Panel nút
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton btnThem = new JButton("Thêm");
        JButton btnSua = new JButton("Sửa");
        JButton btnXoa = new JButton("Xóa");
        JButton btnTim = new JButton("Tìm kiếm");
        JButton btnBack = new JButton("Quay lại");

        buttonPanel.add(btnThem);
        buttonPanel.add(btnSua);
        buttonPanel.add(btnXoa);
        buttonPanel.add(btnTim);
        buttonPanel.add(btnBack);
        add(buttonPanel, BorderLayout.SOUTH);

        // Load dữ liệu nếu có
        List<Book> loaded = BookIO.loadBooks();
        if (loaded != null) {
            bookList = loaded;
            for (Book b : bookList) {
                tableModel.addRow(new Object[]{
                    b.getMaSach(), b.getTenSach(), b.getTacGia(),
                    b.getNhaXuatBan(), b.getNamXuatBan(),
                    b.getTheLoai(), b.getGiaBan(), b.getSoLuong()
                });
            }
        }

        // Bắt sự kiện chọn dòng
        table.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    txtMaSach.setText(tableModel.getValueAt(row, 0).toString());
                    txtTenSach.setText(tableModel.getValueAt(row, 1).toString());
                    txtTacGia.setText(tableModel.getValueAt(row, 2).toString());
                    txtNhaXuatBan.setText(tableModel.getValueAt(row, 3).toString());
                    txtNamXuatBan.setText(tableModel.getValueAt(row, 4).toString());
                    txtTheLoai.setText(tableModel.getValueAt(row, 5).toString());
                    txtGiaBan.setText(tableModel.getValueAt(row, 6).toString());
                    txtSoLuong.setText(tableModel.getValueAt(row, 7).toString());
                }
            }
        });

        // Thêm
        btnThem.addActionListener(e -> {
            try {
                Book book = new Book(
                        txtMaSach.getText().trim(),
                        txtTenSach.getText().trim(),
                        txtTacGia.getText().trim(),
                        txtNhaXuatBan.getText().trim(),
                        txtNamXuatBan.getText().trim(),
                        txtTheLoai.getText().trim(),
                        Double.parseDouble(txtGiaBan.getText().trim()),
                        Integer.parseInt(txtSoLuong.getText().trim())
                );
                bookList.add(book);
                BookIO.saveBooks(bookList);
                tableModel.addRow(new Object[]{
                    book.getMaSach(), book.getTenSach(), book.getTacGia(),
                    book.getNhaXuatBan(), book.getNamXuatBan(),
                    book.getTheLoai(), book.getGiaBan(), book.getSoLuong()
                });
                JOptionPane.showMessageDialog(this, "Đã thêm sách thành công!");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Lỗi khi thêm sách!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Sửa
        btnSua.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                try {
                    Book updated = new Book(
                            txtMaSach.getText().trim(),
                            txtTenSach.getText().trim(),
                            txtTacGia.getText().trim(),
                            txtNhaXuatBan.getText().trim(),
                            txtNamXuatBan.getText().trim(),
                            txtTheLoai.getText().trim(),
                            Double.parseDouble(txtGiaBan.getText().trim()),
                            Integer.parseInt(txtSoLuong.getText().trim())
                    );
                    bookList.set(row, updated);
                    for (int i = 0; i < 8; i++) {
                        tableModel.setValueAt(new Object[]{
                            updated.getMaSach(), updated.getTenSach(), updated.getTacGia(),
                            updated.getNhaXuatBan(), updated.getNamXuatBan(),
                            updated.getTheLoai(), updated.getGiaBan(), updated.getSoLuong()
                        }[i], row, i);
                    }
                    BookIO.saveBooks(bookList);
                    JOptionPane.showMessageDialog(this, "Cập nhật thành công!");
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(this, "Lỗi khi cập nhật!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn dòng để sửa!");
            }
        });

        // Xóa
        btnXoa.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int confirm = JOptionPane.showConfirmDialog(this, "Xóa sách này?", "Xác nhận", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    bookList.remove(row);
                    tableModel.removeRow(row);
                    BookIO.saveBooks(bookList);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn dòng để xóa!");
            }
        });

        // Tìm kiếm
        btnTim.addActionListener(e -> {
            String keyword = JOptionPane.showInputDialog(this, "Nhập mã hoặc tên sách:");
            if (keyword == null || keyword.trim().isEmpty()) {
                return;
            }
            keyword = keyword.trim().toLowerCase();

            for (int i = 0; i < tableModel.getRowCount(); i++) {
                String ma = tableModel.getValueAt(i, 0).toString().toLowerCase();
                String ten = tableModel.getValueAt(i, 1).toString().toLowerCase();
                if (ma.contains(keyword) || ten.contains(keyword)) {
                    table.setRowSelectionInterval(i, i);
                    table.scrollRectToVisible(table.getCellRect(i, 0, true));
                    return;
                }
            }

            JOptionPane.showMessageDialog(this, "Không tìm thấy!");
        });

        btnBack.addActionListener(e -> {
            dispose(); // đóng cửa sổ hiện tại
            new MainMenuUI(); // mở lại menu chính
        });

        setVisible(true);
    }

}
