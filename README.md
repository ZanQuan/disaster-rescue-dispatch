# Hệ thống điều phối cứu hộ thiên tai

Đồ án Công nghệ Thông tin, Khoa Công nghệ Thông tin. Học kỳ 2026-2027.

Xây dựng hệ thống điều phối cứu hộ thiên tai trên nền tảng web và di động, tối ưu phân bổ nguồn lực
bằng thuật toán tìm đường ngắn nhất (Dijkstra/A*).

- **Web** (cán bộ điều phối): bản đồ Leaflet, quản lý điểm tập kết, nguồn lực, đội cứu hộ, đánh dấu đường ngập/chặn, chạy phân bổ.
- **Android** (đội cứu hộ hiện trường): nhận nhiệm vụ, xem lộ trình trên bản đồ, gửi GPS và cập nhật trạng thái.
- **Backend** dùng chung: Spring Boot, REST API và WebSocket STOMP.
- Dữ liệu đường lấy từ OpenStreetMap khu vực TP. Đà Lạt, thuật toán Dijkstra/A*/Hungarian tự cài đặt.

> **Trạng thái:** mới có khung dự án. Các API đang trả **dữ liệu mẫu (stub)**, thuật toán chưa cài đặt.

## Nhóm thực hiện

| Họ và tên | MSSV | Phụ trách |
|---|---|---|
| Trần Văn Quân | 2401010399 | Thuật toán, đồ thị đường đi, phân bổ nguồn lực |
| Đinh Trần Ngọc Uyên | 2401010462 | Backend (Spring Boot), CSDL SQL Server, Web Leaflet |
| Lê Ngọc Lan Vy | 2401010511 | Ứng dụng Android (Java, osmdroid, Retrofit) |

## Công nghệ

Java 17+, Spring Boot 3, Spring Security + JWT, Spring Data JPA, WebSocket STOMP, SQL Server,
springdoc-openapi (Swagger), Leaflet, Android native (Java), osmdroid, Retrofit, OpenStreetMap, JGraphT (chỉ để đối chiếu kết quả).

## Cấu trúc thư mục

```
.
├── backend/            Spring Boot (API, WebSocket, thuật toán) và web Leaflet (resources/static)
│   └── src/main/java/com/rescuedispatch/
│       ├── controller/   REST API theo SRS mục 8 (đang là stub)
│       ├── dto/          đối tượng vào/ra của API
│       ├── config/       Security, WebSocket, Swagger
│       ├── routing/      đồ thị, Haversine, Dijkstra, A* (Java thuần)
│       ├── allocation/   Greedy, Weighted, Hungarian (Java thuần)
│       ├── service/      logic nghiệp vụ
│       └── websocket/    nhận và phát GPS qua STOMP
├── android/            project Android Studio (xem android/README.md)
├── data/               dữ liệu OSM của Đà Lạt, không commit (xem data/README.md)
└── docs/               SRS, Use Case, sơ đồ tuần tự, ghi chú CSDL
```

## Chạy backend

### 1. Cần cài

- **JDK 17 hoặc 21**
- **Maven 3.9+** (hoặc mở thư mục `backend/` bằng IntelliJ IDEA, IDE đã kèm Maven)
- **SQL Server 2019/2022** (bản Developer hoặc Express đều miễn phí) khi bắt đầu làm phần CSDL

### 2. Cấu hình máy của bạn

```bash
cd backend/src/main/resources
cp application-local.properties.example application-local.properties
```

Mở `application-local.properties` và sửa mật khẩu SQL Server, chuỗi bí mật JWT. File này đã nằm trong
`.gitignore`, **không bao giờ commit**.

Tạo CSDL rỗng (trong SQL Server Management Studio hoặc Azure Data Studio):

```sql
CREATE DATABASE rescue_dispatch;
```

Nếu không kết nối được SQL Server: bật SQL Server Authentication, bật giao thức TCP/IP trong
SQL Server Configuration Manager (cổng 1433) và khởi động lại dịch vụ SQL Server.

### 3. Chạy

```bash
cd backend
mvn spring-boot:run
```

Khung được cấu hình để khởi động được cả khi chưa bật SQL Server, nên bạn xem Swagger và trang web ngay được.

| Địa chỉ | Nội dung |
|---|---|
| http://localhost:8080/ | Trang web có bản đồ Leaflet, vẽ điểm tập kết mẫu từ API |
| http://localhost:8080/swagger-ui.html | Toàn bộ API, thử gọi trực tiếp |
| http://localhost:8080/v3/api-docs | Mô tả API dạng JSON (dùng để sinh client nếu cần) |

### 4. Chạy test

```bash
cd backend
mvn test
```

Các test hiện có không cần SQL Server. `HungarianAllocatorTest` đang bị tắt bằng `@Disabled`, bỏ dòng đó
khi cài đặt xong thuật toán.

## Thử nhanh API

Đăng nhập (stub, mật khẩu bất kỳ, username bắt đầu bằng `team` sẽ ra vai trò RESCUE_TEAM):

```bash
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"team01","password":"123456"}'
```

## Quy ước làm việc với Git

- Không commit thẳng vào `main`. Mỗi việc một nhánh: `feature/<việc>` hoặc `fix/<việc>`,
  ví dụ `feature/dijkstra`, `feature/android-mission-list`.
- Làm xong tạo **Pull Request**, nhờ ít nhất một bạn xem rồi mới gộp.
- Commit nhỏ, thông điệp rõ: `Them thuat toan Dijkstra`, `Sua loi dang nhap Android`.
- Trước khi bắt đầu làm: `git pull origin main` để lấy code mới nhất.
- **Không commit:** mật khẩu, `application-local.properties`, file OSM lớn, thư mục `target/`, `build/`.
- Khi đổi định dạng API, sửa cả Swagger (controller/DTO) và thông báo cho người làm Android.

## Tài liệu

- Đặc tả yêu cầu: `docs/SRS_v1_1.docx`
- Sơ đồ Use Case: `docs/diagrams/Use_case.drawio`
- Sơ đồ tuần tự (11 sơ đồ): `docs/diagrams/So_do_tuan_tu.drawio`, ảnh trong `docs/diagrams/png/`, bản PDF cùng thư mục
- Mở file `.drawio` bằng ứng dụng draw.io hoặc https://app.diagrams.net

## Việc cần làm tiếp

- [ ] Viết `docs/db/schema.sql` từ thiết kế 16 bảng ở SRS mục 7
- [ ] Nạp đồ thị OSM khi khởi động (`GraphService`)
- [ ] Cài đặt Dijkstra, A*, đối chiếu JGraphT (`routing/`)
- [ ] Cài đặt Greedy, Weighted, Hungarian và bật test (`allocation/`)
- [ ] Đăng nhập thật: BCrypt, JWT, phân quyền RBAC (`SecurityConfig`)
- [ ] Thay các controller stub bằng service và repository thật
- [ ] Web: màn hình đăng nhập, quản lý điểm tập kết, bản đồ điều phối
- [ ] Android: tạo project, đăng nhập, danh sách nhiệm vụ, bản đồ lộ trình, GPS

## Ghi nguồn

Dữ liệu bản đồ © OpenStreetMap contributors (ODbL).
