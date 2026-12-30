import java.util.Scanner;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {}

    public SachThamKhao(String maSach, String tenSach, String nhaXuatBan, String ngayNhap,
                        int namXuatBan, double donGia, int soLuong, double thue)
            throws NamXuatBanException, SoLuongException {
        super(maSach, tenSach, nhaXuatBan, ngayNhap, namXuatBan, donGia, soLuong);
        setThue(thue);
    }

    public double getThue() { return thue; }
    public void setThue(double thue) {
        if (thue < 0) {
            throw new IllegalArgumentException("Thue khong duoc am!");
        }
        this.thue = thue;
    }

    @Override
    public void nhapThongTin(Scanner sc) throws NamXuatBanException, SoLuongException {
        nhapThongTinChung(sc);
        System.out.print("Thue: ");
        setThue(Double.parseDouble(sc.nextLine()));
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println(this);
    }

    @Override
    public String toFileString() {
        return "STK|" + getMaSach() + "|" + getTenSach() + "|" + getNhaXuatBan() + "|"
                + getNgayNhap() + "|" + getNamXuatBan() + "|" + getDonGia() + "|"
                + getSoLuong() + "|" + thue;
    }

    @Override
    public String toString() {
        return "[STK] " + super.toString()
                + String.format(" | Thue: %,.0f | Thanh tien: %,.0f", thue, tinhThanhTien());
    }
}
