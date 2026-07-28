package com.hao.technews.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity

/** Composite primary key: (user_id, article_id) – mỗi user chỉ có 1 entry / bài viết. */
@Entity(
        tableName = "reading_history",
        primaryKeys = ["user_id", "article_id"],
)
data class ReadingHistoryEntity(
        @ColumnInfo(name = "user_id") val userId: String,
        @ColumnInfo(name = "article_id") val articleId: String,
        @ColumnInfo(name = "last_read_at") val lastReadAt: Long,
        @ColumnInfo(name = "progress_percent") val progressPercent: Int = 0,
        @ColumnInfo(name = "read_duration_seconds") val readDurationSeconds: Int = 0,
)
