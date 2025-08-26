public class Employee {
    private String maNV, hoTen, gioiTinh, ngaySinh, soDienThoai, chucVu;

    public Employee(String maNV, String hoTen, String gioiTinh, String ngaySinh,
                    String soDienThoai, String chucVu) {
        this.maNV = maNV;
        this.hoTen = hoTen;
        this.gioiTinh = gioiTinh;
        this.ngaySinh = ngaySinh;
        this.soDienThoai = soDienThoai;
        this.chucVu = chucVu;
    }

    public String getMaNV() { return maNV; }
    public String getHoTen() { return hoTen; }
    public String getGioiTinh() { return gioiTinh; }
    public String getNgaySinh() { return ngaySinh; }
    public String getSoDienThoai() { return soDienThoai; }
    public String getChucVu() { return chucVu; }
}
