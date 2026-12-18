package com.animia.mvp

import android.app.Application
import com.animia.mvp.di.AppContainer

class AnimIAApplication : Application() {
    val container: AppContainer by lazy { AppContainer(this) }
}
