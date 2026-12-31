package com.animia.mvp.ui.components.mascot

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.RenderVectorGroup
import androidx.compose.ui.graphics.vector.VectorConfig
import androidx.compose.ui.graphics.vector.VectorPainter
import androidx.compose.ui.graphics.vector.VectorProperty
import androidx.compose.ui.graphics.vector.rememberVectorPainter

/**
 * Dessin de la chenille avec chaque groupe nommé de `mascot.xml` transformé selon [rig] (spec US-49) :
 * tete, oeil_g / oeil_d (clignement), bouche, lunettes, reflet_g / reflet_d (éclat).
 */
@Composable
internal fun rememberRiggedMascotPainter(vector: ImageVector, rig: MascotRig): VectorPainter {
    val eye = PartConfig(Part(scaleY = rig.eyeOpen))
    val glint = AlphaConfig(rig.glint)
    val configs = mapOf(
        "tete" to PartConfig(rig.head),
        "oeil_g" to eye,
        "oeil_d" to eye,
        "bouche" to PartConfig(Part(scaleY = rig.mouth)),
        "lunettes" to PartConfig(rig.glasses),
        "reflet_g" to glint,
        "reflet_d" to glint
    )
    return rememberVectorPainter(
        defaultWidth = vector.defaultWidth,
        defaultHeight = vector.defaultHeight,
        viewportWidth = vector.viewportWidth,
        viewportHeight = vector.viewportHeight,
        name = vector.name,
        tintColor = vector.tintColor,
        tintBlendMode = vector.tintBlendMode,
        autoMirror = vector.autoMirror
    ) { _, _ -> RenderVectorGroup(group = vector.root, configs = configs) }
}

/** Ajoute la transformation d'un calque à celle du dessin d'origine (pivots du XML conservés). */
private class PartConfig(private val part: Part) : VectorConfig {
    @Suppress("UNCHECKED_CAST")
    override fun <T> getOrDefault(property: VectorProperty<T>, defaultValue: T): T = when (property) {
        VectorProperty.Rotation -> ((defaultValue as Float) + part.rotation) as T
        VectorProperty.ScaleX -> ((defaultValue as Float) * part.scaleX) as T
        VectorProperty.ScaleY -> ((defaultValue as Float) * part.scaleY) as T
        VectorProperty.TranslateX -> ((defaultValue as Float) + part.dx) as T
        VectorProperty.TranslateY -> ((defaultValue as Float) + part.dy) as T
        else -> defaultValue
    }
}

/** Multiplie l'opacité d'un tracé (reflets des lunettes), sans dépasser 1. */
private class AlphaConfig(private val factor: Float) : VectorConfig {
    @Suppress("UNCHECKED_CAST")
    override fun <T> getOrDefault(property: VectorProperty<T>, defaultValue: T): T = when (property) {
        VectorProperty.FillAlpha -> ((defaultValue as Float) * factor).coerceIn(0f, 1f) as T
        else -> defaultValue
    }
}
