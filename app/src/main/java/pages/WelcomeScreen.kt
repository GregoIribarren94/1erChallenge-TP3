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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import components.components.welcomeScreen.ButtonAction
import components.components.welcomeScreen.Imagen
import components.components.welcomeScreen.textoPrincial
import textoDescriptivo

@Composable
fun WelcomeScreen(navController: NavController){

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 40.dp),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        Imagen()

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            textoPrincial()
            Spacer(modifier = Modifier.height(5.dp))

            textoDescriptivo()
        }

        ButtonAction(navController)
    }
}
