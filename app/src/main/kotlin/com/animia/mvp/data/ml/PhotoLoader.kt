package com.animia.mvp.data.ml

import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/** Décode une photo (caméra ou galerie) hors du thread principal, EXIF corrigé. */
interface PhotoLoader {
    suspend fun load(uri: Uri): Bitmap?
}

/** Implémentation Android (lecture du fichier via le `Context`). */
class AndroidPhotoLoader(private val context: Context) : PhotoLoader {
    override suspend fun load(uri: Uri): Bitmap? = withContext(Dispatchers.IO) {
        ImageLoader.load(context, uri)
    }
}
