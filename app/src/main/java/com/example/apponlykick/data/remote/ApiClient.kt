package com.example.apponlykick.data.remote

import com.example.apponlykick.repository.SettingsRepository
import com.example.apponlykick.util.Constants.BASE_URL
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

// 1. Convertido a una clase para recibir dependencias
class ApiClient(settingsRepository: SettingsRepository) {

    // 2. Interceptor que añade el token a las cabeceras
    private val authInterceptor = Interceptor { chain ->
        // Obtenemos el token de forma síncrona.
        // runBlocking se usa aquí por necesidad del interceptor, pero es seguro
        // porque DataStore es rápido y la operación es en un hilo de fondo de OkHttp.
        val token = runBlocking { settingsRepository.authToken.first() }

        val originalRequest = chain.request()
        val requestBuilder = originalRequest.newBuilder()

        // Si el token existe, lo añadimos a la cabecera
        if (!token.isNullOrBlank()) {
            requestBuilder.header("Authorization", "Bearer $token")
        }

        chain.proceed(requestBuilder.build())
    }

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    // 3. Cliente OkHttp actualizado con el interceptor de autenticación
    private val client = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .addInterceptor(loggingInterceptor)
        .addInterceptor(authInterceptor) // <-- Interceptor añadido
        .build()

    // 4. El servicio ahora es una propiedad de la instancia de la clase
    val service: ApiService = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(client)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(ApiService::class.java)
}
