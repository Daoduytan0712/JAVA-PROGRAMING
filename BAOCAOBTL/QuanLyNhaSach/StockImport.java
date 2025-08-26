public class StockImport {
    private String maPhieu, ngayNhap, maSach, maNV;
    private int soLuong;
    private double donGia, tongTien;

    public StockImport(String maPhieu, String ngayNhap, String maSach,
                       int soLuong, double donGia, double tongTien, String maNV) {
        this.maPhieu = maPhieu;
        this.ngayNhap = ngayNhap;
        this.maSach = maSach;
        this.soLuong = soLuong;
        this.donGia = donGia;
        this.tongTien = tongTien;
        this.maNV = maNV;
    }

    public String getMaPhieu() { return maPhieu; }
    public String getNgayNhap() { return ngayNhap; }
    public String getMaSach() { return maSach; }
    public int getSoLuong() { return soLuong; }
    public double getDonGia() { return donGia; }
    public double getTongTien() { return tongTien; }
    public String getMaNV() { return maNV; }
}
