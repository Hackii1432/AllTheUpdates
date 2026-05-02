package com.mosaikdev

import androidx.compose.ui.res.painterResource
import androidx.compose.ui.window.rememberWindowState
import androidx.compose.ui.window.WindowState
import androidx.compose.ui.window.application
import androidx.compose.ui.window.Window
import androidx.compose.ui.unit.dp
import com.mosaikdev.ui.*

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() = application {
    //TIP Window state information, window size for example
    val windowState : WindowState = rememberWindowState(width = WINDOW_HEIGHT.dp, height = WINDOW_WIDTH.dp)

    //TIP Apply dark theme to system ui views
    DarkTheme.apply()

    //TIP Create user interface window
    // apply App.kt data to the Window
    Window(
        onCloseRequest = ::exitApplication,
        title = WINDOW_TITLE,
        resizable = false,
        state = windowState,
        icon = painterResource(WINDOW_ICON)
    ) {
        AllTheUpdatesApp()
    }
}