package com.modoo.modoobox.core.designsystem.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)

internal val ModooColors = ModooColor(

    //Gray Scale
    White = Color(0xFFFFFFFF),
    Gray0 = Color(0xFFF7F7FB),
    Gray1 = Color(0xFFEFF0F4),
    Gray2 = Color(0xFFD9DADD),
    Gray3 = Color(0xFFC5C6CB),
    Gray4 = Color(0xFF93959D),
    Gray5 = Color(0xFF5E6068),
    Gray6 = Color(0xFF37383E),
    Gray7 = Color(0xFF323339),
    Gray8 = Color(0xFF2B2C31),
    Gray9 = Color(0xFF1A1B1E),
    Black = Color(0xFF000000),
    Dim_g_30 = Color(0x4D93959D),

    //Main Blue
    Blue0 = Color(0xFFECF8FF),
    Blue1 = Color(0xFFD7EDFC),
    Blue2 = Color(0xFFB3DDF8),
    Blue3 = Color(0xFF41B3F1),
    Blue4 = Color(0xFF1C91E6),
    Blue5 = Color(0xFF2A6BA2),
    Blue6 = Color(0xFF007AFF),

    LightYellow = Color(0xFFFFF7D1)
)

@Immutable
data class ModooColor(
    val White: Color,
    val Gray0: Color,
    val Gray1: Color,
    val Gray2: Color,
    val Gray3: Color,
    val Gray4: Color,
    val Gray5: Color,
    val Gray6: Color,
    val Gray7: Color,
    val Gray8: Color,
    val Gray9: Color,
    val Black: Color,
    val Dim_g_30: Color,

    val Blue0: Color,
    val Blue1: Color,
    val Blue2: Color,
    val Blue3: Color,
    val Blue4: Color,
    val Blue5: Color,
    val Blue6: Color,

    val LightYellow: Color,
)

internal val LocalModooColor = staticCompositionLocalOf {
    ModooColors
}