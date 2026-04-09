package components.components.registerScreen

import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.NombreProyecto.ui.theme.Dark
import com.NombreProyecto.ui.theme.textoDescritivoRegister
import androidx.compose.ui.res.stringResource
import com.NombreProyecto.R
@Composable
fun RegisterTextoDescriptivo(){
    // Título principal
    Text(
        text = stringResource(id = R.string.register_descriptivo),
        style = textoDescritivoRegister,
        textAlign = TextAlign.Center,
        color = Dark,
        modifier = Modifier
            .width(326.dp)
    )
}