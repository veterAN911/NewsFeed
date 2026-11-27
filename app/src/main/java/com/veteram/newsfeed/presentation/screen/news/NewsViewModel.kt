package com.veteram.newsfeed.presentation.screen.news

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.veteram.newsfeed.domain.GetAllNewsUseCase
import com.veteram.newsfeed.domain.RefreshNewsUseCase
import com.veteram.newsfeed.domain.model.News
import com.veteram.newsfeed.presentation.common.toUserMessage
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class NewsUiState(
    val news: List<News> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class NewsViewModel @Inject constructor(
    getAllNews: GetAllNewsUseCase,
    private val refreshNews: RefreshNewsUseCase
) : ViewModel() {

    private val isLoading = MutableStateFlow(false)
    private val error = MutableStateFlow<String?>(null)

    val uiState: StateFlow<NewsUiState> = combine(
        getAllNews(),
        isLoading,
        error
    ) { news, loading, errorMessage ->
        NewsUiState(news = news, isLoading = loading, error = errorMessage)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = NewsUiState(isLoading = true)
    )

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            isLoading.value = true
            error.value = null
            refreshNews().onFailure { throwable ->
                error.value = throwable.toUserMessage()
            }
            isLoading.value = false
        }
    }
}
