package com.hao.technews.domain.model

/**
 * Danh mục bài viết (ví dụ: AI, Mobile, Security, Open Source…).
 *
 * [iconUrl] hiển thị icon danh mục, có thể null nếu dùng icon mặc định. [slug] dùng cho deep-link
 * và filter URL. [articleCount] là số bài đã publish trong danh mục – cache denormalized.
 */
data class Category(
        val id: CategoryId,
        val name: String,
        val slug: String,
        val description: String? = null,
        val iconUrl: String? = null,
        val articleCount: Int = 0,
)
