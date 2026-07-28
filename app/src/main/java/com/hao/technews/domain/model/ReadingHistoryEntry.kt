package com.hao.technews.domain.model

import java.time.Instant

/**
 * Lịch sử đọc bài viết của user.
 *
 * - [progressPercent] lưu tiến độ đọc (0–100) để resume "Tiếp tục đọc".
 * - [readDurationSeconds] tổng thời gian đọc (phục vụ analytics).
 */
data class ReadingHistoryEntry(
        val userId: UserId,
        val articleId: ArticleId,
        val lastReadAt: Instant,
        val progressPercent: Int = 0, // 0 – 100
        val readDurationSeconds: Int = 0,
)
