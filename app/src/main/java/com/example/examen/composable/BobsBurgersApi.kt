package com.example.examen.composable
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

// 1. Definimos el endpoint
interface BobsBurgersApi {
    @GET("characters/")
    suspend fun getCharacters(): List<Character>
}

// 2. Creamos el cliente Singleton de Retrofit
object RetrofitClient {
    private const val BASE_URL = "https://bobsburgers-api.herokuapp.com/"

    val apiService: BobsBurgersApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(BobsBurgersApi::class.java)
    }
}
