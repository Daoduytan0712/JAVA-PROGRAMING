public class Customer {
    private String maKH, hoTen, soDienThoai, diaChi;

    public Customer(String maKH, String hoTen, String soDienThoai, String diaChi) {
        this.maKH = maKH;
        this.hoTen = hoTen;
        this.soDienThoai = soDienThoai;
        this.diaChi = diaChi;
    }

    public String getMaKH() { return maKH; }
    public String getHoTen() { return hoTen; }
    public String getSoDienThoai() { return soDienThoai; }
    public String getDiaChi() { return diaChi; }
}
