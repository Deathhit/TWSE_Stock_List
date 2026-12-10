package com.deathhit.core.twse_ui

import androidx.compose.ui.graphics.vector.ImageVector
import com.deathhit.core.travel_taipei_ui.icon.radioButtonChecked
import com.deathhit.core.travel_taipei_ui.icon.radioButtonUnchecked
import com.deathhit.core.twse_ui.icon.arrowDownward
import com.deathhit.core.twse_ui.icon.arrowUpward
import com.deathhit.core.twse_ui.icon.menu

// Find required icons here
// Google Fonts:https://fonts.google.com/icons?icon.size=24&icon.color=%231f1f1f&icon.platform=android
data class TWSEIcons(
    val arrowDownward: ImageVector,
    val arrowUpward: ImageVector,
    val menu: ImageVector,
    val radioButtonChecked: ImageVector,
    val radioButtonUnchecked: ImageVector
) {
    companion object {
        val default = TWSEIcons(
            arrowDownward = arrowDownward,
            arrowUpward = arrowUpward,
            menu = menu,
            radioButtonChecked = radioButtonChecked,
            radioButtonUnchecked = radioButtonUnchecked
        )
    }
}