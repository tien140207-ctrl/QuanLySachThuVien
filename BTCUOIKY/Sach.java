import java.time.Year;
import java.util.Scanner;

public abstract class Sach implements IThanhtien {
    private String maSach;
    private String tenSach;
    private String nhaXuatBan;
    private String ngayNhap;
    private int namXuatBan;
    private double donGia;
    private int soLuong;

    public Sach() {}

    public Sach(String maSach, String tenSach, String nhaXuatBan, String ngayNhap,
                int namXuatBan, double donGia, int soLuong)
            throws NamXuatBanException, SoLuongException {
        setMaSach(maSach);
        setTenSach(tenSach);
        setNhaXuatBan(nhaXuatBan);
        setNgayNhap(ngayNhap);
        setNamXuatBan(namXuatBan);
        setDonGia(donGia);
        setSoLuong(soLuong);
    }

    public String getMaSach() { return maSach; }
    public void setMaSach(String maSach) {
        if (maSach == null || maSach.trim().isEmpty()) {
            throw new IllegalArgumentException("Ma sach khong duoc de trong!");
        }
        this.maSach = maSach.trim();
    }

    public String getTenSach() { return tenSach; }
    public void setTenSach(String tenSach) {
        if (tenSach == null || tenSach.trim().isEmpty()) {
            throw new IllegalArgumentException("Ten sach khong duoc de trong!");
        }
        this.tenSach = tenSach.trim();
    }

    public String getNhaXuatBan() { return nhaXuatBan; }
    public void setNhaXuatBan(String nhaXuatBan) {
        if (nhaXuatBan == null || nhaXuatBan.trim().isEmpty()) {
            throw new IllegalArgumentException("Nha xuat ban khong duoc de trong!");
        }
        this.nhaXuatBan = nhaXuatBan.trim();
    }

    public String getNgayNhap() { return ngayNhap; }
    public void setNgayNhap(String ngayNhap) {
        if (ngayNhap == null || ngayNhap.trim().isEmpty()) {
            throw new IllegalArgumentException("Ngay nhap khong duoc de trong!");
        }
        this.ngayNhap = ngayNhap.trim();
    }

    public int getNamXuatBan() { return namXuatBan; }
    public void setNamXuatBan(int namXuatBan) throws NamXuatBanException {
        int namHienTai = Year.now().getValue();
        if (namXuatBan <= 0 || namXuatBan > namHienTai) {
            throw new NamXuatBanException("Nam xuat ban phai tu 1 den " + namHienTai + "!");
        }
        this.namXuatBan = namXuatBan;
    }

    public double getDonGia() { return donGia; }
    public void setDonGia(double donGia) {
        if (donGia <= 0) {
            throw new IllegalArgumentException("Don gia phai lon hon 0!");
        }
        this.donGia = donGia;
    }

    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) throws SoLuongException {
        if (soLuong < 0) {
            throw new SoLuongException("So luong khong duoc am!");
        }
        this.soLuong = soLuong;
    }

    protected void nhapThongTinChung(Scanner sc)
            throws NamXuatBanException, SoLuongException {
        System.out.print("Ma sach: ");
        setMaSach(sc.nextLine());
        System.out.print("Ten sach: ");
        setTenSach(sc.nextLine());
        System.out.print("Nha xuat ban: ");
        setNhaXuatBan(sc.nextLine());
        System.out.print("Ngay nhap (dd/mm/yyyy): ");
        setNgayNhap(sc.nextLine());
        System.out.print("Nam xuat ban: ");
        setNamXuatBan(Integer.parseInt(sc.nextLine()));
        System.out.print("Don gia: ");
        setDonGia(Double.parseDouble(sc.nextLine()));
        System.out.print("So luong: ");
        setSoLuong(Integer.parseInt(sc.nextLine()));
    }

    public abstract void nhapThongTin(Scanner sc)
            throws NamXuatBanException, SoLuongException;

    public void hienThiThongTin() {
        System.out.println(this);
    }

    @Override
    public abstract double tinhThanhTien();

    public abstract String toFileString();

    @Override
    public String toString() {
        return String.format("Ma: %-5s | Ten: %-20s | NXB: %-12s | Ngay nhap: %-10s | Nam XB: %d | Don gia: %,.0f | SL: %d",
                maSach, tenSach, nhaXuatBan, ngayNhap, namXuatBan, donGia, soLuong);
    }
}
