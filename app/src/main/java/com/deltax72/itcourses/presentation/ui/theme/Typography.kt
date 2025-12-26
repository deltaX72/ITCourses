package com.deltax72.itcourses.presentation.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.sp
import com.deltax72.itcourses.R

// Set of Material typography styles to start with

val Roboto: FontFamily
    @Composable
    get() = FontFamily(
        Font(
            resId = R.font.roboto_regular,
        ),
        Font(
            resId = R.font.roboto_medium,
        )
    )

val Typography: Typography
    @Composable
    get() = Typography(
        titleLarge = TextStyle(
            fontFamily = Roboto,
            fontSize = 22.sp,
            lineHeight = 28.sp,
        ),
        titleMedium = TextStyle(
            fontFamily = Roboto,
            fontSize = 16.sp,
            lineHeight = 18.sp,
            letterSpacing = 0.15.sp
        ),
        bodyMedium = TextStyle(
            fontFamily = Roboto,
            fontSize = 14.sp,
            lineHeight = 20.sp,
            letterSpacing = 0.25.sp
        ),
        bodySmall = TextStyle(
            fontFamily = Roboto,
            fontSize = 12.sp,
            lineHeight = 16.sp,
        ),
    )

val Typography.headline: TextStyle
    @Composable
    get() = TextStyle(
        fontFamily = Roboto,
        fontSize = 28.sp,
        lineHeight = 36.sp,
        letterSpacing = 0.sp
    )

val Typography.button: TextStyle
    @Composable
    get() = TextStyle(
        fontFamily = Roboto,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.1.sp
    )

val Typography.buttonSmall: TextStyle
    @Composable
    get() = TextStyle(
        fontFamily = Roboto,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.4.sp
    )

val Typography.caption: TextStyle
    @Composable
    get() = TextStyle(
        fontFamily = Roboto,
        fontSize = 12.sp,
        lineHeight = 14.sp,
    )