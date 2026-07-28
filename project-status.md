## Trạng thái hiện tại của dự án TechNewsExplorer

### 1. Kiến trúc tổng thể

- **Kiểu kiến trúc**: Kotlin, Android, Jetpack Compose, theo hướng **MVVM + Clean-ish**.
- **Các layer chính**:
  - **Data layer**: `data/local/**` (Room database, entity, dao, converters, mappers) + `data/repository/**`.
  - **Domain layer**: `domain/model/**`, `domain/repository/**`.
  - **Presentation layer**: `presentation/**` (ViewModel cho từng feature, `ViewModelFactory`).
  - **DI**: `di/DatabaseModule.kt` cung cấp singleton `TechNewsDatabase`, DAO và repository cho ViewModel.
- **Chưa có**: Remote layer (`data/remote`, API client) và use case layer tách riêng.

### 2. Data layer – Mức độ hoàn chỉnh

- **Entities (`data/local/entity`)**
  - Đã thiết kế đầy đủ cho:
    - `UserEntity`, `ArticleEntity`, `CommentEntity`, `BookmarkEntity`,
      `ArticleLikeEntity`, `ArticleRatingEntity`, `ReadingHistoryEntity`,
      `RoleChangeEntity`, `CategoryEntity`, `NotificationEntity`, `UserFollowEntity`.
  - Có index, khóa ngoại và cấu trúc bảng hợp lý cho các nghiệp vụ: bài viết, người dùng, bình luận, like, rating, follow, thông báo, lịch sử đọc, thay đổi vai trò.

- **DAOs (`data/local/dao`)**
  - Đã triển khai **rất đầy đủ**:
    - `ArticleDao`: CRUD, observer theo status, category, author, top viewed, search, tăng view, xóa.
    - `UserDao`: upsert, observe theo id/role, cập nhật role, active, xóa.
    - `CommentDao`: đọc comment top-level/reply, soft delete/hard delete, cập nhật like_count, xóa theo bài.
    - `BookmarkDao`: insert/delete, observe danh sách bookmark theo user, check isBookmarked, xóa theo user.
    - `ArticleLikeDao`: insert/delete, check/isLiked, đếm like theo bài.
    - `ArticleRatingDao`: upsert rating, observe/get rating người dùng, observe trung bình & số lượng rating.
    - `ReadingHistoryDao`: upsert lịch sử đọc, observe theo user, lấy recent, xóa theo user.
    - `RoleChangeDao`: lưu và quan sát lịch sử thay đổi vai trò.
    - `CategoryDao`: upsert, observe danh sách, get theo id/slug, cập nhật articleCount.
    - `NotificationDao`: insert/observe thông báo theo user, unread, unreadCount, mark read/mark all, delete.
    - `UserFollowDao`: follow/unfollow, isFollowing, follower/following count, danh sách follower/following.

- **Database & Converters**
  - `TechNewsDatabase`: đăng ký đầy đủ tất cả entity + DAO.
  - `Converters`: xử lý `Instant` và `List<String>` cho Room.
  - `DatabaseModule`: tạo singleton database + expose từng DAO và 3 repository chính.

- **Mappers (`data/local/mapper`)**
  - Đã có:
    - `ArticleMapper`: `ArticleEntity ↔ Article`.
    - `BookmarkMapper`: `BookmarkEntity ↔ Bookmark`.
    - `UserMapper`: `UserEntity ↔ User`.
    - `CommentMapper`: `CommentEntity ↔ Comment`.
  - **Chưa có mappers domain riêng cho**: `ArticleLike`, `ArticleRating`, `ReadingHistoryEntry`, `RoleChange`, `Category`, `Notification`, `UserFollow` (một phần mapping được xử lý trực tiếp trong ViewModel).

- **Repositories (`data/repository`)**
  - Đã cài đặt theo đúng interface domain:
    - `ArticleRepositoryImpl` dùng `ArticleDao` + mapper.
    - `BookmarkRepositoryImpl` dùng `BookmarkDao` + mapper.
    - `UserRepositoryImpl` dùng `UserDao` + mapper.
  - **Chưa có repository cho**: Notification, Comment, Like, Rating, ReadingHistory, RoleChange, Category, UserFollow
    - Các phần này hiện tại ViewModel gọi DAO trực tiếp (vẫn chạy được nhưng chưa “sạch” Clean Architecture).

### 3. Domain layer – Mức độ hoàn chỉnh

- **Domain models (`domain/model`)**
  - Đã định nghĩa chi tiết:
    - Bài viết & phân loại: `Article`, `ArticleStatus`, `Category`.
    - Người dùng & phân quyền: `User`, `UserRole`, `RoleChange`.
    - Tương tác: `Comment`, `Bookmark`, `ArticleLike`, `ArticleRating`.
    - Hành vi người dùng: `ReadingHistoryEntry`, `UserFollow`.
    - Thông báo: `Notification`, `NotificationType`.
    - Các `typealias` cho ID: `UserId`, `ArticleId`, `CommentId`, v.v.
  - Các model đi kèm comment & ý nghĩa nghiệp vụ rõ ràng → domain được suy nghĩ kỹ.

- **Repository interfaces (`domain/repository`)**
  - Đã có:
    - `ArticleRepository`, `BookmarkRepository`, `UserRepository` với các hàm observe/get/save/delete/… khá đầy đủ cho core nghiệp vụ.
  - Chưa có interface cho:
    - Notification, Comment, Like, Rating, ReadingHistoryEntry, RoleChange, Category, UserFollow.

- **Use case layer**
  - Chưa có package use case riêng (`domain/usecase`).
  - Logic use case hiện được cài trực tiếp trong ViewModel hoặc trong repository.

### 4. Presentation layer – Mức độ hoàn chỉnh

- **ViewModels (`presentation/**`)**
  - `ArticleListViewModel`:
    - Quan sát danh sách bài viết đã publish.
    - Hỗ trợ filter: ALL, TRENDING (top viewed), theo category.
    - Hỗ trợ search theo từ khóa (title + summary).
  - `ArticleDetailViewModel`:
    - Load chi tiết bài viết, nếu không có thì báo lỗi.
    - Tự tăng `view_count` khi xem.
    - Bookmark: quan sát + toggle bookmark với user hiện tại.
    - Like: quan sát + toggle like.
    - Rating: lưu rating user, quan sát average rating + count.
    - Comment: load danh sách comment top-level.
  - `BookmarkViewModel`:
    - Quan sát danh sách bookmark theo user.
    - Xóa một bookmark hoặc xóa toàn bộ bookmark của user.
  - `ProfileViewModel`:
    - Load thông tin user (profile đang xem) và bài viết của tác giả.
    - Follow/unfollow + đếm follower qua `UserFollowDao`.
    - Ghi lịch sử đọc (articleId, progressPercent, durationSeconds) qua `ReadingHistoryDao`.
    - Đọc danh sách `articleId` đã đọc gần đây.
  - `NotificationViewModel`:
    - Quan sát danh sách thông báo của user.
    - Badge số thông báo chưa đọc (`unreadCount`).
    - Mark một thông báo đã đọc, mark all read, xóa thông báo.

- **ViewModelFactory & DI presentation**
  - `ViewModelFactory` cung cấp:
    - `ArticleListViewModel`, `BookmarkViewModel`, `NotificationViewModel`.
  - Các ViewModel có tham số như `ArticleDetailViewModel`, `ProfileViewModel` có factory riêng.
  - Tất cả sử dụng `DatabaseModule` để lấy database, DAO, repository (manual DI, sẵn sàng để nâng cấp lên Hilt sau này).

- **UI Compose & Navigation**
  - `MainActivity` vẫn đang ở mức template (`Greeting("Hello Android")`).
  - Chưa có:
    - NavHost/navigation graph.
    - Các composable screen cụ thể cho: Article list, Article detail, Bookmark, Profile, Notifications, Admin/Contributor flows.

### 5. Các tính năng chính đã có ở mức logic

- **Đọc tin tức**
  - Danh sách bài viết đã publish, filter trending/category, search theo từ khóa.
  - Chi tiết bài viết: xem nội dung, tăng view.
- **Tương tác bài viết**
  - Bookmark bài, bỏ bookmark.
  - Like/unlike bài.
  - Rating bài (1–5 sao), theo dõi điểm trung bình và số lượt đánh giá.
  - Bình luận (top-level) cho bài viết.
- **Cá nhân hóa người dùng**
  - Danh sách bookmark cá nhân.
  - Lịch sử đọc gần đây (danh sách articleId + metadata).
  - Follow/unfollow tác giả, đếm follower.
- **Thông báo**
  - Danh sách notification cho user.
  - Badge số lượng thông báo chưa đọc.
  - Đánh dấu đã đọc / đọc tất cả / xóa thông báo.

### 6. Những phần đang dở dang hoặc chưa triển khai

- **Remote/API layer**
  - Chưa có `data/remote`, Retrofit/API service, DTO, cơ chế sync server.
  - Hiện tại ứng dụng ở trạng thái **local-first** (chỉ Room).

- **Domain “sạch” cho các nghiệp vụ phụ**
  - Chưa có repository interface + implementation + mapper domain cho:
    - Notification, Comment, Like, Rating, ReadingHistoryEntry, RoleChange, Category, UserFollow.
  - Một số mapping domain (ví dụ `Notification`) được xử lý trực tiếp trong ViewModel thay vì qua mapper chung.

- **Use case layer riêng**
  - Chưa tách các luồng nghiệp vụ thành use case (ví dụ: `ToggleBookmark`, `RateArticle`, `FollowUser`, `MarkNotificationRead`, `PromoteUserRole`…).

- **UI & Navigation**
  - Chưa xây dựng:
    - Hệ thống màn hình Compose cho từng feature (reader, contributor, admin).
    - Navigation graph & bottom bar/tab dành cho các vai trò người dùng.
  - Hiện dự án đang ở bước: **hoàn thiện domain + data + ViewModel trước, UI sẽ làm sau**.

### 7. Tóm tắt ngắn gọn

- Bạn đã hoàn thiện **Room + domain model + ViewModel** cho hầu hết nghiệp vụ quan trọng của một app đọc tin công nghệ (bài viết, bookmark, tương tác, profile, thông báo, follow, lịch sử đọc).
- Data layer và domain core (Article/User/Bookmark) rất chắc, kiến trúc rõ ràng, dễ mở rộng.
- Các phần còn thiếu chủ yếu là:
  - Remote/API layer.
  - Repository + use case domain cho các nghiệp vụ phụ.
  - UI Compose thực tế & navigation để biến toàn bộ logic này thành trải nghiệm hoàn chỉnh cho người dùng cuối.

