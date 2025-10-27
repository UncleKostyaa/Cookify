package com.unclekostya.cookify.presentation.recipes

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.unclekostya.cookify.data.remote.RecipeResponse

class SharedRecipeViewModel : ViewModel() {
    var selectedRecipe by mutableStateOf<RecipeResponse?>(null)
}