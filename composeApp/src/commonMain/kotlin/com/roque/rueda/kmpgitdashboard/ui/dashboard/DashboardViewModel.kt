package com.roque.rueda.kmpgitdashboard.ui.dashboard

import com.roque.rueda.kmpgitdashboard.data.repository.PullRequestRepository
import dev.icerock.moko.mvvm.viewmodel.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DashboardViewModel(private val repository: PullRequestRepository) : ViewModel() {

    private val _state = MutableStateFlow<DashboardState>(DashboardState.Loading)
    val state = _state.asStateFlow()

    fun getPullRequests(user: String) {
        viewModelScope.launch {
            _state.update { DashboardState.Loading }
            repository.getPullRequests(user)
                .onSuccess { pullRequests ->
                    _state.update { DashboardState.Success(pullRequests) }
                }
                .onFailure { throwable ->
                    _state.update {
                        DashboardState.Error(
                            throwable.message ?: "An unknown error occurred"
                        )
                    }
                }
        }
    }
}
