package com.deltax72.itcourses.presentation.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color

val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)

data class Colors(
    val dark: Color = Color(0xFF1C1C1C),

    val white: Color = Color(0xFFF0F0F1),
    val white50: Color = Color(0x80F0F0F1),
    val white70: Color = Color(0xB3F0F0F1),

    val green: Color = Color(0xFF19B657),
    val darkGray: Color = Color(0xFF292A2E),
    val lightGray: Color = Color(0xFF35363D),
    val stroke: Color = Color(0xFF4E555D),
    val glass: Color = Color(0x80323232),
    val caption: Color = Color(0x80909090),

    val blueVK: Color = Color(0xFF2A81EA),
    val orangeOK: Color = Color(0xFFF6720D)
)

val LocalColors = compositionLocalOf { Colors() }

val MaterialTheme.colors: Colors
    @Composable
    @ReadOnlyComposable
    get() = LocalColors.current