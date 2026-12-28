package com.animia.mvp.data.local

import android.content.Context
import com.animia.mvp.domain.port.OnboardingStore

/** « Tutoriel vu » dans les préférences de l'appli : un booléen lu au démarrage (spec US-03). */
class SharedPrefsOnboardingStore(context: Context) : OnboardingStore {

    private val prefs = context.getSharedPreferences("animia_prefs", Context.MODE_PRIVATE)

    override val isDone: Boolean get() = prefs.getBoolean(KEY_DONE, false)

    override fun markDone() {
        prefs.edit().putBoolean(KEY_DONE, true).apply()
    }

    private companion object {
        const val KEY_DONE = "onboarding_done"
    }
}
