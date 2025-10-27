package com.unclekostya.cookify.data.remote

import com.google.gson.annotations.SerializedName

data class RecipeResponse(
    @SerializedName("id") val id: Int?,
    @SerializedName("image") val imageUrl: String?,
    @SerializedName("imageType") val imageType: String?,
    @SerializedName("title") val title: String?,
    @SerializedName("missedIngredients") val missedIngredients: List<Ingredients>,
    @SerializedName("usedIngredients") val usedIngredients: List<Ingredients>
)

data class Ingredients(
    @SerializedName("name") val name: String?,
    @SerializedName("amount") val amount: Double?,
    @SerializedName("unit") val unit: String?,
    @SerializedName("image") val imageUrl: String?
)

data class InstructionResponse(
    @SerializedName("steps") val steps: List<Step?>
)

data class Step(
    @SerializedName("number") val number: Int?,
    @SerializedName("step") val step: String?
)