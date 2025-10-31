package com.roque.rueda.kmpgitdashboard.ui.dashboard

import com.roque.rueda.kmpgitdashboard.data.repository.PullRequestRepository
import com.roque.rueda.kmpgitdashboard.data.repository.UserRepository
import dev.icerock.moko.mvvm.viewmodel.ViewModel
import io.ktor.serialization.JsonConvertException
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DashboardViewModel(
    private val pullRequestRepository: PullRequestRepository,
    private val userRepository: UserRepository,
) : ViewModel() {

    private val _state = MutableStateFlow<DashboardState>(DashboardState.Loading)
    val state = _state.asStateFlow()

    fun getPullRequests(login: String) {
        viewModelScope.launch {
            _state.update { DashboardState.Loading }

            try {
                val user = async { userRepository.getUser(userName = login) }
                val prs = async { pullRequestRepository.getPullRequests(user = login) }

                _state.update {
                    DashboardState.Success(
                        user = user.await().getOrThrow(),
                        pullRequests = prs.await().getOrThrow()
                    )
                }
            } catch (e: JsonConvertException) {
                DashboardState.Error(
                    title = e.javaClass.name,
                    message = e.localizedMessage,
                    stackTrace = e.stackTrace.toList()
                )
            } catch (e: Exception) {
                _state.update {
                    DashboardState.Error(
                        title = "",
                        message = e.message ?: "An unknow error happen.",
                        stackTrace = e.stackTrace.toList()
                    )
                }
            }
        }
    }
}
