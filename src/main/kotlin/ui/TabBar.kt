package com.mosaikdev.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun TabBar(selected: AllTheUpdatesTab, onSelect: (AllTheUpdatesTab) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
            .background(Color(0xFF2B2B2B), RoundedCornerShape(16.dp))
            .padding(6.dp)
    ) {
        TabButton("Home", selected == AllTheUpdatesTab.HOME) { onSelect(AllTheUpdatesTab.HOME) }
        TabButton("Mods", selected == AllTheUpdatesTab.MODS) { onSelect(AllTheUpdatesTab.MODS) }
        TabButton("Settings", selected == AllTheUpdatesTab.SETTINGS) { onSelect(AllTheUpdatesTab.SETTINGS) }
        TabButton("About", selected == AllTheUpdatesTab.ABOUT) { onSelect(AllTheUpdatesTab.ABOUT) }
    }
}

@Composable
private fun RowScope.TabButton(text: String, active: Boolean, onClick: () -> Unit) {
    val backgroundColor = if (active) Color(0xFF4C8DFF) else Color.Transparent

    Box(
        modifier = Modifier
            .weight(1f)
            .padding(horizontal = 4.dp)
            .background(backgroundColor, RoundedCornerShape(12.dp))
            .clickable { onClick() }
            .padding(vertical = 6.dp),
        contentAlignment = Alignment.Center
    )  {
        Text(
            text = text,
            color = if (active) Color.White else Color.LightGray
        )
    }
}