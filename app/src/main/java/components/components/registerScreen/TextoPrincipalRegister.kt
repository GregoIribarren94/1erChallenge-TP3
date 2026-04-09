package components.components.LoginScreen

import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.NombreProyecto.ui.theme.BlueCustom
import com.NombreProyecto.ui.theme.titleDescriptivoLogin
import androidx.compose.ui.res.stringResource
import com.NombreProyecto.R
@Composable
fun RegisterTextoPrincial(){
    // Título principal
    Text(
        text = stringResource(id = R.string.register_title),
        style = titleDescriptivoLogin,
        textAlign = TextAlign.Center,
        color = BlueCustom,
        modifier = Modifier
            .width(248.dp)
    )
}