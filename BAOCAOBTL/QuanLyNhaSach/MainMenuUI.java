import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class MainMenuUI extends JFrame {
    public MainMenuUI() {
        setTitle("Trang chủ");
        setSize(450, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Panel chứa 5 nút chính
        JPanel menuPanel = new JPanel(new GridLayout(3, 2, 10, 10));

        JButton btnBook = new JButton("Quản lý Sách");
        JButton btnEmp = new JButton("Quản lý Nhân viên");
        JButton btnCustomer = new JButton("Quản lý Khách hàng");
        JButton btnInvoice = new JButton("Quản lý Hóa đơn");
        JButton btnStock = new JButton("Quản lý Nhập kho");
        JButton btnRevenue = new JButton("Thống kê");

        menuPanel.add(btnBook);
        menuPanel.add(btnEmp);
        menuPanel.add(btnCustomer);
        menuPanel.add(btnInvoice);
        menuPanel.add(btnStock);
        menuPanel.add(btnRevenue);
        add(menuPanel, BorderLayout.CENTER);

        // Nút Thoát đặt ở dưới cùng, căn giữa
        JButton btnThoat = new JButton("Thoát");
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.add(btnThoat);
        add(bottomPanel, BorderLayout.SOUTH);

        // Hành động nút
        btnBook.addActionListener(e -> new BookManagementUI());
        btnEmp.addActionListener(e -> new EmployeeManagementUI());
        btnCustomer.addActionListener(e -> new CustomerManagementUI());
        btnInvoice.addActionListener(e -> new InvoiceManagementUI());
        btnStock.addActionListener(e -> new StockImportUI());
        btnThoat.addActionListener(e -> System.exit(0));
        btnRevenue.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new RevenueStatisticsGUI().setVisible(true);
                dispose(); // Đóng MainMenuUI
            }
        });
        setVisible(true);
    }
}
