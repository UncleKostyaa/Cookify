package com.unclekostya.cookify.data.remote

import com.unclekostya.cookify.BuildConfig
import retrofit2.http.GET

interface RecipeService {


    @GET("findByIngredients")
    suspend fun getByIngredients(
        @retrofit2.http.Header("x-api-key") apiKey: String = BuildConfig.SPOONACULAR_API_KEY,
        @retrofit2.http.Query("ingredients") ingredients : String,
        @retrofit2.http.Query("number") number: Int,
        @retrofit2.http.Query("ranking")ranking: Int,
        @retrofit2.http.Query("ignorePantry")ignorePantry: Boolean
    ) : List<RecipeResponse>
}