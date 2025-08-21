package com.modoo.modoobox.core.designsystem.theme

import androidx.compose.material3.Text
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.modoo.modoobox.core.designsystem.R

private val Pretendard = FontFamily(
    Font(resId = R.font.pretendard_bold, weight = FontWeight.W700),
    Font(resId = R.font.pretendard_extrabold, weight = FontWeight.ExtraBold),
    Font(resId = R.font.pretendard_light, weight = FontWeight.Light),
    Font(resId = R.font.pretendard_medium, weight = FontWeight.W500),
    Font(resId = R.font.pretendard_regular, weight = FontWeight.W400),
    Font(resId = R.font.pretendard_semibold, weight = FontWeight.W600),
    Font(resId = R.font.pretendard_thin, weight = FontWeight.Thin),
)

internal val Typography = ModooTypography(
    //headline
    head1_45_b = TextStyle(
        fontFamily = Pretendard,
        fontWeight = FontWeight.W700,
        fontSize = 45.sp,
        lineHeight = 42.sp,
        letterSpacing = (-0.023).em
    ),
    head1_32_sb = TextStyle(
        fontFamily = Pretendard,
        fontWeight = FontWeight.W600,
        fontSize = 32.sp,
        lineHeight = 42.sp,
        letterSpacing = (-0.023).em
    ),
    head2_28_sb = TextStyle(
        fontFamily = Pretendard,
        fontWeight = FontWeight.W600,
        fontSize = 28.sp,
        lineHeight = 38.sp,
        letterSpacing = (-0.023).em
    ),
    head3_26_sb = TextStyle(
        fontFamily = Pretendard,
        fontWeight = FontWeight.W600,
        fontSize = 26.sp,
        lineHeight = 36.sp,
        letterSpacing = (-0.023).em
    ),
    head4_24_sb = TextStyle(
        fontFamily = Pretendard,
        fontWeight = FontWeight.W600,
        fontSize = 24.sp,
        lineHeight = 34.sp,
        letterSpacing = (-0.023).em
    ),
    head5_22_sb = TextStyle(
        fontFamily = Pretendard,
        fontWeight = FontWeight.W600,
        fontSize = 22.sp,
        lineHeight = 30.sp,
        letterSpacing = (-0.023).em
    ),
    head6_20_sb = TextStyle(
        fontFamily = Pretendard,
        fontWeight = FontWeight.W600,
        fontSize = 20.sp,
        lineHeight = 28.sp,
        letterSpacing = (-0.023).em
    ),
    head7_18_sb = TextStyle(
        fontFamily = Pretendard,
        fontWeight = FontWeight.W600,
        fontSize = 18.sp,
        lineHeight = 26.sp,
        letterSpacing = (-0.023).em
    ),
    head8_16_sb = TextStyle(
        fontFamily = Pretendard,
        fontWeight = FontWeight.W600,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = (-0.023).em
    ),
    //title
    title1_24_b = TextStyle(
        fontFamily = Pretendard,
        fontWeight = FontWeight.W700,
        fontSize = 24.sp,
        lineHeight = 34.sp,
        letterSpacing = (-0.023).em
    ),
    title2_20_b = TextStyle(
        fontFamily = Pretendard,
        fontWeight = FontWeight.W700,
        fontSize = 20.sp,
        lineHeight = 28.sp,
        letterSpacing = (-0.023).em
    ),
    title3_18_b = TextStyle(
        fontFamily = Pretendard,
        fontWeight = FontWeight.W700,
        fontSize = 18.sp,
        lineHeight = 26.sp,
        letterSpacing = (-0.023).em
    ),
    title3_15_b = TextStyle(
        fontFamily = Pretendard,
        fontWeight = FontWeight.W700,
        fontSize = 15.sp,
        lineHeight = 26.sp,
        letterSpacing = (-0.023).em
    ),
    title3_13_b = TextStyle(
        fontFamily = Pretendard,
        fontWeight = FontWeight.W700,
        fontSize = 13.sp,
        lineHeight = 26.sp,
        letterSpacing = (-0.023).em
    ),
    //subtitle
    subtitle1_16_med = TextStyle(
        fontFamily = Pretendard,
        fontWeight = FontWeight.W500,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = (-0.023).em
    ),
    subtitle1_15_b = TextStyle(
        fontFamily = Pretendard,
        fontWeight = FontWeight.W700,
        fontSize = 15.sp,
        lineHeight = 20.sp,
        letterSpacing = (-0.023).em
    ),
    subtitle2_14_med = TextStyle(
        fontFamily = Pretendard,
        fontWeight = FontWeight.W500,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = (-0.023).em
    ),
    //body
    body1_15_reg = TextStyle(
        fontFamily = Pretendard,
        fontWeight = FontWeight.W400,
        fontSize = 15.sp,
        lineHeight = 22.sp,
        letterSpacing = (-0.023).em
    ),
    body2_14_reg = TextStyle(
        fontFamily = Pretendard,
        fontWeight = FontWeight.W400,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = (-0.023).em
    ),
    body3_13_reg = TextStyle(
        fontFamily = Pretendard,
        fontWeight = FontWeight.W400,
        fontSize = 13.sp,
        lineHeight = 18.sp,
        letterSpacing = (-0.023).em
    ),
    body4_12_reg = TextStyle(
        fontFamily = Pretendard,
        fontWeight = FontWeight.W400,
        fontSize = 12.sp,
        lineHeight = 18.sp,
        letterSpacing = (-0.023).em
    ),
    body4_12_bold = TextStyle(
        fontFamily = Pretendard,
        fontWeight = FontWeight.W700,
        fontSize = 12.sp,
        lineHeight = 18.sp,
        letterSpacing = (-0.023).em
    ),
    body4_11_reg = TextStyle(
        fontFamily = Pretendard,
        fontWeight = FontWeight.W400,
        fontSize = 11.sp,
        lineHeight = 18.sp,
        letterSpacing = (-0.023).em
    ),
    body4_11_bold = TextStyle(
        fontFamily = Pretendard,
        fontWeight = FontWeight.W700,
        fontSize = 11.sp,
        lineHeight = 18.sp,
        letterSpacing = (-0.023).em
    ),
    //caption
    cap1_11_reg = TextStyle(
        fontFamily = Pretendard,
        fontWeight = FontWeight.W400,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = (-0.023).em
    ),
    cap1_10_reg = TextStyle(
        fontFamily = Pretendard,
        fontWeight = FontWeight.W400,
        fontSize = 10.sp,
        lineHeight = 16.sp,
        letterSpacing = (-0.023).em
    ),
    cap1_7_reg = TextStyle(
        fontFamily = Pretendard,
        fontWeight = FontWeight.W400,
        fontSize = 7.sp,
        lineHeight = 10.sp,
        letterSpacing = (-0.023).em
    ),
    cap1_6_sb = TextStyle(
        fontFamily = Pretendard,
        fontWeight = FontWeight.W600,
        fontSize = 6.sp,
        lineHeight = 16.sp,
        letterSpacing = (-0.023).em
    ),
)

@Immutable
data class ModooTypography(
    val head1_45_b: TextStyle,
    val head1_32_sb: TextStyle,
    val head2_28_sb: TextStyle,
    val head3_26_sb: TextStyle,
    val head4_24_sb: TextStyle,
    val head5_22_sb: TextStyle,
    val head6_20_sb: TextStyle,
    val head7_18_sb: TextStyle,
    val head8_16_sb: TextStyle,

    val title1_24_b: TextStyle,
    val title2_20_b: TextStyle,
    val title3_18_b: TextStyle,
    val title3_15_b: TextStyle,
    val title3_13_b: TextStyle,

    val subtitle1_16_med: TextStyle,
    val subtitle1_15_b: TextStyle,
    val subtitle2_14_med: TextStyle,

    val body1_15_reg: TextStyle,
    val body2_14_reg: TextStyle,
    val body3_13_reg: TextStyle,
    val body4_12_reg: TextStyle,
    val body4_12_bold: TextStyle,
    val body4_11_reg: TextStyle,
    val body4_11_bold: TextStyle,

    val cap1_11_reg: TextStyle,
    val cap1_10_reg: TextStyle,
    val cap1_7_reg: TextStyle,
    val cap1_6_sb: TextStyle,
)

internal val LocalModooTypography = staticCompositionLocalOf {
    Typography
}
