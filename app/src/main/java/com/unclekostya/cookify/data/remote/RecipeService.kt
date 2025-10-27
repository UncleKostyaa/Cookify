package com.unclekostya.cookify.data.remote

import com.unclekostya.cookify.BuildConfig
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Path
import retrofit2.http.Query

interface RecipeService {


    @GET("findByIngredients")
    suspend fun getByIngredients(
        @Header("x-api-key") apiKey: String = BuildConfig.SPOONACULAR_API_KEY,
        @Query("ingredients") ingredients : String,
        @Query("number") number: Int,
        @Query("ranking")ranking: Int,
        @Query("ignorePantry")ignorePantry: Boolean
    ) : List<RecipeResponse>

    @GET("{id}/analyzedInstructions")
    suspend fun getAnalyzedInstructions(
        @Path("id") recipeId: Int,
        @Header("x-api-key") apiKey: String = BuildConfig.SPOONACULAR_API_KEY
    ) : List<InstructionResponse>
}