# Ứng dụng Android (đội cứu hộ)

Thư mục này dành cho project Android Studio. Người phụ trách tạo project tại đây:

1. Android Studio -> **New Project** -> **Empty Views Activity**, ngôn ngữ **Java**.
2. Name: `RescueTeamApp`, package: `com.rescuedispatch.rescueteam`, Minimum SDK: API 26 trở lên.
3. **Save location** chọn đúng thư mục `android/` của repo này.

## Thư viện (SRS mục 12)

Trong `app/build.gradle` thêm:

```gradle
implementation 'org.osmdroid:osmdroid-android:6.1.20'
implementation 'com.squareup.retrofit2:retrofit:2.11.0'
implementation 'com.squareup.retrofit2:converter-gson:2.11.0'
implementation 'com.squareup.okhttp3:logging-interceptor:4.12.0'
implementation 'com.google.android.gms:play-services-location:21.3.0'
```

Số phiên bản có thể cũ, Android Studio sẽ gợi ý bản mới hơn thì nâng được.

## Kết nối tới backend khi chạy trên máy ảo

- Máy ảo (emulator) gọi máy tính qua địa chỉ **`10.0.2.2`**, không phải `localhost`:
  base URL của Retrofit là `http://10.0.2.2:8080/api/v1/`.
- WebSocket STOMP của backend: `ws://10.0.2.2:8080/ws/websocket`.
- Chạy HTTP không mã hóa trên Android 9 trở lên cần bật cleartext trong `AndroidManifest.xml`:
  `android:usesCleartextTraffic="true"` (chỉ dùng khi phát triển).
- Khai báo quyền trong `AndroidManifest.xml`: `INTERNET`, `ACCESS_FINE_LOCATION`,
  `ACCESS_COARSE_LOCATION`, `FOREGROUND_SERVICE`.
- Nếu chạy trên điện thoại thật cùng mạng Wi-Fi, thay `10.0.2.2` bằng địa chỉ IP của máy tính.

## Làm việc song song với backend

Backend đã có các endpoint stub trả dữ liệu mẫu (xem Swagger sau khi chạy backend), nên có thể làm
màn hình đăng nhập và danh sách nhiệm vụ ngay mà chưa cần chờ backend thật. Tài khoản thử:
username bắt đầu bằng `team` (ví dụ `team01`), mật khẩu bất kỳ, sẽ nhận vai trò RESCUE_TEAM.

## Cấu trúc package gợi ý

`api` (Retrofit), `model`, `ui` (Activity/Fragment), `service` (GPS foreground service, WebSocket), `util`.
