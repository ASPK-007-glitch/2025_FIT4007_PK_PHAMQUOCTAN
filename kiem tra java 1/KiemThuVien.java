public class KiemThuVien extends NhanVien {
    private int soBugTimDuoc;

    public KiemThuVien(String maNV, String ten, double luongCoBan, int soBugTimDuoc) {
        super(maNV, ten, luongCoBan);
        this.soBugTimDuoc = soBugTimDuoc;
    }

    @Override
    public double tinhLuong() {
        // Ví dụ: lương kiểm thử viên = lương cơ bản + 50_000 cho mỗi bug tìm được
        return luongCoBan + soBugTimDuoc * 50000;
    }
}
