package com.unclekostya.cookify.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController

import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.unclekostya.cookify.presentation.recipe.RecipeScreen
import com.unclekostya.cookify.presentation.recipes.SharedRecipeViewModel

import com.unclekostya.cookify.presentation.recipes.RecipesScreen

@Composable
fun NavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier,

) {
    val sharedViewModel: SharedRecipeViewModel = viewModel()
    NavHost(
        navController = navController, startDestination = "recipes"
    ) {
        composable("recipes") {
            RecipesScreen(navController,sharedViewModel)
        }
        composable("recipe") {
            RecipeScreen(sharedViewModel = sharedViewModel)
        }
    }
}