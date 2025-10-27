package com.unclekostya.cookify.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RecipeInstance {
    private const val  BASE_URL = "https://api.spoonacular.com/recipes/"

    val api: RecipeService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(RecipeService::class.java)
    }
}