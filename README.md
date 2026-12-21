# dev-ops-s18-ex02-request-tracing-mdc

## 1. Mục tiêu bài tập
Gắn mã định danh duy nhất (`requestId`) cho từng request thông qua `OncePerRequestFilter` và `MDC`, đồng thời cấu hình `logback-spring.xml` in `%X{requestId}` để dễ dàng truy vết toàn bộ log thuộc cùng một request.

## 2. Nguyên nhân lỗi và cách xử lý
- **Nguyên nhân:** `RequestIdFilter` đã tạo `UUID` cho mỗi request nhưng chưa đưa vào `MDC`, và pattern log chưa in `%X{requestId}`, dẫn đến các dòng log của cùng một request không có mã liên kết chung khi tìm kiếm.
- **Cách xử lý:** Put `requestId` vào `MDC` trước khi gọi `filterChain.doFilter(...)`, xóa khóa khỏi `MDC` trong khối `finally` để tránh rò rỉ ngữ cảnh giữa các request khi tái sử dụng thread, và thêm `%X{requestId}` vào pattern trong `logback-spring.xml`.

## 3. Hướng dẫn chạy và kiểm tra thử nghiệm
Khởi chạy ứng dụng:
```bash
mvn spring-boot:run
```

Gửi thử request tới endpoint kiểm tra:
```bash
curl -i -X POST "http://localhost:8080/api/orders/checkout?user=alice"
```

Quan sát console: các dòng log `Starting checkout flow`, `Validating payment balance`, và `Transaction Failed` của request đó sẽ cùng hiển thị một giá trị `reqId=<uuid>`.

