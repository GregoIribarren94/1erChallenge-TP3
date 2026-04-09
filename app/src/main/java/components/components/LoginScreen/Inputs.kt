package components.components.LoginScreen
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import com.NombreProyecto.ui.theme.BlueCustom
import androidx.compose.ui.unit.sp

@Composable
fun EmailInput() {
    var email by remember { mutableStateOf("") }

    OutlinedTextField(
        value = email, // valor actual del input (lo que el usuario escribe)
        onValueChange = { email = it }, // se ejecuta cuando el usuario escribe algo (actualiza el estado)
        placeholder = {
            Text(
                "Email",
                fontSize = 20.sp
            )
        },
        textStyle = TextStyle(fontSize = 20.sp), //
        modifier = Modifier
            .width(357.dp) // ancho fijo del input
            .height(64.dp), // alto del input

        shape = RoundedCornerShape(10.dp), // bordes redondeados (radio de 10dp)
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = BlueCustom, //  color del borde cuando el input está seleccionado
            unfocusedBorderColor = BlueCustom, // color del borde cuando NO está seleccionado
            focusedContainerColor = Color(0xFFEDEDED), // color de fondo cuando está seleccionado
            unfocusedContainerColor = Color(0xFFEDEDED) //  color de fondo cuando NO está seleccionado
        ),

        )


}

@Composable
fun PasswordInput() {
    var password by remember { mutableStateOf("") }

    OutlinedTextField(
        value = password,
        onValueChange = { password = it },
        placeholder = {
            Text(
                "Password",
                fontSize = 20.sp
            )
        },
        visualTransformation = PasswordVisualTransformation(),
        textStyle = TextStyle(fontSize = 20.sp),
        modifier = Modifier
            .width(357.dp)
            .height(64.dp),
        shape = RoundedCornerShape(10.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = BlueCustom,
            unfocusedBorderColor = BlueCustom,
            focusedContainerColor = Color(0xFFEDEDED),
            unfocusedContainerColor = Color(0xFFEDEDED)
        ),
        singleLine = true
    )



}

@Composable
fun ConfirmPasswordInput() {
    var confirmPassword by remember { mutableStateOf("") }

    OutlinedTextField(
        value = confirmPassword,
        onValueChange = { confirmPassword = it },
        placeholder = {
            Text(
                "Confirm Password",
                fontSize = 20.sp
            )
        },
        visualTransformation = PasswordVisualTransformation(),
        textStyle = TextStyle(fontSize = 20.sp),
        modifier = Modifier
            .width(357.dp)
            .height(64.dp),
        shape = RoundedCornerShape(10.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = BlueCustom,
            unfocusedBorderColor = BlueCustom,
            focusedContainerColor = Color(0xFFEDEDED),
            unfocusedContainerColor = Color(0xFFEDEDED)
        ),
        singleLine = true
    )
}