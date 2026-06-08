package org.asoiroboit.project

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Site Asociatie",
    ) {
        App()
    }
}