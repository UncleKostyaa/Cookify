package com.unclekostya.cookify.presentation.recipes

import android.view.View
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.unclekostya.cookify.data.remote.RecipeResponse

@Composable
fun RecipeScreen(modifier: Modifier = Modifier){
    val viewModel: RecipeViewModel = viewModel()
    val recipes = viewModel.recipes.value
    val countOfRecipes = viewModel.recipe.value


    Column {
        recipes.forEach { item ->
            Card {
                Text(
                    text = item.title ?: ""
                )
            }
        }
        Spacer(modifier = modifier.padding(top = 72.dp))
        Text(text = countOfRecipes)
    }

}

