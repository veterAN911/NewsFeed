package com.veteram.newsfeed.presentation.screen.oneNews

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.veteram.newsfeed.domain.GetOneNewsUseCase
import com.veteram.newsfeed.domain.model.News
import com.veteram.newsfeed.presentation.common.toUserMessage
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class OneNewsUiState(
    val news: News? = null,
    val isLoading: Boolean = true,
    val error: String? = null
)

@HiltViewModel
class OneNewsViewModel @Inject constructor(
    private val getOneNews: GetOneNewsUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val newsId: Int = checkNotNull(savedStateHandle["id"])

    private val _uiState = MutableStateFlow(OneNewsUiState())
    val uiState: StateFlow<OneNewsUiState> = _uiState.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        _uiState.value = OneNewsUiState()
        viewModelScope.launch {
            _uiState.value = getOneNews(newsId).fold(
                onSuccess = { news ->
                    OneNewsUiState(news = news, isLoading = false)
                },
                onFailure = { throwable ->
                    OneNewsUiState(
                        isLoading = false,
                        error = throwable.toUserMessage()
                    )
                }
            )
        }
    }
}
