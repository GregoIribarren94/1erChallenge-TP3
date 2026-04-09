package components.components.LoginScreen

import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.NombreProyecto.R
import com.NombreProyecto.ui.theme.BlueCustom
import com.NombreProyecto.ui.theme.Dark
import com.NombreProyecto.ui.theme.titleLargeLogin

@Composable
fun LoginTextoDescriptivo(){
    Text(
        text = stringResource(id = R.string.welcome_description_login),

        style = titleLargeLogin,
        textAlign = TextAlign.Center,
            color = Dark,
        modifier = Modifier
            .width(500.dp)
    )


}