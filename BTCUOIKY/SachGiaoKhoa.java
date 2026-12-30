import java.util.Scanner;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    public SachGiaoKhoa() {}

    public SachGiaoKhoa(String maSach, String tenSach, String nhaXuatBan, String ngayNhap,
                        int namXuatBan, double donGia, int soLuong, String tinhTrang)
            throws NamXuatBanException, SoLuongException {
        super(maSach, tenSach, nhaXuatBan, ngayNhap, namXuatBan, donGia, soLuong);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() { return tinhTrang; }
    public void setTinhTrang(String tinhTrang) {
        if (tinhTrang == null || (!tinhTrang.equalsIgnoreCase("moi") && !tinhTrang.equalsIgnoreCase("cu"))) {
            throw new IllegalArgumentException("Tinh trang chi duoc nhap 'moi' hoac 'cu'!");
        }
        this.tinhTrang = tinhTrang.trim().toLowerCase();
    }

    @Override
    public void nhapThongTin(Scanner sc) throws NamXuatBanException, SoLuongException {
        nhapThongTinChung(sc);
        System.out.print("Tinh trang (moi/cu): ");
        setTinhTrang(sc.nextLine());
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrang.equalsIgnoreCase("moi")) {
            return getSoLuong() * getDonGia();
        }
        return getSoLuong() * getDonGia() * 0.5;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println(this);
    }

    @Override
    public String toFileString() {
        return "SGK|" + getMaSach() + "|" + getTenSach() + "|" + getNhaXuatBan() + "|"
                + getNgayNhap() + "|" + getNamXuatBan() + "|" + getDonGia() + "|"
                + getSoLuong() + "|" + tinhTrang;
    }

    @Override
    public String toString() {
        return "[SGK] " + super.toString()
                + String.format(" | Tinh trang: %-3s | Thanh tien: %,.0f", tinhTrang, tinhThanhTien());
    }
}
