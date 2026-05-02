package com.mosaikdev.ui

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.mosaikdev.ui.views.AboutView
import com.mosaikdev.ui.views.HomeView
import androidx.compose.material.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TabContent(tab: AllTheUpdatesTab) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        when (tab) {
            AllTheUpdatesTab.HOME -> HomeView()
            AllTheUpdatesTab.MODS -> Text("Mods View", color = Color.White)
            AllTheUpdatesTab.SETTINGS -> Text("THIS IS CENSORED BECAUSE I ALMOST FORGET THIS WILL BE UPLOADED TO A PUBLIC GITHUB", color = Color.White)
            AllTheUpdatesTab.ABOUT -> AboutView()
        }
    }
}