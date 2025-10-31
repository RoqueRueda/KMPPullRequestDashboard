package com.roque.rueda.kmpgitdashboard.ui.dashboard

import androidx.compose.runtime.Composable
import kmpgitdashboard.composeapp.generated.resources.Res
import kmpgitdashboard.composeapp.generated.resources.error_title
import org.jetbrains.compose.resources.stringResource

@Composable
actual fun formatTitle(vararg args: Any): String =
    stringResource(resource = Res.string.error_title, args)