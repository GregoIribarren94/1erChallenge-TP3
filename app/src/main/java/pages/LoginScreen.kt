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
import components.components.LoginScreen.LoginTextoDescriptivo
import components.components.registerScreen.LoginTextoPrincial
import components.components.LoginScreen.PasswordInput
import components.components.LoginScreen.SocialLogin
import components.components.LoginScreen.botonSigIn
import components.components.LoginScreen.textoNuevaCuentaLogin
import components.components.LoginScreen.textoPasswordOlvidada
import components.components.LoginScreen.textoRedesSociales

@Composable
fun LoginScreen(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
        verticalArrangement = Arrangement.Center, // 👈 centrado
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        LoginTextoPrincial()

        Spacer(modifier = Modifier.height(8.dp))

        LoginTextoDescriptivo()

        Spacer(modifier = Modifier.height(32.dp))

        EmailInput()

        Spacer(modifier = Modifier.height(16.dp))

        PasswordInput()
        textoPasswordOlvidada()

        botonSigIn()

        Spacer(modifier = Modifier.height(16.dp))

        textoNuevaCuentaLogin()



        textoRedesSociales()
        SocialLogin()


    }
}