package com.animia.mvp.ui.consultation.components

import com.animia.mvp.ui.components.mascot.MascotMood
import androidx.compose.foundation.border
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.animia.mvp.ui.consultation.ChatMessage
import com.animia.mvp.ui.consultation.ChatRole
import com.animia.mvp.ui.theme.AnimIATheme
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

/** Bulle du fil (Figma « ChatBox ») : utilisateur à droite en vert, AnimIA à gauche avec avatar et nom. */
@Composable
fun MessageBubble(message: ChatMessage, modifier: Modifier = Modifier, showTime: Boolean = true) {
    if (message.role == ChatRole.USER) UserBubble(message, modifier, showTime) else AssistantBubble(message, modifier)
}

/**
 * Messages dont l'heure s'affiche : le premier, puis ceux dont la minute change (spec US-43).
 * L'heure sous chaque message chargeait le fil pour rien.
 */
internal fun messagesWithTime(messages: List<ChatMessage>): Set<Long> {
    var previous: String? = null
    return buildSet {
        messages.forEach { message ->
            val minute = formatTime(message.sentAt)
            if (minute != previous) add(message.id)
            previous = minute
        }
    }
}

@Composable
private fun UserBubble(message: ChatMessage, modifier: Modifier, showTime: Boolean) {
    val colors = AnimIATheme.colors
    Column(modifier.fillMaxWidth(), horizontalAlignment = Alignment.End) {
        message.imageUri?.let { uri ->
            AsyncImage(
                model = uri,
                contentDescription = "Photo envoyée",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .widthIn(max = 220.dp)
                    .heightIn(max = 260.dp)
                    .clip(RoundedCornerShape(16.dp))
            )
            if (message.content.isNotBlank()) Spacer(Modifier.height(6.dp))
        }
        // Résultat de l'identification : une étiquette, pas une phrase prêtée à l'utilisateur (spec US-42).
        if (message.caption != null) {
            Text(
                text = message.caption,
                color = colors.text,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier
                    .widthIn(max = 280.dp)
                    .border(1.dp, colors.lineStrong, RoundedCornerShape(50))
                    .padding(horizontal = 14.dp, vertical = 8.dp)
            )
            if (showTime) SentTime(message.sentAt)
            return@Column
        }
        if (message.content.isNotBlank()) Text(
            text = lightMarkdown(message.content),
            color = colors.onPrimary,
            fontSize = 14.sp,
            modifier = Modifier
                .widthIn(max = 280.dp)
                .clip(RoundedCornerShape(16.dp, 16.dp, 4.dp, 16.dp))
                .background(colors.primary)
                .padding(horizontal = 14.dp, vertical = 10.dp)
        )
        if (showTime) SentTime(message.sentAt)
    }
}

@Composable
private fun AssistantBubble(message: ChatMessage, modifier: Modifier) {
    // Même identité que la réponse : la chenille (spec US-41).
    ChenilleSays(
        message.content,
        modifier,
        label = if (message.isInfo) "La chenille" else "La chenille répond",
        mood = if (message.isInfo) MascotMood.DESOLEE else MascotMood.PARLE
    )
}

@Composable
internal fun SentTime(sentAt: Long) {
    Text(
        text = formatTime(sentAt),
        color = AnimIATheme.colors.textMuted,
        fontSize = 11.sp,
        modifier = Modifier.padding(top = 4.dp, start = 4.dp, end = 4.dp)
    )
}

private fun formatTime(sentAt: Long): String =
    TIME_FORMAT.format(Instant.ofEpochMilli(sentAt).atZone(ZoneId.systemDefault()))

private val TIME_FORMAT: DateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm")
