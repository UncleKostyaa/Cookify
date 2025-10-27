package com.unclekostya.cookify.presentation.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.unclekostya.cookify.presentation.recipes.RecipeScreen
import com.unclekostya.cookify.ui.theme.CookifyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CookifyTheme {
                RecipeScreen()
            }
        }
    }
}