public class Book {
    private String maSach, tenSach, tacGia, nhaXuatBan, namXuatBan, theLoai;
    private double giaBan;
    private int soLuong;

    public Book(String maSach, String tenSach, String tacGia, String nhaXuatBan,
                String namXuatBan, String theLoai, double giaBan, int soLuong) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.tacGia = tacGia;
        this.nhaXuatBan = nhaXuatBan;
        this.namXuatBan = namXuatBan;
        this.theLoai = theLoai;
        this.giaBan = giaBan;
        this.soLuong = soLuong;
    }

    public String getMaSach() { return maSach; }
    public String getTenSach() { return tenSach; }
    public String getTacGia() { return tacGia; }
    public String getNhaXuatBan() { return nhaXuatBan; }
    public String getNamXuatBan() { return namXuatBan; }
    public String getTheLoai() { return theLoai; }
    public double getGiaBan() { return giaBan; }
    public int getSoLuong() { return soLuong; }

    // ✅ Bổ sung hàm này:
    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }
    @Override
public String toString() {
    return maSach + " - " + tenSach + " (" + giaBan + "đ)";
}

}
