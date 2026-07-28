package com.hao.technews.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.hao.technews.di.DatabaseModule
import com.hao.technews.domain.model.ArticleId
import com.hao.technews.domain.model.UserId
import com.hao.technews.presentation.article.ArticleDetailViewModel
import com.hao.technews.presentation.article.ArticleListViewModel
import com.hao.technews.presentation.bookmark.BookmarkViewModel
import com.hao.technews.presentation.notification.NotificationViewModel
import com.hao.technews.presentation.profile.ProfileViewModel

/**
 * Factory thống nhất tạo tất cả ViewModels trong app.
 *
 * Cách dùng trong Composable:
 * ```kotlin
 * val factory = ViewModelFactory(DatabaseModule(context), currentUserId)
 * val viewModel: ArticleListViewModel = viewModel(factory = factory)
 * ```
 */
class ViewModelFactory(
        private val module: DatabaseModule,
        private val currentUserId: UserId,
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T =
            when {
                modelClass.isAssignableFrom(ArticleListViewModel::class.java) ->
                        ArticleListViewModel(
                                articleRepository = module.articleRepository,
                        ) as
                                T
                modelClass.isAssignableFrom(BookmarkViewModel::class.java) ->
                        BookmarkViewModel(
                                currentUserId = currentUserId,
                                bookmarkRepository = module.bookmarkRepository,
                        ) as
                                T
                modelClass.isAssignableFrom(NotificationViewModel::class.java) ->
                        NotificationViewModel(
                                currentUserId = currentUserId,
                                notificationDao = module.notificationDao,
                        ) as
                                T
                else ->
                        throw IllegalArgumentException(
                                "Không tìm thấy ViewModel: ${modelClass.simpleName}. " +
                                        "Dùng các factory riêng cho ArticleDetailViewModel và ProfileViewModel."
                        )
            }
}

/** Factory cho ArticleDetailViewModel – cần articleId. */
class ArticleDetailViewModelFactory(
        private val articleId: ArticleId,
        private val currentUserId: UserId,
        private val module: DatabaseModule,
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T =
            ArticleDetailViewModel(
                    articleId = articleId,
                    currentUserId = currentUserId,
                    articleRepository = module.articleRepository,
                    bookmarkRepository = module.bookmarkRepository,
                    likeDao = module.articleLikeDao,
                    ratingDao = module.articleRatingDao,
                    commentDao = module.commentDao,
            ) as
                    T
}

/** Factory cho ProfileViewModel – cần targetUserId. */
class ProfileViewModelFactory(
        private val targetUserId: UserId,
        private val currentUserId: UserId,
        private val module: DatabaseModule,
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T =
            ProfileViewModel(
                    targetUserId = targetUserId,
                    currentUserId = currentUserId,
                    userRepository = module.userRepository,
                    articleRepository = module.articleRepository,
                    userFollowDao = module.userFollowDao,
                    readingHistoryDao = module.readingHistoryDao,
            ) as
                    T
}
