package com.mosaikdev.ui.filedialog

import javax.swing.JFileChooser

/**
 * Open Folder Dialog
 * @param title File Dialog Title
 * @return Path to the folder
 */
fun openFolderDialog(title: String) : String? {
    val folderDialog = JFileChooser()
    folderDialog.dialogTitle = title
    folderDialog.fileSelectionMode = JFileChooser.DIRECTORIES_ONLY
    folderDialog.isAcceptAllFileFilterUsed = false

    val result = folderDialog.showOpenDialog(null)

    // return result which can be empty
    return if(result== JFileChooser.APPROVE_OPTION) {
        folderDialog.selectedFile.absolutePath
    } else {
        null
    }
}