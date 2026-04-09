package pages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import components.components.LoginScreen.EmailInput
import components.components.LoginScreen.PasswordInput
import components.components.LoginScreen.ConfirmPasswordInput
import components.components.LoginScreen.RegisterTextoPrincial
import components.components.LoginScreen.SocialLogin
import components.components.LoginScreen.textoRedesSociales
import components.components.registerScreen.LoginTextoPrincial
import components.components.registerScreen.RegisterTextoDescriptivo
import components.components.registerScreen.botonSigUp
import components.components.registerScreen.textoNuevaCuentaRegistro

@Composable
fun RegisterScreen(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        RegisterTextoPrincial()
        Spacer(modifier = Modifier.height(8.dp))

        RegisterTextoDescriptivo()
        Spacer(modifier = Modifier.height(32.dp))

        EmailInput()
        Spacer(modifier = Modifier.height(16.dp))

        PasswordInput()
        Spacer(modifier = Modifier.height(16.dp))

        ConfirmPasswordInput()
        Spacer(modifier = Modifier.height(30.dp))

        botonSigUp()

        textoNuevaCuentaRegistro()
        Spacer(modifier = Modifier.height(40.dp))

        textoRedesSociales()
        Spacer(modifier = Modifier.height(5.dp))

        SocialLogin()


    }
}