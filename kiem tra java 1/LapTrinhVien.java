public class LapTrinhVien extends NhanVien {
    private int soGioOT;

    public LapTrinhVien(String maNV, String ten, double luongCoBan, int soGioOT) {
        super(maNV, ten, luongCoBan);
        this.soGioOT = soGioOT;
    }

    @Override
    public double tinhLuong() {
        // Ví dụ: lương lập trình viên = lương cơ bản + 200_000 cho mỗi giờ OT
        return luongCoBan + soGioOT * 200000;
    }
}
