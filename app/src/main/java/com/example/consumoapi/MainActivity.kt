package com.example.consumoapi

import PokemonScreen
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import com.example.consumoapi.ui.theme.ConsumoAPITheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ConsumoAPITheme {
               val navController = rememberNavController()
                PokemonScreen(navController)
            }
        }
    }
}