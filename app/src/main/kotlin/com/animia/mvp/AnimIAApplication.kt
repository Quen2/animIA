package com.animia.mvp

import android.app.Application
import coil.ImageLoader
import coil.ImageLoaderFactory
import com.animia.mvp.data.remote.RetrofitFactory
import com.animia.mvp.di.AppContainer

class AnimIAApplication : Application(), ImageLoaderFactory {
    val container: AppContainer by lazy { AppContainer(this) }

    /** Les images de Wikimedia exigent elles aussi un User-Agent qui nomme l'app (sinon 403). */
    override fun newImageLoader(): ImageLoader = ImageLoader.Builder(this)
        .okHttpClient {
            RetrofitFactory.httpClient(
                connectTimeoutSec = 10,
                readTimeoutSec = 30,
                userAgent = RetrofitFactory.APP_USER_AGENT
            )
        }
        .crossfade(true)
        .build()
}
