package com.example.descuentosappeseit.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

//MODO CLARO
val AzulPrimario = Color(0xFF1565C0)
val AzulSecundario = Color(0xFF42A5F5)
val NaranjaDescuento = Color(0xFFFF6F00)
val VerdeExito = Color(0xFF2E7D32)
val RojoError = Color(0xFFC62828)
val FondoClaro = Color(0xFFF5F7FF)
val SuperficieClara = Color(0xFFFFFFFF)
val TextoSobreAzul = Color(0xFFFFFFFF)
val TextoPrincipal = Color(0xFF0D1B2A)

//MODO OSCURO
val AzulPrimarioOscuro = Color(0xFF90CAF9)
val AzulSecundarioOscuro = Color(0xFF1E88E5)
val NarajanOscuro = Color(0xFFFFB300)
val FondoOscuro = Color(0xFF0D1B2A)
val SuperficieOscura = Color(0xFF1A2744)
val TextoSobreOscuro = Color(0xFF000000)

/**
 * ESQUMEAS DE COLORES (ColorScheme)
 * */

private val EsquemaModoClaro = lightColorScheme(
    primary = AzulPrimario,
    onPrimary = TextoSobreAzul,
    primaryContainer = Color(0xFFD1E4FF),
    onPrimaryContainer = Color(0xFF001D36),

    secondary = AzulSecundario,
    onSecondary = TextoSobreAzul,
    secondaryContainer = Color(0xFFCDE5FF),

    tertiary = NaranjaDescuento,
    onTertiary = TextoSobreAzul,
    tertiaryContainer = Color(0xFFFFEDD5),

    error = RojoError,
    onError = Color.White,

    background = FondoClaro,
    onBackground = TextoSobreAzul,

    surface = SuperficieClara,
    onSurface = TextoPrincipal,
    surfaceVariant = Color(0xFFDDE3EA),
    onSurfaceVariant = Color(0xFF4148AD)
)

private val EsquemaModoOscuro = darkColorScheme(

)

@Composable
fun DescuentosAppTheme(
    oscuro: Boolean = isSystemInDarkTheme(),
    colorDinamico : Boolean = true,
    content : @Composable () -> Unit
){
    val esquemaColor = when{
        colorDinamico && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S ->{
            val contexto = LocalContext.current
            if(oscuro) dynamicDarkColorScheme(contexto)
            else dynamicLightColorScheme(contexto)
        }
        oscuro -> EsquemaModoOscuro
        else -> EsquemaModoClaro
    }

    val vista = LocalView.current
    if(!vista.isInEditMode){
        SideEffect {
            val ventana = (vista.context as Activity).window
            @Suppress("DEPRECATION")
            ventana.statusBarColor = esquemaColor.primary.toArgb()
            WindowCompat.getInsetsController(ventana, vista).isAppearanceLightStatusBars = !oscuro
        }
    }

    MaterialTheme(
        colorScheme = esquemaColor,
        typography = Tipografia,
        content = content
    )
}