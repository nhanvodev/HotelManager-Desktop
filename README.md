# HotelManager Desktop

Ứng dụng desktop quản lý khách sạn: quản lý phòng, loại phòng, khách hàng, nhân viên, chức vụ, đặt phòng, phương thức thanh toán và hóa đơn.

<img width="1101" height="627" alt="Screenshot 2026-07-13 064143" src="https://github.com/user-attachments/assets/085db952-d085-466c-a39d-29b30342330e" />

## Công nghệ sử dụng

| Thành phần | Công nghệ |
|---|---|
| Ngôn ngữ | Java 20 (dùng Java Platform Module System qua `module-info.java`) |
| Giao diện | JavaFX 20 (`javafx-controls`, `javafx-fxml`) — layout định nghĩa bằng FXML, kiến trúc kiểu MVC |
| Build tool | Maven (kèm sẵn Maven Wrapper, không cần cài Maven riêng) |
| Cơ sở dữ liệu | SQLite (`sqlite-jdbc`) — file DB đóng gói sẵn trong resources |
| Xuất Excel | Apache POI (`poi-ooxml`) |
| Kiểm thử | JUnit 5 |
| IDE khuyến nghị | IntelliJ IDEA (project đã có sẵn cấu hình `.idea/`) |

## Yêu cầu môi trường

- JDK 20 trở lên đã cài đặt (đã kiểm thử chạy tốt trên JDK 25).
- Không cần cài Maven hay SQLite riêng — Maven Wrapper và file database đã được đóng gói sẵn trong project.

## Cách khởi động

Mở terminal tại thư mục gốc của project và chạy:

**Windows:**
```
.\mvnw.cmd clean javafx:run
```

## Đăng nhập

Tài khoản đăng nhập được lưu trong bảng `QuanLy` của file database `src/main/resources/database/hotelmanagerv2.db`.

Tài khoản test:
- **Tên đăng nhập:** `nhanvo`
- **Mật khẩu:** `nhanvo`

## Một số màn hình

<img width="1097" height="628" alt="Screenshot 2026-07-13 064224" src="https://github.com/user-attachments/assets/4932e52f-4352-4c53-bec8-f8ee52e04acb" />

<img width="1096" height="630" alt="Screenshot 2026-07-13 064322" src="https://github.com/user-attachments/assets/56c86626-88e5-4be2-9de5-8c62cd96b1ed" />
