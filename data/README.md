# Dữ liệu bản đồ (OpenStreetMap)

File dữ liệu đường của TP. Đà Lạt **không đưa lên GitHub** vì nặng (GitHub chặn file trên 100 MB).
Các đuôi `.osm`, `.pbf`, `.osm.pbf` đã nằm trong `.gitignore`.

## Cách lấy dữ liệu

1. Vào https://extract.bbbike.org, kéo chọn khung bao quanh TP. Đà Lạt, chọn định dạng **OSM PBF**,
   nhập email để nhận link tải. Hoặc tải bản Việt Nam tại https://download.geofabrik.de/asia/vietnam.html
   rồi cắt vùng Đà Lạt bằng công cụ `osmium`.
2. Đặt file vào thư mục này với tên `dalat.osm.pbf` (hoặc đổi `app.graph.osm-file` trong
   `application-local.properties`).
3. Cả nhóm dùng **cùng một file** để kết quả thuật toán giống nhau. Ghi lại ngày tải và vùng chọn
   (tọa độ khung bao) vào đây:

   - Ngày tải: ...
   - Khung bao (min lat, min lng, max lat, max lng): ...

## Ghi nguồn

Dữ liệu © OpenStreetMap contributors, giấy phép ODbL. Báo cáo và giao diện bản đồ cần ghi nguồn này.
