package com.mosaikdev.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.Modifier
import androidx.compose.runtime.*
import androidx.compose.ui.unit.dp

//TIP This file holds all the data that is used over and over

const val WINDOW_WIDTH : Int = 800
const val APP_TITLE : String = "All The Updates"
const val APP_VERSION : String = "1.0.0-SNAPSHOT"

const val APP_AUTHOR : String = "Hacky1432"
const val WINDOW_TITLE : String = APP_TITLE
const val WINDOW_ICON : String = "logo.png"
const val WINDOW_HEIGHT : Int = 600

/**
 * All the Updates App entry
 *
 * This holds the Tab menu and its content
 */
@Composable
fun AllTheUpdatesApp() {
    var selectedTab by remember { mutableStateOf(AllTheUpdatesTab.HOME) }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF121212))
    )
    Column {
        TabBar(selectedTab) { selectedTab = it }
        TabContent(selectedTab)
    }
}

/**
 * All The Updates Column Layout
 *
 * Default App Column Update
 *
 * @param content this is the content inside the Column
 */
@Composable
fun ATUColumnLayout(content: @Composable ColumnScope.() -> Unit){
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF1E1E1E), RoundedCornerShape(16.dp))
            .padding(20.dp)
    ) {
        content()
    }
}