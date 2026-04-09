package com.NombreProyecto.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.NombreProyecto.R

// Set of Material typography styles to start with

val PopinsFonts = FontFamily(
    Font(R.font.poppins_semibold, FontWeight.SemiBold))

val PopinsRegular = FontFamily(
    Font(R.font.poppins_regular, FontWeight.Normal)
)

val PopinsBold = FontFamily(
    Font(R.font.poppinsbold, FontWeight.Bold)
)

val PopinsMedium = FontFamily(
    Font(R.font.poppins_medium, FontWeight.Medium)
)
val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = PopinsFonts,
        fontWeight = FontWeight.SemiBold,
        fontSize = 35.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    ),


        titleLarge = TextStyle(
        fontFamily = PopinsRegular,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 18.sp,
        letterSpacing = 0.sp
    ),

)

val titleLargeLogin = TextStyle(
    fontFamily = PopinsBold,
    fontWeight = FontWeight.Bold,
    fontSize = 20.sp,
    lineHeight = 30.sp,
    letterSpacing = 0.sp
)


val titleDescriptivoLogin = TextStyle(
    fontFamily = PopinsFonts,
    fontWeight = FontWeight.SemiBold,
    fontSize = 30.sp,
    lineHeight = 20.sp,
    letterSpacing = 0.sp
)

val titleDescriptivoPasswordOlvidada = TextStyle(
    fontFamily = PopinsFonts,
    fontWeight = FontWeight.SemiBold,
    fontSize = 14.sp,
    lineHeight = 20.sp,
    letterSpacing = 0.sp
)

val textoNuevaCuentas = TextStyle(
    fontFamily = PopinsFonts,
    fontWeight = FontWeight.SemiBold,
    fontSize = 14.sp,
    lineHeight = 20.sp,
    letterSpacing = 0.sp
)

val textoDescritivoRegister = TextStyle(
    fontFamily = PopinsMedium,
    fontWeight = FontWeight.Medium,
    fontSize = 14.sp,
    lineHeight = 20.sp,
    letterSpacing = 0.sp
)