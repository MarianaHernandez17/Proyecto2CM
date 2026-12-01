package com.example.appzelda.ui

import androidx.annotation.StringRes
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.appzelda.R
import com.example.appzelda.data.Category
import com.example.appzelda.data.CompendiumEntry
import com.example.appzelda.data.CompendiumRepository
import java.io.IOException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.HttpException

sealed interface ListState {
    data object Loading : ListState
    data class Success(val items: List<CompendiumEntry>) : ListState
    data class Error(@StringRes val messageRes: Int) : ListState
}

class CompendiumViewModel(
    private val repository: CompendiumRepository = CompendiumRepository()
) : ViewModel() {

    private val _states = MutableStateFlow<Map<Category, ListState>>(emptyMap())
    val states: StateFlow<Map<Category, ListState>> = _states.asStateFlow()

    fun load(category: Category, force: Boolean = false) {
        val current = _states.value[category]
        if (current is ListState.Loading) return
        if (current is ListState.Success && !force) return

        _states.update { it + (category to ListState.Loading) }
        viewModelScope.launch {
            val newState = repository.getCategory(category).fold(
                onSuccess = { ListState.Success(it) },
                onFailure = { ListState.Error(it.toMessageRes()) }
            )
            _states.update { it + (category to newState) }
        }
    }

    private fun Throwable.toMessageRes(): Int = when (this) {
        is IOException -> R.string.error_no_connection   // sin internet, timeout, DNS
        is HttpException -> R.string.error_server        // 4xx / 5xx
        else -> R.string.error_unknown                   // JSON inesperado, etc.
    }
}