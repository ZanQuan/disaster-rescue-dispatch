# Cơ sở dữ liệu

Thiết kế 16 bảng nằm ở **SRS mục 7**. Khi bắt đầu làm phần CSDL, viết script tạo bảng vào file
`schema.sql` trong thư mục này để cả nhóm tạo CSDL giống nhau trên máy mình.

Trong `application.properties`, Hibernate đang để `ddl-auto=none`, nghĩa là Hibernate **không tự tạo bảng**.
