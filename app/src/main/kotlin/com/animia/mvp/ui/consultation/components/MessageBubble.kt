package com.animia.mvp.ui.consultation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.animia.mvp.R
import com.animia.mvp.ui.consultation.ChatMessage
import com.animia.mvp.ui.consultation.ChatRole
import com.animia.mvp.ui.theme.AnimIATheme
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

/** Bulle du fil (Figma « ChatBox ») : utilisateur à droite en vert, AnimIA à gauche avec avatar et nom. */
@Composable
fun MessageBubble(message: ChatMessage, modifier: Modifier = Modifier) {
    if (message.role == ChatRole.USER) UserBubble(message, modifier) else AssistantBubble(message, modifier)
}

@Composable
private fun UserBubble(message: ChatMessage, modifier: Modifier) {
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
        SentTime(message.sentAt)
    }
}

@Composable
private fun AssistantBubble(message: ChatMessage, modifier: Modifier) {
    val colors = AnimIATheme.colors
    Row(modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Image(
            painter = painterResource(R.drawable.mascot),
            contentDescription = null,
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(colors.pale)
                .padding(4.dp)
        )
        Column(horizontalAlignment = Alignment.Start) {
            Text("AnimIA", color = colors.text, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
            Spacer(Modifier.height(4.dp))
            Text(
                text = lightMarkdown(message.content),
                color = colors.text,
                fontSize = 14.sp,
                lineHeight = 20.sp,
                modifier = Modifier
                    .widthIn(max = 280.dp)
                    .clip(RoundedCornerShape(4.dp, 16.dp, 16.dp, 16.dp))
                    .background(colors.neutral)
                    .padding(horizontal = 14.dp, vertical = 10.dp)
            )
            SentTime(message.sentAt)
        }
    }
}

@Composable
internal fun SentTime(sentAt: Long) {
    Text(
        text = TIME_FORMAT.format(Instant.ofEpochMilli(sentAt).atZone(ZoneId.systemDefault())),
        color = AnimIATheme.colors.textMuted,
        fontSize = 11.sp,
        modifier = Modifier.padding(top = 4.dp, start = 4.dp, end = 4.dp)
    )
}

private val TIME_FORMAT: DateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm")
