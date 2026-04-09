package com.NombreProyecto

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import com.NombreProyecto.ui.theme.PrimerProyectoEjemploTheme
import components.components.welcomeScreen.Imagen
import pages.LoginScreen
import pages.RegisterScreen
import pages.WelcomeScreen
import androidx.navigation.compose.*

// Composable principal (pantalla)
import androidx.navigation.compose.rememberNavController
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Permite usar toda la pantalla (edge to edge)
        enableEdgeToEdge()

        // Define el contenido de la app usando Compose
        setContent {
            PrimerProyectoEjemploTheme {

                // Contenedor base con fondo
                Surface(
                    modifier = Modifier.fillMaxSize(), // ocupa toda la pantalla
                    color = MaterialTheme.colorScheme.background // color de fondo del tema
                ) {
                    MainScreen() // llamamos a nuestra pantalla principal
                }
            }
        }
    }
}




@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "welcome") {

        composable("welcome") {
            WelcomeScreen(navController)
        }

        composable("login") {
            LoginScreen(navController)
        }
    }
}



@Composable
fun MainScreen() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "welcome"
    ) {

        composable("welcome") {
            WelcomeScreen(navController)
        }

        composable("login") {
            LoginScreen(navController)
        }

        composable("register") {
            RegisterScreen(navController)
        }
    }


}


