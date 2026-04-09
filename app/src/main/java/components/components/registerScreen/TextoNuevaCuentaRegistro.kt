package components.components.registerScreen

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.NombreProyecto.ui.theme.GrayCustom
import com.NombreProyecto.ui.theme.textoNuevaCuentas
import androidx.compose.ui.res.stringResource
import com.NombreProyecto.R

@Composable

fun textoNuevaCuentaRegistro(){
    Text(
        text = stringResource(id = R.string.title_nueva_cuenta),
        style = textoNuevaCuentas,
        textAlign = TextAlign.Center,
        color = GrayCustom,
        modifier = Modifier
            .width(500.dp)
            .padding(top = 35.dp)


    )

}