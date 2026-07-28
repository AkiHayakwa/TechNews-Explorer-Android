package com.hao.technews.presentation.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hao.technews.data.local.dao.ReadingHistoryDao
import com.hao.technews.data.local.dao.UserFollowDao
import com.hao.technews.data.local.entity.ReadingHistoryEntity
import com.hao.technews.data.local.entity.UserFollowEntity
import com.hao.technews.domain.model.Article
import com.hao.technews.domain.model.ArticleId
import com.hao.technews.domain.model.User
import com.hao.technews.domain.model.UserId
import com.hao.technews.domain.repository.ArticleRepository
import com.hao.technews.domain.repository.UserRepository
import java.time.Instant
import java.util.UUID
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class ProfileUiState(
        val user: User? = null,
        val isLoading: Boolean = true,
        val followerCount: Int = 0,
        val followingCount: Int = 0,
        val isFollowing: Boolean = false, // currentUser có follow targetUser không
        val recentHistory: List<ArticleId> = emptyList(),
        val errorMessage: String? = null,
)

class ProfileViewModel(
        private val targetUserId: UserId, // user đang xem profile của ai
        private val currentUserId: UserId, // user đang đăng nhập
        private val userRepository: UserRepository,
        private val articleRepository: ArticleRepository,
        private val userFollowDao: UserFollowDao,
        private val readingHistoryDao: ReadingHistoryDao,
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    /** Bài viết của tác giả (nếu họ là Contributor) */
    val authorArticles: StateFlow<List<Article>> =
            articleRepository
                    .observeByAuthor(targetUserId)
                    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    /** Số follower – tự cập nhật */
    val followerCount: StateFlow<Int> =
            userFollowDao
                    .observeFollowerCount(targetUserId)
                    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), 0)

    /** Có đang follow không – tự cập nhật */
    val isFollowing: StateFlow<Boolean> =
            userFollowDao
                    .observeIsFollowing(currentUserId, targetUserId)
                    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)

    init {
        loadProfile()
    }

    private fun loadProfile() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            val user = userRepository.getById(targetUserId)
            val recentHistory = readingHistoryDao.getRecent(currentUserId).map { it.articleId }
            _uiState.value =
                    _uiState.value.copy(
                            user = user,
                            recentHistory = recentHistory,
                            isLoading = false,
                            errorMessage = if (user == null) "Không tìm thấy người dùng" else null,
                    )
        }
    }

    fun onToggleFollow() {
        viewModelScope.launch {
            if (isFollowing.value) {
                userFollowDao.delete(currentUserId, targetUserId)
            } else {
                userFollowDao.insert(
                        UserFollowEntity(
                                id = UUID.randomUUID().toString(),
                                followerId = currentUserId,
                                followingId = targetUserId,
                                followedAt = Instant.now().toEpochMilli(),
                        )
                )
            }
        }
    }

    fun onArticleRead(articleId: ArticleId, progressPercent: Int, durationSeconds: Int) {
        viewModelScope.launch {
            readingHistoryDao.upsert(
                    ReadingHistoryEntity(
                            userId = currentUserId,
                            articleId = articleId,
                            lastReadAt = Instant.now().toEpochMilli(),
                            progressPercent = progressPercent,
                            readDurationSeconds = durationSeconds,
                    )
            )
        }
    }
}
