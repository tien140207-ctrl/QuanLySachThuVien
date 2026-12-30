import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class DSSach {
    private ArrayList<Sach> danhSach = new ArrayList<>();

    private boolean tonTaiMa(ArrayList<Sach> ds, String maSach) {
        for (Sach item : ds) {
            if (item.getMaSach().equalsIgnoreCase(maSach.trim())) {
                return true;
            }
        }
        return false;
    }

    public void themSach(Sach s) {
        if (tonTaiMa(danhSach, s.getMaSach())) {
            throw new IllegalArgumentException("Ma sach '" + s.getMaSach() + "' da ton tai!");
        }
        danhSach.add(s);
    }

    public void hienThiDanhSach() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sach trong!");
            return;
        }
        for (Sach s : danhSach) {
            s.hienThiThongTin();
        }
    }

    public Sach timKiemTheoMa(String maSach) {
        for (Sach s : danhSach) {
            if (s.getMaSach().equalsIgnoreCase(maSach.trim())) {
                return s;
            }
        }
        throw new NoSuchElementException("Khong tim thay sach co ma: " + maSach);
    }

    public void xoaSach(String maSach) {
        Sach s = timKiemTheoMa(maSach);
        danhSach.remove(s);
    }

    public void capNhatSach(String maSach, Scanner sc)
            throws NamXuatBanException, SoLuongException {
        Sach s = timKiemTheoMa(maSach);
        int viTri = danhSach.indexOf(s);
        System.out.print("Thong tin hien tai: ");
        s.hienThiThongTin();

        System.out.print("Ten sach moi: ");
        String tenMoi = sc.nextLine();
        System.out.print("Nha xuat ban moi: ");
        String nxbMoi = sc.nextLine();
        System.out.print("Ngay nhap moi (dd/mm/yyyy): ");
        String ngayMoi = sc.nextLine();
        System.out.print("Nam xuat ban moi: ");
        int namMoi = Integer.parseInt(sc.nextLine());
        System.out.print("Don gia moi: ");
        double giaMoi = Double.parseDouble(sc.nextLine());
        System.out.print("So luong moi: ");
        int slMoi = Integer.parseInt(sc.nextLine());

        Sach sachMoi;
        if (s instanceof SachGiaoKhoa) {
            System.out.print("Tinh trang moi (moi/cu): ");
            String tinhTrangMoi = sc.nextLine();
            sachMoi = new SachGiaoKhoa(s.getMaSach(), tenMoi, nxbMoi, ngayMoi, namMoi, giaMoi, slMoi, tinhTrangMoi);
        } else {
            System.out.print("Thue moi: ");
            double thueMoi = Double.parseDouble(sc.nextLine());
            sachMoi = new SachThamKhao(s.getMaSach(), tenMoi, nxbMoi, ngayMoi, namMoi, giaMoi, slMoi, thueMoi);
        }

        danhSach.set(viTri, sachMoi);
    }

    public double tinhTongThanhTien() {
        double tongSGK = 0;
        double tongSTK = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa) {
                tongSGK += s.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                tongSTK += s.tinhThanhTien();
            }
        }
        double tongTatCa = tongSGK + tongSTK;
        System.out.printf("Tong thanh tien Sach giao khoa : %,.0f%n", tongSGK);
        System.out.printf("Tong thanh tien Sach tham khao : %,.0f%n", tongSTK);
        System.out.printf("Tong thanh tien tat ca sach    : %,.0f%n", tongTatCa);
        return tongTatCa;
    }

    public void thongKeSoLuong() {
        int soDauSGK = 0, tongSLSGK = 0;
        int soDauSTK = 0, tongSLSTK = 0;

        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa) {
                soDauSGK++;
                tongSLSGK += s.getSoLuong();
            } else if (s instanceof SachThamKhao) {
                soDauSTK++;
                tongSLSTK += s.getSoLuong();
            }
        }

        System.out.println("Sach giao khoa : " + soDauSGK + " dau sach (Tong so luong: " + tongSLSGK + ")");
        System.out.println("Sach tham khao : " + soDauSTK + " dau sach (Tong so luong: " + tongSLSTK + ")");
    }

    public void tinhTrungBinhDonGiaSTK() {
        double tongDonGia = 0;
        int dem = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachThamKhao) {
                tongDonGia += s.getDonGia();
                dem++;
            }
        }
        if (dem == 0) {
            System.out.println("Khong co sach tham khao trong danh sach!");
        } else {
            System.out.printf("Trung binh don gia Sach tham khao: %,.0f%n", tongDonGia / dem);
        }
    }

    public void xuatSGKTheoNXB(String nxb) {
        boolean timThay = false;
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxb.trim())) {
                s.hienThiThongTin();
                timThay = true;
            }
        }
        if (!timThay) {
            throw new NoSuchElementException("Khong tim thay sach giao khoa cua NXB: " + nxb);
        }
    }

    public void ghiFile(String tenFile) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile))) {
            for (Sach s : danhSach) {
                bw.write(s.toFileString());
                bw.newLine();
            }
        }
    }

    public void docFile(String tenFile) throws IOException {
        ArrayList<Sach> dsTam = new ArrayList<>();
        int dong = 0;
        int hopLe = 0;
        int loi = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(tenFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                dong++;
                if (line.trim().isEmpty()) continue;

                try {
                    String[] p = line.split("\\|");
                    if (p.length != 9) {
                        throw new IllegalArgumentException("Thieu hoac thua cot du lieu!");
                    }
                    String loai = p[0].trim();
                    String ma = p[1].trim();
                    String ten = p[2].trim();
                    String nxb = p[3].trim();
                    String ngayNhap = p[4].trim();
                    int namXB = Integer.parseInt(p[5].trim());
                    double donGia = Double.parseDouble(p[6].trim());
                    int soLuong = Integer.parseInt(p[7].trim());

                    if (tonTaiMa(dsTam, ma)) {
                        throw new IllegalArgumentException("Trung ma sach: " + ma);
                    }

                    Sach s;
                    if (loai.equalsIgnoreCase("SGK")) {
                        s = new SachGiaoKhoa(ma, ten, nxb, ngayNhap, namXB, donGia, soLuong, p[8].trim());
                    } else if (loai.equalsIgnoreCase("STK")) {
                        double thue = Double.parseDouble(p[8].trim());
                        s = new SachThamKhao(ma, ten, nxb, ngayNhap, namXB, donGia, soLuong, thue);
                    } else {
                        throw new IllegalArgumentException("Loai sach khong hop le: " + loai);
                    }

                    dsTam.add(s);
                    hopLe++;
                } catch (Exception e) {
                    loi++;
                    System.out.println("[LOI DONG " + dong + "] Bo qua: " + e.getMessage());
                }
            }
        }

        danhSach = dsTam;
        System.out.println("Doc file xong! Hop le: " + hopLe + " | Loi bo qua: " + loi);
    }
}
