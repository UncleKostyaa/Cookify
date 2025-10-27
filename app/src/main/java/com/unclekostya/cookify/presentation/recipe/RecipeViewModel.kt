package com.unclekostya.cookify.presentation.recipe

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.unclekostya.cookify.data.remote.InstructionResponse
import com.unclekostya.cookify.data.remote.RecipeInstance
import kotlinx.coroutines.launch

class RecipeViewModel : ViewModel() {
    val step = mutableStateOf("Loading steps...")

    val steps = mutableStateOf<List<InstructionResponse>>(emptyList())

    fun fetchInstruction(
      recipeId: Int?
    ) {
        viewModelScope.launch {
            try {
                val response = RecipeInstance.api.getAnalyzedInstructions(
                    recipeId = recipeId ?: 0
                )

                steps.value = response
                step.value = "Loaded."
            } catch ( e: Exception) {
                step.value = "Error: ${e.message}"
            }
        }
    }
}