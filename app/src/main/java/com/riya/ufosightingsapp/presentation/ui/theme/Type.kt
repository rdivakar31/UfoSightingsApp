package com.riya.ufosightingsapp.presentation.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.sp
import com.riya.ufosightingsapp.R

val Roboto = FontFamily(
    Font(R.font.roboto_regular)
)

val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = Roboto,
        fontSize = 16.sp,
        color = LabelBlack
    ),
    bodyMedium = TextStyle(
        fontFamily = Roboto,
        fontSize = 14.sp,
        color = LabelBlack60
    )
)