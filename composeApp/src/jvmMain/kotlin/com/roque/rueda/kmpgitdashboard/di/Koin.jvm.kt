package com.roque.rueda.kmpgitdashboard.di

import io.ktor.client.engine.cio.CIO
import org.koin.core.module.Module
import org.koin.dsl.module

actual fun platformModule(): Module = module {
    single { CIO.create() }
}
