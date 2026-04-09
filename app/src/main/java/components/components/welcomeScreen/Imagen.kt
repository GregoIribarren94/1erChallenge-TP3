package components.components.welcomeScreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.NombreProyecto.R

@Composable
fun Imagen(){
    // 🔹 Imagen superior
    Image(
        painter = painterResource(id = R.drawable.welcome_image), // imagen desde drawable
        contentDescription = "Imagen", // descripción para accesibilidad
        modifier = Modifier
            .width(363.dp)
            .height(370.dp)) // altura de la imagen
}
