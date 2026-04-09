package components.components.welcomeScreen
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.NombreProyecto.ui.theme.BlueCustom
import com.NombreProyecto.R
@Composable
fun textoPrincial(){
    // Título principal
    Text(
        text = stringResource(id = R.string.welcome_title),
        style = MaterialTheme.typography.bodyLarge,
        textAlign = TextAlign.Center,
        color = BlueCustom,
        lineHeight = 32.sp,
        modifier = Modifier.width(343.dp)
    )
}