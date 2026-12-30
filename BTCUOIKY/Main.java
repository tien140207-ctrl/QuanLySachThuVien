import java.io.IOException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    private static final String FILE_NAME = "SACH.TXT";

    public static void hienThiMenu() {
        System.out.println("\n===== QUAN LY SACH THU VIEN =====");
        System.out.println("1. Them sach (Giao khoa / Tham khao)");
        System.out.println("2. Hien thi danh sach sach");
        System.out.println("3. Tim kiem sach theo ma");
        System.out.println("4. Cap nhat thong tin sach theo ma");
        System.out.println("5. Xoa sach theo ma");
        System.out.println("6. Tinh tong thanh tien");
        System.out.println("7. Thong ke so luong sach giao khoa & tham khao");
        System.out.println("8. Tinh trung binh don gia sach tham khao");
        System.out.println("9. Xuat sach giao khoa theo NXB");
        System.out.println("10. Ghi danh sach vao file SACH.TXT");
        System.out.println("11. Doc danh sach tu file SACH.TXT");
        System.out.println("0. Thoat");
        System.out.print("Chon chuc nang: ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ql = new DSSach();
        int chon = -1;

        do {
            hienThiMenu();
            try {
                chon = Integer.parseInt(sc.nextLine());
                switch (chon) {
                    case 1:
                        System.out.print("Chon loai (1: Sach giao khoa, 2: Sach tham khao): ");
                        int loai = Integer.parseInt(sc.nextLine());
                        Sach s;
                        if (loai == 1) {
                            s = new SachGiaoKhoa();
                        } else if (loai == 2) {
                            s = new SachThamKhao();
                        } else {
                            throw new IllegalArgumentException("Chi chon 1 hoac 2!");
                        }
                        s.nhapThongTin(sc);
                        ql.themSach(s);
                        System.out.println("Them sach thanh cong!");
                        break;
                    case 2:
                        ql.hienThiDanhSach();
                        break;
                    case 3:
                        System.out.print("Nhap ma sach can tim: ");
                        Sach kq = ql.timKiemTheoMa(sc.nextLine());
                        System.out.print("Tim thay: ");
                        kq.hienThiThongTin();
                        break;
                    case 4:
                        System.out.print("Nhap ma sach can cap nhat: ");
                        ql.capNhatSach(sc.nextLine(), sc);
                        System.out.println("Cap nhat thanh cong!");
                        break;
                    case 5:
                        System.out.print("Nhap ma sach can xoa: ");
                        ql.xoaSach(sc.nextLine());
                        System.out.println("Xoa thanh cong!");
                        break;
                    case 6:
                        ql.tinhTongThanhTien();
                        break;
                    case 7:
                        ql.thongKeSoLuong();
                        break;
                    case 8:
                        ql.tinhTrungBinhDonGiaSTK();
                        break;
                    case 9:
                        System.out.print("Nhap ten NXB: ");
                        ql.xuatSGKTheoNXB(sc.nextLine());
                        break;
                    case 10:
                        ql.ghiFile(FILE_NAME);
                        System.out.println("Da ghi du lieu vao " + FILE_NAME);
                        break;
                    case 11:
                        ql.docFile(FILE_NAME);
                        ql.hienThiDanhSach();
                        break;
                    case 0:
                        System.out.println("Da thoat chuong trinh!");
                        break;
                    default:
                        System.out.println("Lua chon khong hop le!");
                }
            } catch (NumberFormatException e) {
                System.out.println("[LOI] Vui long nhap dung dinh dang so!");
            } catch (NamXuatBanException e) {
                System.out.println("[LOI NAM XUAT BAN] " + e.getMessage());
            } catch (SoLuongException e) {
                System.out.println("[LOI SO LUONG] " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("[LOI DU LIEU] " + e.getMessage());
            } catch (NoSuchElementException e) {
                System.out.println("[KHONG TIM THAY] " + e.getMessage());
            } catch (IOException e) {
                System.out.println("[LOI FILE] " + e.getMessage());
            }
        } while (chon != 0);

        sc.close();
    }
}
