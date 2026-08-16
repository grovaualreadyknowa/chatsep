package com.grove.chatsep.chat

import net.minecraft.network.chat.Component
import net.minecraft.network.chat.Style
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class ChatTabColorsTest {
    @Test
    fun `uses the party color supplied by the server`() {
        ChatTabColors.remember(
            ChatTab.PARTY,
            Component.literal("[Party] player: hello").withStyle(Style.EMPTY.withColor(0xAAABFE))
        )

        assertEquals(0xAAABFE, ChatTabColors.colorFor(ChatTab.PARTY))
    }

    @Test
    fun `uses the captured color instead of a tab fallback`() {
        ChatTabColors.remember(
            ChatTab.TRADE,
            Component.literal("[Trade] player: selling").withStyle(Style.EMPTY.withColor(0x12AB34))
        )

        assertEquals(0x12AB34, ChatTabColors.colorFor(ChatTab.TRADE))
    }
}
