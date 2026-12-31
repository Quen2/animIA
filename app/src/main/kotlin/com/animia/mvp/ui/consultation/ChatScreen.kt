package com.animia.mvp.ui.consultation

import com.animia.mvp.ui.components.GlassHost
import androidx.activity.compose.BackHandler
import com.animia.mvp.ui.navigation.LocalPageActive
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.isImeVisible
import androidx.compose.foundation.layout.WindowInsets
import com.animia.mvp.ui.consultation.components.HomeIntro
import com.animia.mvp.ui.consultation.components.ForestBackdrop
import com.animia.mvp.ui.consultation.components.AskPanel
import com.animia.mvp.ui.consultation.components.AskLiveState
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Column
import android.Manifest
import android.content.Context
import android.net.Uri
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.animia.mvp.ui.consultation.article.ArticleDetailScreen
import com.animia.mvp.ui.consultation.article.ArticlesPage
import com.animia.mvp.ui.consultation.components.AskActions
import com.animia.mvp.ui.navigation.LocalNavBarClearance
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.FileProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.animia.mvp.data.audio.SpeechRecognizerHelper
import com.animia.mvp.ui.consultation.components.ConsultationTopBar
import com.animia.mvp.ui.consultation.components.ConversationContent
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import java.io.File
import com.animia.mvp.ui.theme.AnimIATheme

/**
 * Accueil de la consultation (spec US-33) : la mascotte et la zone de question, puis la conversation
 * sur la même page et le même fond. Branche l'UI sur le ViewModel et gère caméra, galerie, micro.
 */
@OptIn(ExperimentalPermissionsApi::class, ExperimentalLayoutApi::class)
@Composable
fun ChatScreen(
    viewModel: ChatViewModel = viewModel(factory = ChatViewModel.Factory),
    onOpenSettings: () -> Unit = {},
    onOverlayChange: (Boolean) -> Unit = {}
) {
    val state by viewModel.state.collectAsState()
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }

    // URI temporaire où la caméra écrit la photo pleine résolution
    var pendingPhotoUri by remember { mutableStateOf<Uri?>(null) }
    val takePicture = rememberLauncherForActivityResult(ActivityResultContracts.TakePicture()) { success ->
        if (success) pendingPhotoUri?.let(viewModel::onImagePicked)
    }
    val pickImage = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        uri?.let(viewModel::onImagePicked)
    }

    val speechHelper = remember {
        SpeechRecognizerHelper(
            context = context,
            onResult = viewModel::onVoiceTranscript,
            onPartial = viewModel::updatePartialVoice,
            onError = viewModel::reportError,
            onListeningChange = viewModel::setListening
        )
    }

    LaunchedEffect(state.error) {
        val message = state.error ?: return@LaunchedEffect
        // Pendant une conversation, l'erreur est déjà dans le fil avec « Réessayer » (spec US-40).
        if (state.hasConversation && state.inlineError == message) {
            viewModel.clearError()
            return@LaunchedEffect
        }
        val canRetry = state.canRetry
        val result = snackbarHostState.showSnackbar(
            message = message,
            actionLabel = if (canRetry) "Réessayer" else null,
            duration = if (canRetry) SnackbarDuration.Long else SnackbarDuration.Short
        )
        // Effacer après l'affichage : effacer avant annulerait ce LaunchedEffect (sa clé change).
        viewModel.clearError()
        if (result == SnackbarResult.ActionPerformed) viewModel.retry()
    }

    val launchCamera = {
        val uri = createImageUri(context)
        pendingPhotoUri = uri
        takePicture.launch(uri)
    }
    // Si la permission est accordée, l'action demandée démarre aussitôt ; sinon on explique pourquoi.
    val cameraPermission = rememberPermissionState(Manifest.permission.CAMERA) { granted ->
        if (granted) launchCamera() else viewModel.reportError(CAMERA_DENIED)
    }
    var pendingMicAction by remember { mutableStateOf<(() -> Unit)?>(null) }
    val micPermission = rememberPermissionState(Manifest.permission.RECORD_AUDIO) { granted ->
        if (granted) pendingMicAction?.invoke() else viewModel.reportError(MIC_DENIED)
        pendingMicAction = null
    }
    val withMic = { action: () -> Unit ->
        if (micPermission.status.isGranted) {
            action()
        } else {
            pendingMicAction = action
            micPermission.launchPermissionRequest()
        }
    }

    val startCamera = {
        if (cameraPermission.status.isGranted) launchCamera() else cameraPermission.launchPermissionRequest()
    }
    val openGallery = {
        pickImage.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
    }
    val toggleVoice = {
        if (state.status == Status.LISTENING) speechHelper.stop() else withMic { speechHelper.start() }
    }
    val recordSound = {
        if (state.soundAvailable) withMic { viewModel.recordAnimalSound() } else viewModel.explainSoundUnavailable()
    }

    // Incrémenté par « Une autre question ? » : redonne le focus au champ de saisie.
    var focusSignal by remember { mutableIntStateOf(0) }
    val hasConversation = state.hasConversation
    var showArticles by remember { mutableStateOf(false) }
    val overlay = showArticles || state.openedArticle != null
    LaunchedEffect(overlay) { onOverlayChange(overlay) }

    val actions = AskActions(
        onSend = viewModel::sendUserText,
        onCamera = startCamera,
        onGallery = openGallery,
        onVoiceToggle = toggleVoice,
        onSound = recordSound
    )
    val live = AskLiveState(
        isListening = state.status == Status.LISTENING,
        isRecording = state.status == Status.RECORDING,
        soundAvailable = state.soundAvailable,
        liveText = state.partialVoice,
        dictatedText = state.voiceDraft,
        onDictationConsumed = viewModel::consumeVoiceDraft
    )

    // Clavier ouvert : la barre du bas est cachée et la place manque, l'accueil se resserre.
    val keyboardOpen = WindowInsets.isImeVisible
    // Retour pendant une conversation : on revient à l'accueil au lieu de quitter (spec US-44).
    // Déclaré avant les pages Articles, qui gardent la priorité sur Retour quand elles sont ouvertes.
    BackHandler(enabled = hasConversation && LocalPageActive.current) { viewModel.resetConversation() }
    GlassHost(Modifier.fillMaxSize(), backdrop = { ForestBackdrop() }) {
        Column(
            Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .imePadding()
                .padding(bottom = if (keyboardOpen) 8.dp else LocalNavBarClearance.current)
        ) {
            ConsultationTopBar(
                onSettings = onOpenSettings,
                onReset = if (hasConversation) viewModel::resetConversation else null
            )
            if (hasConversation) {
                ConversationContent(
                    state = state,
                    padding = PaddingValues(0.dp),
                    onToggleDetails = viewModel::toggleLastAnswerDetails,
                    onOpenArticles = { showArticles = true },
                    onRetry = viewModel::retry,
                    modifier = Modifier.weight(1f)
                )
                AskPanel(actions, live, Modifier.padding(horizontal = 12.dp, vertical = 8.dp), focusSignal, compact = true)
            } else {
                Spacer(Modifier.weight(1f))
                HomeIntro(state.status, Modifier.fillMaxWidth(), compact = keyboardOpen)
                // Clavier ouvert : on écrit, les tuiles laissent la place (spec US-40).
                AskPanel(actions, live, Modifier.padding(horizontal = 20.dp), focusSignal, showShortcuts = !keyboardOpen)
                Spacer(Modifier.weight(1f))
            }
        }
        SnackbarHost(
            snackbarHostState,
            Modifier.align(Alignment.BottomCenter).imePadding().padding(bottom = LocalNavBarClearance.current)
        ) { data -> Snackbar(data, actionColor = AnimIATheme.colors.primary) }

        if (showArticles) {
            ArticlesPage(
                articles = state.articles,
                titles = state.articleTitles,
                onBack = { showArticles = false },
                onOpen = viewModel::openArticle
            )
        }
        // L'écran d'article se pose par-dessus : le fil reste composé et garde sa position (spec US-12).
        state.openedArticle?.let { detail ->
            ArticleDetailScreen(
                detail = detail,
                animalImageUrl = state.animalImageUrl,
                frenchTitle = state.articleTitles[detail.article.id],
                onBack = viewModel::closeArticle,
                onLinkUnavailable = { viewModel.reportError(LINK_UNAVAILABLE) }
            )
            SnackbarHost(
                snackbarHostState,
                Modifier.align(Alignment.BottomCenter).padding(bottom = 16.dp)
            ) { data -> Snackbar(data, actionColor = AnimIATheme.colors.primary) }
        }
    }
}

private const val LINK_UNAVAILABLE = "Le lien de cet article n'est pas disponible."
private const val CAMERA_DENIED =
    "Sans accès à l'appareil photo, je ne peux pas voir l'animal. Tu peux l'autoriser dans les réglages du téléphone."
private const val MIC_DENIED =
    "Sans accès au micro, je ne peux pas t'écouter. Tu peux l'autoriser dans les réglages du téléphone."

/** Crée une URI FileProvider dans le cache où la caméra écrira la photo pleine résolution. */
private fun createImageUri(context: Context): Uri {
    val file = File.createTempFile("capture_", ".jpg", context.cacheDir)
    return FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
}
