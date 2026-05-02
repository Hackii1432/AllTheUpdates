package com.mosaikdev.ui.views

import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.layout.*         // we do not wish to import everything on its own..
import androidx.compose.runtime.Composable
import androidx.compose.foundation.shape.*
import androidx.compose.ui.graphics.Color
import androidx.compose.material.Text
import androidx.compose.foundation.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mosaikdev.ui.*

// first view composable
@Composable
fun AboutView() {
    val uriHandler = LocalUriHandler.current        // uri handler


    ATUColumnLayout {
        Row {
            Image(
                painter = painterResource(WINDOW_ICON),
                contentDescription = "Logo",
                modifier = Modifier
                    .size(60.dp)
                    .background(Color(0xFF1E1E1E), RoundedCornerShape(16.dp))
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(APP_TITLE, color = Color.Cyan, fontSize = 16.sp)
                Spacer(modifier = Modifier.height(3.dp))
                Text("Author: $APP_AUTHOR", color = Color.LightGray)
                Text("Version: $APP_VERSION", color = Color.LightGray)
            }
            Spacer(modifier = Modifier.width(180.dp))
            Column {
                Box(
                    modifier = Modifier
                        .clickable {
                            uriHandler.openUri("https://github.com/Hackii1432/AllTheUpdates")
                        }
                        .background(Color(0xFF2B2B2B), RoundedCornerShape(8.dp))
                        .padding(10.dp)
                ) {
                    Text("GitHub Repo", color = Color.LightGray)
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            "© 2026 $APP_AUTHOR - MosaikDev. All rights reserved.",
            color = Color.DarkGray
        )
    }
}