package com.unclekostya.cookify.presentation.recipes

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.unclekostya.cookify.R

@Composable
fun RecipesScreen(
    navController: NavController,
    sharedViewModel: SharedRecipeViewModel,
    modifier: Modifier = Modifier
){
    val viewModel: RecipesViewModel = viewModel()
    val recipes = viewModel.recipes.value

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp)
            .verticalScroll(rememberScrollState())
    ) {
        var ingredients by remember { mutableStateOf("") }

        Text(
            text = stringResource(R.string.ui_component_hint_for_textfield),
            fontSize = 16.sp,
            modifier = modifier
                .fillMaxWidth()
        )
        TextField(
            value = ingredients,
            singleLine = true,
            onValueChange = {
                ingredients = it
            },
            modifier = modifier
                .fillMaxWidth()
                .padding(24.dp)
        )
        Button(
            modifier = modifier
                .clip(RoundedCornerShape(12.dp)),
            onClick = {
                viewModel.fetchRecipe(
                    ingredients = ingredients,
                    number = 15,
                    ranking = 1,
                    ignorePantry = true
                )

        }) {
            Text(
                text = "Find recipes"
            )
        }

        recipes.forEach { item ->
            Card(
                modifier = modifier
                    .fillMaxWidth()
                    .padding(12.dp)
                    .clickable(onClick = {
                        sharedViewModel.selectedRecipe = item
                        navController.navigate("recipe")
                    })

            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = rememberAsyncImagePainter("${item.imageUrl}"),
                        contentDescription = null,
                        modifier = modifier
                            .size(200.dp)
                            .padding(8.dp)
                            .clip(RoundedCornerShape(52.dp)),
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = item.title ?: "",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        modifier = modifier
                            .padding(end = 12.dp)
                            .weight(1f)
                    )
                }
            }
        }
    }

}

