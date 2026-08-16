package com.grove.chatsep.chat

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class ChatTabsPolicyTest {
    @Test
    fun `shared session history limit is one thousand`() {
        assertEquals(1_000, ChatTabs.HISTORY_LIMIT)
    }
}
