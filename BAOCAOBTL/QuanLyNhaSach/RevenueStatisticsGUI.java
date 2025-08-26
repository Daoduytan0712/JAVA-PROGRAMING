
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Map;

public class RevenueStatisticsGUI extends JFrame {
    private JComboBox<String> comboBox;
    private JTextField txtInput;
    private JButton btnThongKe, btnBack;
    private JLabel lblResult;

    public RevenueStatisticsGUI() {
        setTitle("Thống kê doanh thu");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Panel chọn loại thống kê và nhập ngày/tháng
        JPanel panelFunction = new JPanel();
        panelFunction.setLayout(new BoxLayout(panelFunction, BoxLayout.Y_AXIS));
        panelFunction.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        comboBox = new JComboBox<>(new String[]{"Theo ngày (dd/MM/yyyy)", "Theo tháng (MM/yyyy)"});
        comboBox.setFont(new Font("Arial", Font.PLAIN, 16));
        comboBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        panelFunction.add(comboBox);

        panelFunction.add(Box.createVerticalStrut(10));

        txtInput = new JTextField();
        txtInput.setFont(new Font("Arial", Font.PLAIN, 16));
        txtInput.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        txtInput.setText(""); // Để trống cho người dùng nhập
        panelFunction.add(txtInput);

        panelFunction.add(Box.createVerticalStrut(15));

        // Panel nút Thống kê
        JPanel panelButton = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnThongKe = new JButton("Thống kê");
        btnThongKe.setFont(new Font("Arial", Font.PLAIN, 16));
        btnThongKe.setPreferredSize(new Dimension(100, 35));
        panelButton.add(btnThongKe);

        panelFunction.add(panelButton);

        panelFunction.add(Box.createVerticalStrut(10));

        // Kết quả doanh thu
        lblResult = new JLabel("Doanh thu: 0.0 VND");
        lblResult.setFont(new Font("Arial", Font.BOLD, 16));
        JPanel panelResult = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelResult.add(lblResult);

        // Nút quay lại
        btnBack = new JButton("Quay lại");
        btnBack.setFont(new Font("Arial", Font.PLAIN, 14));
        JPanel panelBack = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBack.add(btnBack);

        // Thêm các panel vào frame
        JPanel panelMain = new JPanel();
        panelMain.setLayout(new BoxLayout(panelMain, BoxLayout.Y_AXIS));
        panelMain.add(panelFunction);
        panelMain.add(panelResult);

        add(panelMain, BorderLayout.CENTER);
        add(panelBack, BorderLayout.SOUTH);

        // Sự kiện nút Thống kê
        btnThongKe.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                thongKeDoanhThu();
            }
        });

        // Sự kiện nút Quay lại
        btnBack.addActionListener(e -> {
            dispose();
            new MainMenuUI().setVisible(true); // Mở lại trang chủ
        });

        // Khi đổi loại thống kê, không tự động điền vào ô nhập
        comboBox.addActionListener(e -> txtInput.setText(""));
    }

    private void thongKeDoanhThu() {
        List<Invoice> invoices = InvoiceIO.load();
        RevenueStatistics stats = new RevenueStatistics(invoices);
        double total = 0.0;
        if (comboBox.getSelectedIndex() == 0) { // Theo ngày
            String date = txtInput.getText().trim();
            Map<String, Double> byDay = stats.getRevenueByDay();
            total = byDay.getOrDefault(date, 0.0);
        } else { // Theo tháng
            String month = txtInput.getText().trim();
            Map<String, Double> byMonth = stats.getRevenueByMonth();
            total = byMonth.getOrDefault(month, 0.0);
        }
        lblResult.setText("Doanh thu: " + String.format("%,d", (long) total) + " VND");
    }

}