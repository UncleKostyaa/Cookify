package com.unclekostya.cookify.presentation.recipes

import android.service.notification.NotificationListenerService
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.unclekostya.cookify.data.remote.RecipeInstance
import com.unclekostya.cookify.data.remote.RecipeResponse
import kotlinx.coroutines.launch
import retrofit2.Retrofit

class RecipeViewModel : ViewModel() {
    val recipe = mutableStateOf("Fetching recipes...")
    val recipes = mutableStateOf<List<RecipeResponse>>(emptyList())

//    init {
//        fetchRecipe("apple", 5, 1, true)
//    }

    fun fetchRecipe(
        ingredients: String,
        number: Int,
        ranking: Int,
        ignorePantry: Boolean
    ) {
        viewModelScope.launch {
            try {
                val response = RecipeInstance.api.getByIngredients(
                    ingredients = ingredients,
                    number = number,
                    ranking = ranking,
                    ignorePantry = ignorePantry
                )
                recipes.value = response
                recipe.value  = "Loaded ${response.size} recipes"

            } catch (e: Exception) {
                recipe.value = "Error: ${e.message}"
            }
        }
    }
}