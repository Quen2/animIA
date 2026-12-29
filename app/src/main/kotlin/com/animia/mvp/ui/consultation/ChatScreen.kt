package com.animia.mvp.ui.consultation

import android.Manifest
import android.content.Context
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.animia.mvp.ui.consultation.article.ArticleDetailScreen
import com.animia.mvp.ui.history.HistoryScreen
import com.animia.mvp.ui.consultation.components.AskActions
import com.animia.mvp.ui.navigation.LocalNavBarClearance
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.Scaffold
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
import com.animia.mvp.ui.consultation.components.ChatInputBar
import com.animia.mvp.ui.consultation.components.ConsultationHome
import com.animia.mvp.ui.consultation.components.ConsultationTopBar
import com.animia.mvp.ui.consultation.components.ConversationContent
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import java.io.File
import com.animia.mvp.ui.theme.AnimIATheme

/** Écran de consultation : branche l'UI sur le ViewModel et gère caméra, galerie, micro. */
@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun ChatScreen(viewModel: ChatViewModel = viewModel(factory = ChatViewModel.Factory)) {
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
    val recordSound = { withMic { viewModel.recordAnimalSound() } }

    // Accueil tant que rien n'est demandé ; « writing » = chat ouvert depuis l'accueil, encore vide.
    var writing by rememberSaveable { mutableStateOf(false) }
    var showHistory by rememberSaveable { mutableStateOf(false) }
    // Incrémenté par « Une autre question ? » : redonne le focus au champ de saisie.
    var focusSignal by remember { mutableIntStateOf(0) }
    val showHome = !state.hasConversation && !writing
    BackHandler(enabled = writing && !state.hasConversation) { writing = false }

    // L'écran d'article se pose par-dessus : le fil reste composé et garde sa position (spec US-12).
    Box(Modifier.fillMaxSize()) {
    Scaffold(
        containerColor = AnimIATheme.colors.surface,
        contentWindowInsets = WindowInsets(0),
        snackbarHost = {
            // Sur l'accueil (sans barre de saisie), on s'écarte nous-mêmes de la barre de navigation.
            SnackbarHost(
                snackbarHostState,
                Modifier.padding(bottom = if (showHome) LocalNavBarClearance.current else 0.dp)
            ) { data -> Snackbar(data, actionColor = AnimIATheme.colors.pale) }
        },
        topBar = { if (!showHome) ConsultationTopBar(onReset = { viewModel.resetConversation(); writing = false }) },
        bottomBar = {
            if (!showHome) {
                ChatInputBar(
                    onSend = viewModel::sendUserText,
                    onCamera = startCamera,
                    onGallery = openGallery,
                    onVoiceToggle = toggleVoice,
                    isListening = state.status == Status.LISTENING,
                    onSoundRecord = recordSound,
                    isRecording = state.status == Status.RECORDING,
                    focusSignal = focusSignal,
                    liveText = state.partialVoice,
                    dictatedText = state.voiceDraft,
                    onDictationConsumed = viewModel::consumeVoiceDraft,
                    autoFocus = writing && !state.hasConversation,
                    modifier = Modifier.padding(bottom = LocalNavBarClearance.current)
                )
            }
        }
    ) { padding ->
        when {
            showHome -> ConsultationHome(
                status = state.status,
                actions = AskActions(
                    onAsk = { writing = true },
                    onCamera = startCamera,
                    onGallery = openGallery,
                    onVoice = { writing = true; toggleVoice() },
                    onSound = { writing = true; recordSound() }
                ),
                onHistory = { showHistory = true }
            )
            state.hasConversation -> ConversationContent(
                state = state,
                padding = padding,
                onToggleDetails = viewModel::toggleLastAnswerDetails,
                onAnotherQuestion = { focusSignal++ },
                onOpenArticle = viewModel::openArticle
            )
            else -> Box(Modifier.fillMaxSize().padding(padding))
        }
    }
    if (showHistory) {
        HistoryScreen(
            onBack = { showHistory = false },
            onOpen = { saved ->
                viewModel.restore(saved)
                showHistory = false
                writing = false
            }
        )
    }
    state.openedArticle?.let { detail ->
        ArticleDetailScreen(
            detail = detail,
            animalImageUrl = state.animalImageUrl,
            onBack = viewModel::closeArticle,
            onLinkUnavailable = { viewModel.reportError(LINK_UNAVAILABLE) }
        )
        SnackbarHost(
            snackbarHostState,
            Modifier.align(Alignment.BottomCenter).padding(bottom = LocalNavBarClearance.current)
        ) { data -> Snackbar(data, actionColor = AnimIATheme.colors.pale) }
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
