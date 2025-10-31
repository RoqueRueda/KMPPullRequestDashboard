package com.roque.rueda.kmpgitdashboard.ui.dashboard

import androidx.compose.runtime.Composable
import kmpgitdashboard.composeapp.generated.resources.Res
import kmpgitdashboard.composeapp.generated.resources.pr_title
import kmpgitdashboard.composeapp.generated.resources.pr_url
import kmpgitdashboard.composeapp.generated.resources.pr_user
import org.jetbrains.compose.resources.stringResource

@Composable
actual fun prTitleLabel() = stringResource(Res.string.pr_title)

@Composable
actual fun prUserLabel() = stringResource(Res.string.pr_user)


@Composable
actual fun prUrlLabel() = stringResource(Res.string.pr_url)