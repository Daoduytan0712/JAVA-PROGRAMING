import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class RevenueStatistics {
    private List<Invoice> invoices;

    public RevenueStatistics(List<Invoice> invoices) {
        this.invoices = invoices;
    }

    // Thống kê doanh thu theo ngày (key: dd/MM/yyyy)
    public Map<String, Double> getRevenueByDay() {
        Map<String, Double> result = new LinkedHashMap<>();
        for (Invoice inv : invoices) {
            String day = inv.getNgayBan();
            result.put(day, result.getOrDefault(day, 0.0) + inv.getTongTien());
        }
        return result;
    }

    // Thống kê doanh thu theo tháng (key: MM/yyyy)
    public Map<String, Double> getRevenueByMonth() {
        Map<String, Double> result = new LinkedHashMap<>();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        for (Invoice inv : invoices) {
            try {
                Date date = sdf.parse(inv.getNgayBan());
                Calendar cal = Calendar.getInstance();
                cal.setTime(date);
                String month = String.format("%02d/%d", cal.get(Calendar.MONTH) + 1, cal.get(Calendar.YEAR));
                result.put(month, result.getOrDefault(month, 0.0) + inv.getTongTien());
            } catch (ParseException e) {
                // Bỏ qua hóa đơn sai định dạng ngày
            }
        }
        return result;
    }
}