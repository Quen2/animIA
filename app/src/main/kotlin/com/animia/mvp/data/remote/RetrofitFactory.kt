package com.animia.mvp.data.remote

import com.animia.mvp.BuildConfig
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.converter.scalars.ScalarsConverterFactory
import java.util.concurrent.TimeUnit

/** Factory : construit les clients HTTP des API distantes avec la même configuration. */
object RetrofitFactory {

    val json = Json {
        ignoreUnknownKeys = true
        explicitNulls = false
        isLenient = true
    }

    inline fun <reified T> create(
        baseUrl: String,
        connectTimeoutSec: Long,
        readTimeoutSec: Long,
        acceptsPlainText: Boolean = false
    ): T = Retrofit.Builder()
        .baseUrl(baseUrl)
        .client(httpClient(connectTimeoutSec, readTimeoutSec))
        .apply { if (acceptsPlainText) addConverterFactory(ScalarsConverterFactory.create()) }
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()
        .create(T::class.java)

    fun httpClient(connectTimeoutSec: Long, readTimeoutSec: Long): OkHttpClient =
        OkHttpClient.Builder()
            .connectTimeout(connectTimeoutSec, TimeUnit.SECONDS)
            .readTimeout(readTimeoutSec, TimeUnit.SECONDS)
            .addInterceptor(
                HttpLoggingInterceptor().apply {
                    level = if (BuildConfig.DEBUG) {
                        HttpLoggingInterceptor.Level.BASIC
                    } else {
                        HttpLoggingInterceptor.Level.NONE
                    }
                }
            )
            .build()
}
