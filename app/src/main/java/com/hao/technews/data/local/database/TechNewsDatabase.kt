package com.hao.technews.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.hao.technews.data.local.converter.Converters
import com.hao.technews.data.local.dao.ArticleDao
import com.hao.technews.data.local.dao.ArticleLikeDao
import com.hao.technews.data.local.dao.ArticleRatingDao
import com.hao.technews.data.local.dao.BookmarkDao
import com.hao.technews.data.local.dao.CategoryDao
import com.hao.technews.data.local.dao.CommentDao
import com.hao.technews.data.local.dao.NotificationDao
import com.hao.technews.data.local.dao.ReadingHistoryDao
import com.hao.technews.data.local.dao.RoleChangeDao
import com.hao.technews.data.local.dao.UserDao
import com.hao.technews.data.local.dao.UserFollowDao
import com.hao.technews.data.local.entity.ArticleEntity
import com.hao.technews.data.local.entity.ArticleLikeEntity
import com.hao.technews.data.local.entity.ArticleRatingEntity
import com.hao.technews.data.local.entity.BookmarkEntity
import com.hao.technews.data.local.entity.CategoryEntity
import com.hao.technews.data.local.entity.CommentEntity
import com.hao.technews.data.local.entity.NotificationEntity
import com.hao.technews.data.local.entity.ReadingHistoryEntity
import com.hao.technews.data.local.entity.RoleChangeEntity
import com.hao.technews.data.local.entity.UserEntity
import com.hao.technews.data.local.entity.UserFollowEntity

@Database(
        entities =
                [
                        UserEntity::class,
                        ArticleEntity::class,
                        CommentEntity::class,
                        BookmarkEntity::class,
                        ArticleLikeEntity::class,
                        ArticleRatingEntity::class,
                        ReadingHistoryEntity::class,
                        RoleChangeEntity::class,
                        CategoryEntity::class,
                        NotificationEntity::class,
                        UserFollowEntity::class,
                ],
        version = 1,
        exportSchema = false,
)
@TypeConverters(Converters::class)
abstract class TechNewsDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun articleDao(): ArticleDao
    abstract fun commentDao(): CommentDao
    abstract fun bookmarkDao(): BookmarkDao
    abstract fun articleLikeDao(): ArticleLikeDao
    abstract fun articleRatingDao(): ArticleRatingDao
    abstract fun readingHistoryDao(): ReadingHistoryDao
    abstract fun roleChangeDao(): RoleChangeDao
    abstract fun categoryDao(): CategoryDao
    abstract fun notificationDao(): NotificationDao
    abstract fun userFollowDao(): UserFollowDao

    companion object {
        private const val DATABASE_NAME = "tech_news.db"

        @Volatile private var INSTANCE: TechNewsDatabase? = null

        fun getInstance(context: Context): TechNewsDatabase {
            return INSTANCE
                    ?: synchronized(this) {
                        Room.databaseBuilder(
                                        context.applicationContext,
                                        TechNewsDatabase::class.java,
                                        DATABASE_NAME,
                                )
                                .fallbackToDestructiveMigration()
                                .build()
                                .also { INSTANCE = it }
                    }
        }
    }
}
