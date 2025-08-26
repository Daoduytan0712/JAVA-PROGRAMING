import java.util.List;

public class Invoice {
    private String maHD, maKH, maNV, ngayBan;
    private List<String> danhSachSach;
    private double tongTien;

    public Invoice(String maHD, String maKH, String maNV, List<String> danhSachSach, double tongTien, String ngayBan) {
        this.maHD = maHD;
        this.maKH = maKH;
        this.maNV = maNV;
        this.danhSachSach = danhSachSach;
        this.tongTien = tongTien;
        this.ngayBan = ngayBan;
    }

    public String getMaHD() { return maHD; }
    public String getMaKH() { return maKH; }
    public String getMaNV() { return maNV; }
    public List<String> getDanhSachSach() { return danhSachSach; }
    public double getTongTien() { return tongTien; }
    public String getNgayBan() { return ngayBan; }
}
