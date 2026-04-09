import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.NombreProyecto.R
import com.NombreProyecto.ui.theme.Dark

@Composable
fun textoDescriptivo(){
    Text(
        text = stringResource(id = R.string.welcome_description),
        style = MaterialTheme.typography.titleLarge,
        textAlign = TextAlign.Center,
        color = Dark,
        modifier = Modifier.width(323.dp)
    )
}