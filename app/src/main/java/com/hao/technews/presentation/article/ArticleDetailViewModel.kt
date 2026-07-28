package com.hao.technews.presentation.article

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hao.technews.data.local.dao.ArticleLikeDao
import com.hao.technews.data.local.dao.ArticleRatingDao
import com.hao.technews.data.local.dao.CommentDao
import com.hao.technews.data.local.entity.ArticleLikeEntity
import com.hao.technews.data.local.mapper.toDomain
import com.hao.technews.domain.model.Article
import com.hao.technews.domain.model.ArticleId
import com.hao.technews.domain.model.Comment
import com.hao.technews.domain.model.UserId
import com.hao.technews.domain.repository.ArticleRepository
import com.hao.technews.domain.repository.BookmarkRepository
import java.time.Instant
import java.util.UUID
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class ArticleDetailUiState(
        val article: Article? = null,
        val isLoading: Boolean = true,
        val comments: List<Comment> = emptyList(),
        val isBookmarked: Boolean = false,
        val isLiked: Boolean = false,
        val userRating: Int? = null, // 1–5, null = chưa đánh giá
        val averageRating: Double? = null,
        val errorMessage: String? = null,
)

class ArticleDetailViewModel(
        private val articleId: ArticleId,
        private val currentUserId: UserId,
        private val articleRepository: ArticleRepository,
        private val bookmarkRepository: BookmarkRepository,
        private val likeDao: ArticleLikeDao,
        private val ratingDao: ArticleRatingDao,
        private val commentDao: CommentDao,
) : ViewModel() {

    private val _uiState = MutableStateFlow(ArticleDetailUiState())
    val uiState: StateFlow<ArticleDetailUiState> = _uiState.asStateFlow()

    /** Bookmark state – tự cập nhật */
    val isBookmarked: StateFlow<Boolean> =
            bookmarkRepository
                    .observeIsBookmarked(currentUserId, articleId)
                    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)

    /** Like state – tự cập nhật */
    val isLiked: StateFlow<Boolean> =
            likeDao.observeIsLiked(currentUserId, articleId)
                    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)

    /** Rating trung bình – tự cập nhật */
    val averageRating: StateFlow<Double?> =
            ratingDao
                    .observeAverageRating(articleId)
                    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    /** Top-level comments – tự cập nhật */
    val comments: StateFlow<List<Comment>> =
            commentDao
                    .observeTopLevel(articleId)
                    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
                    .let { flow ->
                        MutableStateFlow<List<Comment>>(emptyList()).also { mapped ->
                            viewModelScope.launch {
                                flow.collect { entities ->
                                    mapped.value = entities.map { it.toDomain() }
                                }
                            }
                        }
                    }

    init {
        loadArticle()
    }

    private fun loadArticle() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            val article = articleRepository.getById(articleId)
            val userRating = ratingDao.getUserRating(currentUserId, articleId)?.value
            _uiState.value =
                    _uiState.value.copy(
                            article = article,
                            userRating = userRating,
                            isLoading = false,
                            errorMessage = if (article == null) "Không tìm thấy bài viết" else null,
                    )
            // Tăng view count
            if (article != null) articleRepository.incrementViewCount(articleId)
        }
    }

    fun onToggleBookmark() {
        viewModelScope.launch {
            if (isBookmarked.value) {
                bookmarkRepository.delete(currentUserId, articleId)
            } else {
                bookmarkRepository.save(
                        com.hao.technews.domain.model.Bookmark(
                                id = UUID.randomUUID().toString(),
                                userId = currentUserId,
                                articleId = articleId,
                                bookmarkedAt = Instant.now(),
                        )
                )
            }
        }
    }

    fun onToggleLike() {
        viewModelScope.launch {
            if (isLiked.value) {
                likeDao.delete(currentUserId, articleId)
            } else {
                likeDao.insert(
                        ArticleLikeEntity(
                                id = UUID.randomUUID().toString(),
                                userId = currentUserId,
                                articleId = articleId,
                                likedAt = Instant.now().toEpochMilli(),
                        )
                )
            }
        }
    }

    fun onRate(stars: Int) {
        if (stars !in 1..5) return
        viewModelScope.launch {
            val existing = ratingDao.getUserRating(currentUserId, articleId)
            ratingDao.upsert(
                    com.hao.technews.data.local.entity.ArticleRatingEntity(
                            id = existing?.id ?: UUID.randomUUID().toString(),
                            userId = currentUserId,
                            articleId = articleId,
                            value = stars,
                            ratedAt = existing?.ratedAt ?: Instant.now().toEpochMilli(),
                            updatedAt =
                                    if (existing != null) Instant.now().toEpochMilli() else null,
                    )
            )
            _uiState.value = _uiState.value.copy(userRating = stars)
        }
    }
}
