package com.animia.mvp.ui.consultation

import android.Manifest
import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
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
import com.animia.mvp.ui.navigation.AnimIABottomBar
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

    val cameraPermission = rememberPermissionState(Manifest.permission.CAMERA)
    val micPermission = rememberPermissionState(Manifest.permission.RECORD_AUDIO)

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
        state.error?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearError()
        }
    }

    Scaffold(
        containerColor = AnimIATheme.colors.background,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = { ConsultationTopBar(onReset = viewModel::resetConversation) },
        bottomBar = {
            Column {
                ChatInputBar(
                    onSend = viewModel::sendUserText,
                    onCamera = {
                        if (cameraPermission.status.isGranted) {
                            val uri = createImageUri(context)
                            pendingPhotoUri = uri
                            takePicture.launch(uri)
                        } else {
                            cameraPermission.launchPermissionRequest()
                        }
                    },
                    onGallery = {
                        pickImage.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                    },
                    onVoiceToggle = {
                        when {
                            state.status == Status.LISTENING -> speechHelper.stop()
                            micPermission.status.isGranted -> speechHelper.start()
                            else -> micPermission.launchPermissionRequest()
                        }
                    },
                    isListening = state.status == Status.LISTENING,
                    onSoundRecord = {
                        if (micPermission.status.isGranted) {
                            viewModel.recordAnimalSound()
                        } else {
                            micPermission.launchPermissionRequest()
                        }
                    },
                    isRecording = state.status == Status.RECORDING
                )
                AnimIABottomBar(onCenterClick = viewModel::resetConversation)
            }
        }
    ) { padding ->
        if (state.hasConversation) {
            ConversationContent(
                state = state,
                padding = padding,
                onToggleDetails = viewModel::toggleLastAnswerDetails
            )
        } else {
            ConsultationHome(padding = padding, status = state.status)
        }
    }
}

/** Crée une URI FileProvider dans le cache où la caméra écrira la photo pleine résolution. */
private fun createImageUri(context: Context): Uri {
    val file = File.createTempFile("capture_", ".jpg", context.cacheDir)
    return FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
}
