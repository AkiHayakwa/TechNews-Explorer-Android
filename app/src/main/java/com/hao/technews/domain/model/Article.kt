package com.hao.technews.domain.model

import java.time.Instant

enum class ArticleStatus {
    DRAFT,
    PENDING_REVIEW,
    PUBLISHED,
    REJECTED,
}

/**
 * Bài viết tin tức.
 *
 * - [authorName] là cache denormalized để hiển thị nhanh, không cần join với [User].
 * - [categoryId] trỏ đến [Category]; [category] là tên cache.
 * - [slug] dùng cho deep-link / SEO.
 * - [summary] là đoạn tóm tắt ngắn (~2-3 câu) hiển thị ở danh sách bài viết.
 * - [viewCount] tăng mỗi khi user mở bài đọc.
 */
data class Article(
        val id: ArticleId,
        val slug: String,
        val title: String,
        val summary: String?,
        val content: String,
        val coverImageUrl: String?,
        val authorUserId: UserId,
        val authorName: String, // denormalized cache
        val authorAvatarUrl: String?, // denormalized cache
        val status: ArticleStatus,
        val tags: List<String>,
        val categoryId: CategoryId?,
        val category: String?, // denormalized cache
        val createdAt: Instant,
        val updatedAt: Instant?,
        val submittedAt: Instant?,
        val reviewedAt: Instant?,
        val reviewedByUserId: UserId?,
        val rejectionReason: String?,
        val viewCount: Int = 0,
        val likeCount: Int = 0,
        val commentCount: Int = 0,
        val averageRating: Double? = null,
)
