package com.roque.rueda.kmpgitdashboard.ui.dashboard

import androidx.compose.runtime.Composable
import kmpgitdashboard.composeapp.generated.resources.Res
import kmpgitdashboard.composeapp.generated.resources.pr_list_title
import org.jetbrains.compose.resources.stringResource

@Composable
actual fun prListTitle() = stringResource(Res.string.pr_list_title)