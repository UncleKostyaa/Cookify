package com.unclekostya.cookify.presentation.recipe

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import com.unclekostya.cookify.presentation.recipes.SharedRecipeViewModel

@Composable
fun RecipeScreen(
    modifier: Modifier = Modifier,
    sharedViewModel: SharedRecipeViewModel = viewModel()
) {
    val recipe = sharedViewModel.selectedRecipe
    val ingredients = (recipe?.missedIngredients.orEmpty() + recipe?.usedIngredients.orEmpty())
        .distinctBy { it.name }


    val viewModel: RecipeViewModel = viewModel()
    val steps = viewModel.steps.value
    val allSteps = steps.flatMap { it.steps.orEmpty() }



    LaunchedEffect(recipe?.id) {
        viewModel.fetchInstruction(recipe?.id)
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
    ) {
        Text(
            text = recipe?.title ?: "",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = modifier
                .padding(top = 26.dp)

        )
        Column(
            modifier = modifier
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = rememberAsyncImagePainter(recipe?.imageUrl),
                contentDescription = null,
                modifier = modifier
                    .size(200.dp)
                    .clip(RoundedCornerShape(52.dp))

            )
            ingredients.forEach { it ->
                Text(
                    text = "${it.name} - ${it.amount}",
                    modifier = modifier
                        .padding(10.dp),
                    fontSize = 14.sp
                )
            }
            Text(
                text = "How to cook: "
            )
            allSteps.forEach { it ->
                Text(
                    text = "${it?.number} - ${it?.step}",
                    modifier = modifier
                        .padding(10.dp)
                        .fillMaxWidth(),
                    fontSize = 14.sp
                )
            }
        }
    }
}