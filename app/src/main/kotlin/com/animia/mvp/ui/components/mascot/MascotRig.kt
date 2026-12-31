package com.animia.mvp.ui.components.mascot

import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.floor
import kotlin.math.sin

/**
 * Transformation d'un calque. Rotation en degrés ; [dx]/[dy] : pour le corps en fraction de la hauteur
 * du dessin, pour la tête et les lunettes en unités du dessin (206 × 242).
 */
internal data class Part(
    val rotation: Float = 0f,
    val scaleX: Float = 1f,
    val scaleY: Float = 1f,
    val dx: Float = 0f,
    val dy: Float = 0f
) {
    operator fun plus(o: Part) = Part(rotation + o.rotation, scaleX * o.scaleX, scaleY * o.scaleY, dx + o.dx, dy + o.dy)
    fun lerp(o: Part, w: Float) = Part(
        mix(rotation, o.rotation, w), mix(scaleX, o.scaleX, w), mix(scaleY, o.scaleY, w), mix(dx, o.dx, w), mix(dy, o.dy, w)
    )
}

/**
 * Squelette d'animation de la chenille à un instant (spec US-49), calques comme dans Rive :
 * corps, tête (en retard), lunettes (rebond), yeux (1 = ouverts), bouche (échelle verticale), reflets.
 */
internal data class MascotRig(
    val body: Part = Part(),
    val head: Part = Part(),
    val glasses: Part = Part(),
    val eyeOpen: Float = 1f,
    val mouth: Float = 1f,
    val glint: Float = 1f
) {
    fun lerp(o: MascotRig, w: Float) = MascotRig(
        body.lerp(o.body, w), head.lerp(o.head, w), glasses.lerp(o.glasses, w),
        mix(eyeOpen, o.eyeOpen, w), mix(mouth, o.mouth, w), mix(glint, o.glint, w)
    )

    companion object {
        val Still = MascotRig()
    }
}

/** Durée des transitions entre humeurs (s). */
internal const val MOOD_BLEND_SEC = 0.3f

/** Pose complète de l'humeur [mood] au temps [t] (secondes) : pure, testée sans téléphone. */
internal fun rigAt(mood: MascotMood, t: Float): MascotRig {
    val body = bodyAt(mood, t)
    // Continuité : la tête refait le mouvement du corps avec 70 ms de retard (chevauchement).
    val lagged = bodyAt(mood, t - 0.07f)
    val follow = Part(rotation = (lagged.rotation - body.rotation) * 0.8f, dy = (lagged.dy - body.dy) * 242f * 0.6f)
    val head = headPose(mood, t) + follow
    val glasses = Part(dy = follow.dy * 0.5f + glassesPush(t, mood))
    return MascotRig(body, head, glasses, eyeOpen = eyes(mood, t), mouth = mouth(mood, t), glint = glint(t))
}

/** Réaction au toucher [since] secondes après : petit saut avec anticipation, puis rien après 0,9 s. */
internal fun tapReaction(since: Float): Part = if (since !in 0f..0.9f) Part() else hop(since / 0.9f, height = 0.09f)

// --- Corps ---

private fun bodyAt(mood: MascotMood, t: Float): Part = when (mood) {
    MascotMood.REPOS -> breath(t, 3.6f, 0.025f)
    MascotMood.SALUE -> breath(t, 3f, 0.02f) + Part(rotation = 6f * swing(t, 1.4f))
    MascotMood.ECOUTE -> breath(t, 3.2f, 0.02f) + Part(rotation = -5f + 1.5f * swing(t, 2.4f))
    MascotMood.REFLECHIT -> breath(t, 4f, 0.02f) + Part(rotation = 3f * swing(t, 5f))
    MascotMood.PARLE -> breath(t, 2.8f, 0.02f) + Part(dy = -0.006f * abs(sin(t * 7.3f)))
    MascotMood.CONTENTE -> hop(cycle(t, 1.1f), height = 0.07f)
    MascotMood.DESOLEE -> breath(t, 4.6f, 0.03f) + Part(rotation = -4f, scaleX = 1.02f, scaleY = 0.95f, dy = 0.01f)
    MascotMood.FETE -> hop(cycle(t, 0.85f), height = 0.12f) + Part(rotation = 9f * swing(t, 1.7f))
}

/** Respiration à volume constant : quand elle s'étire, elle s'affine d'autant. */
internal fun breath(t: Float, period: Float, amount: Float): Part {
    val stretch = 1f + amount * smoothWave(t, period)
    return Part(scaleX = 1f / stretch, scaleY = stretch)
}

/**
 * Saut sur un cycle [u] (0..1) : anticipation (tassée) 0-0,15, vol étiré 0,15-0,6,
 * atterrissage écrasé 0,6-0,75, rebond qui se stabilise 0,75-1.
 */
internal fun hop(u: Float, height: Float): Part = when {
    u < 0.15f -> squash(easeInOut(u / 0.15f) * 0.09f)
    u < 0.6f -> {
        val k = (u - 0.15f) / 0.45f
        val stretch = 0.07f * (1f - abs(2f * k - 1f))
        squash(-stretch) + Part(dy = -height * sin(PI.toFloat() * k))
    }
    u < 0.75f -> squash(0.08f * sin(PI.toFloat() * (u - 0.6f) / 0.15f))
    else -> squash(-0.02f * sin(PI.toFloat() * (u - 0.75f) / 0.25f))
}

/** Écrasement [a] > 0 (plus large, plus bas) ou étirement [a] < 0, volume conservé. */
private fun squash(a: Float) = Part(scaleX = 1f / (1f - a), scaleY = 1f - a)

// --- Tête, lunettes, yeux, bouche, reflets ---

private fun headPose(mood: MascotMood, t: Float): Part = when (mood) {
    MascotMood.REPOS -> Part(rotation = 2f * smoothWave(t, 6.2f))
    MascotMood.SALUE -> Part(rotation = 12f * swing(t - 0.1f, 1.4f))
    MascotMood.ECOUTE -> Part(rotation = -14f + 2f * smoothWave(t, 2.4f), dy = 1f)
    MascotMood.REFLECHIT -> Part(rotation = -7f + 2f * smoothWave(t, 4.4f), dy = -3f)
    MascotMood.PARLE -> Part(rotation = 2.5f * sin(t * 2.9f) * sin(t * 1.1f), dy = -1f * abs(sin(t * 7.3f)))
    MascotMood.CONTENTE -> Part(rotation = 4f * swing(t, 1.1f))
    MascotMood.DESOLEE -> Part(rotation = 9f, dy = 6f)
    MascotMood.FETE -> Part(rotation = 8f * swing(t - 0.1f, 0.85f))
}

/** Clignement : un par case de 3,6 s, à un moment tiré au sort, parfois double. */
internal fun eyes(mood: MascotMood, t: Float): Float {
    val base = when (mood) {
        MascotMood.DESOLEE -> 0.6f
        MascotMood.REFLECHIT -> 0.8f
        else -> 1f
    }
    val cell = floor(t / 3.6f).toInt()
    val start = cell * 3.6f + 0.4f + 2.6f * hash(cell)
    val single = blinkCurve(t - start)
    val double = if (hash(cell + 97) > 0.7f) blinkCurve(t - start - 0.28f) else 1f
    return base * minOf(single, double)
}

/** Fermeture rapide (0,06 s), courte pause, ouverture un peu plus lente (0,08 s). */
private fun blinkCurve(dt: Float): Float = when {
    dt < 0f || dt > 0.17f -> 1f
    dt < 0.06f -> 1f - 0.9f * easeInOut(dt / 0.06f)
    dt < 0.09f -> 0.1f
    else -> 0.1f + 0.9f * easeInOut((dt - 0.09f) / 0.08f)
}

private fun mouth(mood: MascotMood, t: Float): Float = when (mood) {
    MascotMood.PARLE -> {
        // Syllabes irrégulières, et une pause de temps en temps (phrase).
        val syllable = abs(sin(t * 9.7f) * sin(t * 4.1f + 1f))
        val pause = if (smoothWave(t, 2.6f) > 0.75f) 0f else 1f
        0.55f + 0.75f * syllable * pause
    }
    MascotMood.CONTENTE, MascotMood.FETE -> 1.15f
    MascotMood.ECOUTE -> 0.85f
    MascotMood.REFLECHIT -> 0.75f
    MascotMood.DESOLEE -> 0.5f
    else -> 1f
}

/** Les lunettes remontées d'un coup de temps en temps (repos et réflexion), avec un petit rebond. */
private fun glassesPush(t: Float, mood: MascotMood): Float {
    if (mood != MascotMood.REPOS && mood != MascotMood.REFLECHIT) return 0f
    val cell = floor(t / 7f).toInt()
    val dt = t - (cell * 7f + 1f + 4.5f * hash(cell + 31))
    return when {
        dt < 0f || dt > 0.6f -> 0f
        dt < 0.12f -> -3.5f * easeInOut(dt / 0.12f)
        else -> -3.5f * (1f - easeInOut((dt - 0.12f) / 0.48f)) * (1f + 0.3f * sin((dt - 0.12f) * 20f))
    }
}

/** Reflet qui s'allume brièvement toutes les 5 s environ. */
private fun glint(t: Float): Float {
    val cell = floor(t / 5f).toInt()
    val dt = t - (cell * 5f + 1.5f * hash(cell + 7))
    return if (dt !in 0f..0.6f) 0.8f else 0.8f + 0.6f * sin(PI.toFloat() * dt / 0.6f)
}

// --- Outils ---

private fun cycle(t: Float, period: Float): Float = ((t / period) % 1f + 1f) % 1f
private fun smoothWave(t: Float, period: Float): Float = sin(2f * PI.toFloat() * t / period)
private fun swing(t: Float, period: Float): Float = smoothWave(t, period)
internal fun easeInOut(x: Float): Float { val c = x.coerceIn(0f, 1f); return c * c * (3f - 2f * c) }
private fun mix(a: Float, b: Float, w: Float) = a + (b - a) * w
private fun hash(n: Int): Float {
    val v = sin(n * 12.9898 + 78.233) * 43758.5453
    return (v - floor(v)).toFloat()
}
