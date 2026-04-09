package components.components.LoginScreen
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.R
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color

@Composable
fun SocialLogin() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally)
    ) {

        Image(
            painter = painterResource(id = com.NombreProyecto.R.drawable.google),
            contentDescription = null,
            modifier = Modifier.size(width = 60.dp, height = 44.dp) //
        )

        Image(
            painter = painterResource(id = com.NombreProyecto.R.drawable.facebook),
            contentDescription = null,
            modifier = Modifier.size(width = 60.dp, height = 44.dp)
        )

        Image(
            painter = painterResource(id = com.NombreProyecto.R.drawable.apple),
            contentDescription = null,
            modifier = Modifier.size(width = 60.dp, height = 44.dp)
        )
    }
}