Phần 1 – Kịch bản lỗi 

Nếu không cấu hình đúng, hệ thống quản lý bác sĩ có thể gặp các lỗi sau:

1. Sai vị trí ảnh đại diện: Nếu ảnh không đặt trong thư mục src/main/resources/static/images, giao diện HTML sẽ không hiển thị avatar của bác sĩ.

2. Sai cấu hình Port hoặc Context Path: Nếu quên đổi server.port=8081 hoặc server.servlet.context-path=/med-manager, ứng dụng có thể xung đột với dịch vụ khác đang chạy trên 8080 hoặc không truy cập đúng đường dẫn.

3. Thiếu dependency trong build.gradle: Nếu quên thêm spring-boot-starter-web, ứng dụng sẽ không khởi động được server web; nếu thiếu Lombok, code sẽ báo lỗi vì không tìm thấy getter/setter.