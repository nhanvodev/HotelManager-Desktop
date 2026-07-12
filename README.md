# HotelManager Desktop

Ứng dụng desktop quản lý khách sạn: quản lý phòng, loại phòng, khách hàng, nhân viên, chức vụ, đặt phòng, phương thức thanh toán và hóa đơn.

![Ảnh màn hình đăng nhập](docs/screenshots/login.png)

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

![Ảnh màn hình dashboard](docs/screenshots/dashboard.png)

![Ảnh màn hình quản lý đặt phòng](docs/screenshots/booking.png)
