package com.mosaikdev.ui.views

import androidx.compose.foundation.clickable
import com.mosaikdev.ui.filedialog.openFolderDialog
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.mosaikdev.ui.ATUColumnLayout
import androidx.compose.material.Icon
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.sharp.Search
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun HomeView() {
    var serverPath by remember { mutableStateOf("") }
//    var updateArchivePath by remember { mutableStateOf("") }

    ATUColumnLayout {
        Row {
            Text("Server Path", color = Color.LightGray)

            Spacer(modifier = Modifier.width(2.dp))

            OutlinedTextField(
                value = serverPath,
                onValueChange = {},
                readOnly = true,
                singleLine = true,
                modifier = Modifier
                    .width(256.dp)
                    .clickable {
                        val result = openFolderDialog("Choose Server Folder")
                        if (result != null) serverPath = result
                    }
                    .weight(1f)
                    .height(12.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))

            Icon(
                imageVector = Icons.Sharp.Search,
                contentDescription = "Folder",
                tint = Color.Magenta,
                modifier = Modifier
                    .clickable {
                        val result = openFolderDialog("Choose Server Folder")
                        if (result != null) serverPath = result
                    }
                    .size(48.dp)
            )
        }

    }

}