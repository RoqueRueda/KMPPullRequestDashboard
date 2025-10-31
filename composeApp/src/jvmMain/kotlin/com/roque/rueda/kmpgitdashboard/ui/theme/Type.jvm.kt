package com.roque.rueda.kmpgitdashboard.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import kmpgitdashboard.composeapp.generated.resources.Res
import kmpgitdashboard.composeapp.generated.resources.jetbrainsmono_bold
import kmpgitdashboard.composeapp.generated.resources.jetbrainsmono_extrabold
import kmpgitdashboard.composeapp.generated.resources.jetbrainsmono_light
import kmpgitdashboard.composeapp.generated.resources.jetbrainsmono_regular
import kmpgitdashboard.composeapp.generated.resources.jetbrainsmono_thin
import org.jetbrains.compose.resources.Font

@Composable
actual fun appFontFamily(): FontFamily =
    FontFamily(
        Font(
            resource = Res.font.jetbrainsmono_regular,
            weight = FontWeight.Normal,
            style = FontStyle.Normal
        ),
        Font(
            resource = Res.font.jetbrainsmono_extrabold,
            weight = FontWeight.ExtraBold,
            style = FontStyle.Normal
        ),
        Font(
            resource = Res.font.jetbrainsmono_thin,
            weight = FontWeight.Thin,
        ),
        Font(
            resource = Res.font.jetbrainsmono_light,
            weight = FontWeight.Light,
        ),
        Font(
            resource = Res.font.jetbrainsmono_bold,
            weight = FontWeight.Bold,
        ),
    )