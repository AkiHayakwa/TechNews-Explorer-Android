package com.hao.technews.presentation.bookmark

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hao.technews.domain.model.Bookmark
import com.hao.technews.domain.model.UserId
import com.hao.technews.domain.repository.BookmarkRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class BookmarkViewModel(
        private val currentUserId: UserId,
        private val bookmarkRepository: BookmarkRepository,
) : ViewModel() {

    /** Danh sách bookmark – tự cập nhật khi thêm/xóa */
    val bookmarks: StateFlow<List<Bookmark>> =
            bookmarkRepository
                    .observeByUser(currentUserId)
                    .stateIn(
                            scope = viewModelScope,
                            started = SharingStarted.WhileSubscribed(5_000),
                            initialValue = emptyList(),
                    )

    fun onRemoveBookmark(articleId: String) {
        viewModelScope.launch { bookmarkRepository.delete(currentUserId, articleId) }
    }

    fun onClearAll() {
        viewModelScope.launch { bookmarkRepository.deleteAll(currentUserId) }
    }
}
