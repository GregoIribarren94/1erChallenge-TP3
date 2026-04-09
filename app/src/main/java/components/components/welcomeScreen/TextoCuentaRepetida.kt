package components.components.welcomeScreen

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.NombreProyecto.ui.theme.Dark
import com.NombreProyecto.ui.theme.GrayCustom
import com.NombreProyecto.ui.theme.textoNuevaCuentas
import com.NombreProyecto.ui.theme.titleLargeLogin

@Composable

fun textoNuevaCuenta(){
    Text(
        text = "Already have an account",
        style = textoNuevaCuentas,
        textAlign = TextAlign.Center,
        color = GrayCustom,
        modifier = Modifier
            .width(500.dp)
            .padding(top = 35.dp)


    )

}