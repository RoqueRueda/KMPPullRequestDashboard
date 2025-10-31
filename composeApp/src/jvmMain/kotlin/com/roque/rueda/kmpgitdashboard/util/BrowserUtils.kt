package com.roque.rueda.kmpgitdashboard.util

import java.awt.Desktop
import java.net.URI

actual fun openUrlInBrowser(url: String) {
    val desktop = Desktop.getDesktop()
    desktop.browse(URI.create(url))
}
