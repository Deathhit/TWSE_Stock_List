package com.deathhit.core.twse_ui

import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

data class TWSETypography(
    val bodyMedium: TextStyle,
    val labelSmall: TextStyle,
    val titleMedium: TextStyle
) {
    companion object {
        val typography = TWSETypography(
            bodyMedium = TextStyle(
                fontWeight = FontWeight.Normal,
                fontSize = 14.sp
            ),
            labelSmall = TextStyle(
                fontWeight = FontWeight.SemiBold,
                fontSize = 11.sp,
                platformStyle = PlatformTextStyle(
                    includeFontPadding = true
                )
            ),
            titleMedium = TextStyle(
                fontWeight = FontWeight.Bold,
                letterSpacing = (.5).sp,
                fontSize = 18.sp
            )
        )
    }
}
