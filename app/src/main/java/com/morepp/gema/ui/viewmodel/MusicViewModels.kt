package com.morepp.gema.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.morepp.gema.R
import com.morepp.gema.data.local.TrackEntity
import com.morepp.gema.data.provider.ProviderResult
import com.morepp.gema.data.repository.MusicRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class TrackListState(
    val items: List<TrackEntity> = emptyList(),
    val loading: Boolean = false,
    val error: Int? = null
)

class HomeViewModel(private val repository: MusicRepository) : ViewModel() {
    private val _state = MutableStateFlow(TrackListState(loading = true))
    val state: StateFlow<TrackListState> = _state.asStateFlow()

    fun load() = viewModelScope.launch {
        _state.value = TrackListState(loading = true)
        _state.value = when (val result = repository.discover()) {
            is ProviderResult.Success -> TrackListState(items = result.value)
            is ProviderResult.Failure -> TrackListState(error = R.string.discovery_error)
        }
    }
}

class SearchViewModel(private val repository: MusicRepository) : ViewModel() {
    private val _state = MutableStateFlow(TrackListState())
    val state: StateFlow<TrackListState> = _state.asStateFlow()

    fun search(query: String) = viewModelScope.launch {
        if (query.isBlank()) {
            _state.value = TrackListState()
            return@launch
        }
        _state.value = TrackListState(loading = true)
        _state.value = when (val result = repository.search(query)) {
            is ProviderResult.Success -> TrackListState(items = result.value)
            is ProviderResult.Failure -> TrackListState(error = R.string.search_error)
        }
    }
}

class LibraryViewModel(repository: MusicRepository) : ViewModel() {
    val tracks = repository.library
}
