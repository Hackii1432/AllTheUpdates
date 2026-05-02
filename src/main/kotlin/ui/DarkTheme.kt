package com.mosaikdev.ui

import java.awt.Color
import javax.swing.UIManager

object DarkTheme{

    fun apply(){
        applyBaseColors()
        applyScrollbars()
        applyFileChooserFixes()
    }

    /**
     * Apply Base colors
     */
    private fun applyBaseColors() {
        val bg = Color(43, 43, 43)
        val mid = Color(60, 63, 65)
        val fg = Color.WHITE

        UIManager.put("Panel.background", bg)
        UIManager.put("Label.foreground", fg)

        UIManager.put("Button.background", mid)
        UIManager.put("Button.foreground", fg)

        UIManager.put("TextField.background", mid)
        UIManager.put("TextField.foreground", fg)
        UIManager.put("TextField.caretForeground", fg)

        UIManager.put("ComboBox.background", mid)
        UIManager.put("ComboBox.foreground", fg)
        UIManager.put("ComboBox.editorBackground", mid)
        UIManager.put("ComboBox.editorForeground", fg)
    }

    /**
     * Apply Scrollbar Theme
     */
    private fun applyScrollbars() {
        val track = Color(43, 43, 43)
        val thumb = Color(90, 93, 95)

        UIManager.put("ScrollBar.background", track)
        UIManager.put("ScrollBar.track", track)
        UIManager.put("ScrollBar.thumb", thumb)
        UIManager.put("ScrollBar.thumbHighlight", thumb)
        UIManager.put("ScrollBar.thumbShadow", thumb)
    }

    /**
     * Apply File Chooser
     */
    private fun applyFileChooserFixes() {
        val bg = Color(43, 43, 43)
        val fg = Color.WHITE

        UIManager.put("FileChooser.background", bg)
        UIManager.put("FileChooser.foreground", fg)
        UIManager.put("List.background", bg)
        UIManager.put("List.foreground", fg)
    }
}
