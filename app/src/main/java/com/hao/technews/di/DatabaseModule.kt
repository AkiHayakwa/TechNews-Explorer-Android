package com.hao.technews.di

import android.content.Context
import com.hao.technews.data.local.database.TechNewsDatabase
import com.hao.technews.data.repository.ArticleRepositoryImpl
import com.hao.technews.data.repository.BookmarkRepositoryImpl
import com.hao.technews.data.repository.UserRepositoryImpl
import com.hao.technews.domain.repository.ArticleRepository
import com.hao.technews.domain.repository.BookmarkRepository
import com.hao.technews.domain.repository.UserRepository

/**
 * Manual DI container – cung cấp singleton instances cho toàn app.
 *
 * Cách dùng:
 * ```kotlin
 * // Trong Application.onCreate() hoặc Activity:
 * val container = DatabaseModule(context)
 * val articleRepo = container.articleRepository
 * ```
 *
 * Khi app trưởng thành hơn, có thể replace bằng Hilt bằng cách:
 * 1. Thêm Hilt dependency
 * 2. Chuyển class này thành @Module @InstallIn(SingletonComponent::class)
 * 3. Đổi properties thành @Provides @Singleton fun
 */
class DatabaseModule(context: Context) {

    private val database: TechNewsDatabase = TechNewsDatabase.getInstance(context)

    // ── DAOs ─────────────────────────────────────────────────────────────────

    val userDao
        get() = database.userDao()
    val articleDao
        get() = database.articleDao()
    val commentDao
        get() = database.commentDao()
    val bookmarkDao
        get() = database.bookmarkDao()
    val articleLikeDao
        get() = database.articleLikeDao()
    val articleRatingDao
        get() = database.articleRatingDao()
    val readingHistoryDao
        get() = database.readingHistoryDao()
    val roleChangeDao
        get() = database.roleChangeDao()
    val categoryDao
        get() = database.categoryDao()
    val notificationDao
        get() = database.notificationDao()
    val userFollowDao
        get() = database.userFollowDao()

    // ── Repositories ─────────────────────────────────────────────────────────

    val articleRepository: ArticleRepository by lazy { ArticleRepositoryImpl(articleDao) }

    val userRepository: UserRepository by lazy { UserRepositoryImpl(userDao) }

    val bookmarkRepository: BookmarkRepository by lazy { BookmarkRepositoryImpl(bookmarkDao) }
}
