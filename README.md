# Quản Lý Sách Thư Viện (Java OOP)

Bài tập học phần **Lập trình hướng đối tượng (Java)** — Khoa Công nghệ số, Trường Đại học Sư phạm Kỹ thuật – Đại học Đà Nẵng.

## Bài toán
Xây dựng chương trình quản lý danh mục sách thư viện gồm hai loại:
- **Sách giáo khoa (`SachGK`):** Thành tiền phụ thuộc vào tình trạng sách (`mới` = 100% đơn giá × số lượng, `cũ` = 50% đơn giá × số lượng).
- **Sách tham khảo (`SachTK`):** Thành tiền bằng `số lượng × đơn giá + thuế`.

## Cấu trúc hướng đối tượng
- `IThanhtien.java`: Interface khai báo phương thức `public double tinhThanhTien()`.
- `Sach.java`: Lớp trừu tượng triển khai `IThanhtien`, chứa các thuộc tính chung (mã sách, ngày nhập, đơn giá, số lượng, nhà xuất bản).
- `SachGK.java`: Kế thừa `Sach`, bổ sung thuộc tính tình trạng và ghi đè `tinhThanhTien()`.
- `SachTK.java`: Kế thừa `Sach`, bổ sung thuộc tính thuế và ghi đè `tinhThanhTien()`.
- `QuanLySach.java`: Sử dụng `ArrayList<Sach>` để nhập/xuất danh sách, tính tổng thành tiền từng loại và trung bình đơn giá sách tham khảo (áp dụng đa hình và `instanceof`).

## Công nghệ sử dụng
- Java Core (JDK)
- Lập trình hướng đối tượng (OOP): Kế thừa, Đa hình, Lớp trừu tượng, Interface

## Tác giả
- **Nguyễn Văn Tiến** — `tien140207@gmail.com`
- Portfolio: https://tien140207-ctrl.github.io/Portfolio/
