package com.animia.mvp.ui.consultation.components

import com.animia.mvp.ui.consultation.ChatMessage
import com.animia.mvp.ui.consultation.ChatRole
import org.junit.Assert.assertEquals
import org.junit.Test

/** Spec US-43 « Heure discrète ». */
class MessagesWithTimeTest {

    private fun message(id: Long, sentAt: Long) = ChatMessage(id, ChatRole.USER, "m$id", sentAt = sentAt)

    @Test
    fun `meme minute - heure affichee une seule fois`() {
        val base = 1_767_000_000_000L - 1_767_000_000_000L % 60_000
        val messages = listOf(message(1, base), message(2, base + 20_000), message(3, base + 61_000))
        assertEquals(setOf(1L, 3L), messagesWithTime(messages))
    }

    @Test
    fun `conversation vide - aucune heure`() {
        assertEquals(emptySet<Long>(), messagesWithTime(emptyList()))
    }
}
