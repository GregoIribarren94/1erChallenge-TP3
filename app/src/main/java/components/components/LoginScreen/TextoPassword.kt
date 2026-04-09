package components.components.LoginScreen

import android.R.attr.text
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.NombreProyecto.R
import com.NombreProyecto.ui.theme.BlueCustom
import com.NombreProyecto.ui.theme.Dark
import com.NombreProyecto.ui.theme.titleDescriptivoLogin
import com.NombreProyecto.ui.theme.titleDescriptivoPasswordOlvidada
import com.NombreProyecto.ui.theme.titleLargeLogin

@Composable
fun textoPasswordOlvidada() {
    Text(
        text = stringResource(id = R.string.forgot_password),
        style = titleDescriptivoPasswordOlvidada,
        color = BlueCustom,
        modifier = Modifier
            .fillMaxWidth(),
        textAlign = TextAlign.End
    )
}
