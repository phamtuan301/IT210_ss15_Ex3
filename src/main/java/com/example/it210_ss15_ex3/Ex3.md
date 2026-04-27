1. Phân tích Input / Output
   Input từ URL (Query Parameters)
   | Parameter | Kiểu dữ liệu | Ý nghĩa                     |
   | --------- | ------------ | --------------------------- |
   | status    | String       | Trạng thái đơn hàng cần lọc |
   | page      | int          | Trang hiện tại              |
   | size      | int          | Số bản ghi mỗi trang        |
   | sortBy    | String       | Cột dùng để sắp xếp         |
   | direction | String       | asc / desc                  |
2. Output truyền xuống View

Model cần chứa:
| Attribute      | Ý nghĩa                           |
| -------------- | --------------------------------- |
| orders         | Danh sách đơn hàng trang hiện tại |
| currentPage    | Trang hiện tại                    |
| totalPages     | Tổng số trang                     |
| totalItems     | Tổng số đơn hàng                  |
| selectedStatus | Status đang filter                |
| sortBy         | Cột đang sort                     |
| direction      | Hướng sort                        |

2. Giải pháp Spring Data JPA sử dụng
   Pageable

Đóng gói:

page
size
sort
Page<T>

Đại diện kết quả phân trang:

page.getContent()
page.getTotalPages()
page.getTotalElements()
Sort

Xử lý sắp xếp động.


3. Thiết kế luồng xử lý
   Browser Request URL
   ↓
   OrderController nhận query params
   ↓
   Validate / sanitize tham số đầu vào
   ↓
   OrderService xử lý business logic + trap handling
   ↓
   OrderRepository truy vấn DB bằng Pageable
   ↓
   Trả Page<Order> về Service
   ↓
   Service xử lý page overflow nếu cần
   ↓
   Controller add Model
   ↓
   Render Thymeleaf/JSP

Bẫy 1 — Page âm / vượt giới hạn
Page âm
if (page < 0) page = 0;
Page vượt totalPages
if (page >= result.getTotalPages())

→ Query lại page cuối cùng.

Bẫy 2 — sortBy không tồn tại
Whitelist field hợp lệ
List.of("createdAt", "totalAmount")
Validate trước khi Sort
if (!ALLOWED_SORT_FIELDS.contains(sortBy)) {
sortBy = "createdAt";
}