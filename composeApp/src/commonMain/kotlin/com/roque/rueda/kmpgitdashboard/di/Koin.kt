package com.roque.rueda.kmpgitdashboard.di

import com.roque.rueda.kmpgitdashboard.data.remote.GithubPullRequestRepository
import com.roque.rueda.kmpgitdashboard.data.remote.GithubUserRepository
import com.roque.rueda.kmpgitdashboard.data.repository.PullRequestRepository
import com.roque.rueda.kmpgitdashboard.data.repository.UserRepository
import com.roque.rueda.kmpgitdashboard.ui.dashboard.DashboardViewModel
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.module

val repositoryModule: Module = module {
    single<PullRequestRepository> { GithubPullRequestRepository(get()) }
    single<UserRepository> { GithubUserRepository(engine = get()) }
}

val viewModelModule: Module = module {
    factory { DashboardViewModel(pullRequestRepository = get(), userRepository = get()) }
}

expect fun platformModule(): Module

fun initKoin(appDeclaration: KoinAppDeclaration = {}) = startKoin {
    appDeclaration()
    modules(
        repositoryModule,
        viewModelModule,
        platformModule()
    )
}

