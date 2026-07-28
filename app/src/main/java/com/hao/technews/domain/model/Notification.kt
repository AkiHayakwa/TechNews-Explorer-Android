package com.hao.technews.domain.model

import java.time.Instant

/** Loại thông báo trong hệ thống. */
enum class NotificationType {
    /** Có bình luận mới trên bài viết của mình */
    COMMENT_ON_ARTICLE,
    /** Có người reply comment của mình */
    REPLY_TO_COMMENT,
    /** Bài viết được duyệt / từ chối bởi Admin */
    ARTICLE_STATUS_CHANGED,
    /** Người dùng mình follow có bài viết mới */
    NEW_ARTICLE_FROM_FOLLOWED,
    /** Admin thay đổi role của mình */
    ROLE_CHANGED,
}

/**
 * Thông báo in-app gửi đến một user cụ thể.
 *
 * [targetEntityId] là ID của đối tượng liên quan (articleId, commentId…). [isRead] đánh dấu user đã
 * xem thông báo chưa.
 */
data class Notification(
        val id: NotificationId,
        val recipientUserId: UserId,
        val type: NotificationType,
        val title: String,
        val body: String,
        val targetEntityId: String? = null,
        val isRead: Boolean = false,
        val createdAt: Instant,
        val readAt: Instant? = null,
)
