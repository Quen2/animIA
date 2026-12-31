package com.animia.mvp.ui.components.mascot

import android.annotation.SuppressLint
import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import app.rive.runtime.kotlin.RiveAnimationView

/** Contrat avec le fichier Rive (brief `docs/MASCOTTE-RIVE.md`). */
internal object RiveContract {
    const val FILE = "mascot"
    const val STATE_MACHINE = "Chenille"
    const val MOOD_INPUT = "humeur"
    const val TAP_TRIGGER = "toucher"
}

/** Identifiant de `res/raw/mascot.riv`, ou 0 tant que la designeuse ne l'a pas livré. */
@SuppressLint("DiscouragedApi")
internal fun riveMascotResource(context: Context): Int =
    context.resources.getIdentifier(RiveContract.FILE, "raw", context.packageName)

@Composable
internal fun rememberRiveMascotResource(): Int {
    val context = LocalContext.current
    return remember(context) { riveMascotResource(context) }
}

/** Chenille jouée par Rive : l'humeur passe par l'entrée nombre, le toucher par le déclencheur. */
@Composable
internal fun RiveMascot(resource: Int, mood: MascotMood, tapCount: Int, modifier: Modifier) {
    AndroidView(
        modifier = modifier,
        factory = { context ->
            RiveAnimationView(context).apply {
                setRiveResource(resource, stateMachineName = RiveContract.STATE_MACHINE, autoplay = true)
            }
        },
        update = { view ->
            view.setNumberState(RiveContract.STATE_MACHINE, RiveContract.MOOD_INPUT, mood.ordinal.toFloat())
            if (tapCount > 0 && view.tag != tapCount) {
                view.tag = tapCount
                view.fireState(RiveContract.STATE_MACHINE, RiveContract.TAP_TRIGGER)
            }
        }
    )
}
