package com.hao.technews.presentation.article

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hao.technews.domain.model.Article
import com.hao.technews.domain.model.CategoryId
import com.hao.technews.domain.repository.ArticleRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/** Trạng thái filter tab danh sách bài viết */
enum class ArticleFilter {
    ALL,
    TRENDING
}

data class ArticleListUiState(
        val articles: List<Article> = emptyList(),
        val isLoading: Boolean = true,
        val searchQuery: String = "",
        val selectedCategoryId: CategoryId? = null,
        val filter: ArticleFilter = ArticleFilter.ALL,
        val errorMessage: String? = null,
)

@OptIn(ExperimentalCoroutinesApi::class)
class ArticleListViewModel(
        private val articleRepository: ArticleRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(ArticleListUiState())
    val uiState: StateFlow<ArticleListUiState> = _uiState.asStateFlow()

    private val _filter = MutableStateFlow(ArticleFilter.ALL)
    private val _selectedCategoryId = MutableStateFlow<CategoryId?>(null)

    /** Articles stream tự động đổi theo filter và category */
    val articles: StateFlow<List<Article>> =
            combine(
                            _filter,
                            _selectedCategoryId,
                    ) { filter, categoryId -> Pair(filter, categoryId) }
                    .flatMapLatest { (filter, categoryId) ->
                        when {
                            categoryId != null -> articleRepository.observeByCategory(categoryId)
                            filter == ArticleFilter.TRENDING -> articleRepository.observeTopViewed()
                            else -> articleRepository.observePublished()
                        }
                    }
                    .stateIn(
                            scope = viewModelScope,
                            started = SharingStarted.WhileSubscribed(5_000),
                            initialValue = emptyList(),
                    )

    fun onFilterChange(filter: ArticleFilter) {
        _filter.value = filter
        _selectedCategoryId.value = null
    }

    fun onCategorySelected(categoryId: CategoryId?) {
        _selectedCategoryId.value = categoryId
    }

    fun onSearch(query: String) {
        if (query.isBlank()) return
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            val results = articleRepository.search(query)
            _uiState.value =
                    _uiState.value.copy(
                            articles = results,
                            searchQuery = query,
                            isLoading = false,
                    )
        }
    }

    fun onSearchCleared() {
        _uiState.value = _uiState.value.copy(searchQuery = "", articles = emptyList())
    }
}
