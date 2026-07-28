## Nghiệp vụ phân quyền người dùng

App TechNews Explorer có 3 nhóm người dùng chính với quyền hạn và giao diện khác nhau: **Reader**, **Contributor/Author**, và **Admin**.

---

### 1. Nhóm Độc giả (Reader) – "Người hưởng thụ"

- **Mô tả**: Người dùng cơ bản, chiếm số lượng đông nhất.
- **Quyền hạn chức năng**
  - **Xem tin tức**
    - Xem danh sách tin tức mới nhất / nổi bật.
    - Tìm kiếm tin tức theo từ khóa.
    - Lọc tin theo chủ đề (category, tag).
  - **Đọc bài viết**
    - Xem chi tiết nội dung bài viết.
  - **Tương tác**
    - Bình luận bài viết.
    - Đánh giá bài viết (Rating / Like).
  - **Cá nhân hóa**
    - Bookmark (Lưu tin) để đọc sau.
    - Xem lịch sử đọc (recently viewed).
- **Giao diện**
  - Chỉ thấy:
    - Luồng tin (feed hoặc list/news).
    - Màn hình chi tiết bài viết.
    - Các nút tương tác cơ bản: Like, Bookmark, Comment.
  - **Không** thấy:
    - Nút quản lý nội dung.
    - Nút đăng bài mới.

---

### 2. Nhóm Người đăng tin (Contributor / Author) – "Người sáng tạo"

- **Mô tả**: Chuyên gia công nghệ hoặc cộng tác viên có quyền tạo nội dung.
- **Quyền hạn chức năng**
  - **Bao gồm toàn bộ quyền của Reader.**
  - **Creator Studio**
    - Truy cập khu vực riêng "Creator Studio" để quản lý bài viết của mình.
  - **Soạn thảo bài viết**
    - Tạo bài viết mới: Tiêu đề, nội dung, ảnh bìa (thumbnail), tags, category.
    - Lưu nháp (draft) bài viết.
  - **Quản lý bài viết cá nhân**
    - Xem danh sách bài viết của chính mình.
    - Xem trạng thái bài viết:
      - Đã đăng (Published).
      - Đang chờ duyệt (Pending Review).
      - Bị từ chối (Rejected) kèm lý do.
    - Chỉnh sửa bài viết của mình (ở trạng thái Draft hoặc Rejected, tùy rule).
- **Giao diện**
  - Có thêm:
    - Nút **"Viết bài mới"** (thường là Floating Action Button – FAB) trong feed hoặc trong Creator Studio.
    - Tab / màn hình quản lý bài viết cá nhân (My Articles / Creator Studio).

---

### 3. Nhóm Quản trị viên (Admin) – "Người cầm cân nảy mực"

- **Mô tả**: Người quản lý nội dung và người dùng, đảm bảo chất lượng hệ thống.
- **Quyền hạn chức năng**
  - **Phê duyệt bài viết**
    - Xem danh sách các bài viết do Contributor gửi lên (Pending Review).
    - Thao tác:
      - Duyệt (Approve) → bài xuất hiện trên Trang chủ / feed chính.
      - Từ chối (Reject) → kèm lý do, trả về cho tác giả.
  - **Quản lý nội dung**
    - Xóa / ẩn các bình luận vi phạm.
    - Xóa / ẩn các bài viết vi phạm chính sách.
  - **Quản lý người dùng**
    - Xem danh sách người dùng.
    - Nâng cấp vai trò:
      - Reader → Contributor (cấp quyền đăng bài).
    - (Tuỳ chọn) Hạ cấp Contributor → Reader nếu vi phạm nặng.
- **Giao diện**
  - Có menu riêng **"Admin Dashboard"**:
    - Tab phê duyệt bài viết.
    - Tab quản lý bình luận.
    - Tab quản lý người dùng / phân quyền.

---

## Task triển khai (high-level)

- **Task 1 – Thiết kế mô hình phân quyền**
  - Định nghĩa enum / sealed class `UserRole` với các giá trị: `READER`, `CONTRIBUTOR`, `ADMIN`.
  - Xác định rule hiển thị UI và chặn action theo từng role.

- **Task 2 – Thiết kế navigation & luồng màn hình**
  - Reader: News Feed, Article Detail, Bookmark, History.
  - Contributor: thêm Creator Studio + Create/Edit Article Flow.
  - Admin: thêm Admin Dashboard (Review Articles, Manage Comments, Manage Users).

- **Task 3 – Thiết kế model & API cho bài viết**
  - Model Article (id, title, content, author, status, createdAt, updatedAt, tags...).
  - Trạng thái bài viết: Draft, PendingReview, Published, Rejected.

- **Task 4 – Thiết kế model & API cho bình luận, rating, bookmark**
  - Comment: tạo / xóa / load danh sách.
  - Rating / Like: API hoặc local state + sync.
  - Bookmark + History: lưu local (Room) +/hoặc server.

- **Task 5 – Thiết kế màn hình Reader**
  - News Feed + search + filter.
  - Article Detail với comment, like, bookmark.

- **Task 6 – Thiết kế màn hình Contributor (Creator Studio)**
  - Danh sách bài viết của tôi + trạng thái.
  - Màn hình soạn thảo / chỉnh sửa bài.
  - Flow gửi bài để duyệt (Submit for Review).

- **Task 7 – Thiết kế màn hình Admin Dashboard**
  - Danh sách bài Pending Review + action Approve/Reject.
  - Quản lý bình luận (lọc, xóa).
  - Quản lý user (promote Reader → Contributor).

- **Task 8 – Áp dụng vào kiến trúc MVVM + Clean**
  - Với mỗi nhóm nghiệp vụ (Articles, Comments, Users/Roles):
    - `data` layer: API, DTO, repository implementation.
    - `domain` layer: entity, use case (approveArticle, submitArticle, promoteUser...).
    - `presentation` layer: ViewModel + UI screen tương ứng cho Reader / Contributor / Admin.

