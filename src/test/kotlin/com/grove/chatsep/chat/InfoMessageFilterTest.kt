package com.grove.chatsep.chat

import net.minecraft.network.chat.Component
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class InfoMessageFilterTest {
    @Test
    fun `recognizes an icon-prefixed MCCI Info notice`() {
        val notice = Component.literal("[MCCTabPlayer#08 head]\uE2EE\uE254Info: Found a bug? Use /bugreport")

        assertTrue(InfoMessageFilter.isInfoMessage(notice))
        assertFalse(ChatTabs.shouldDisplay(ChatTab.ALL, notice, emptySet(), muteInfoMessages = true))
    }

    @Test
    fun `does not mute ordinary player text mentioning Info`() {
        val playerMessage = Component.literal("player: Info: this is useful")

        assertFalse(InfoMessageFilter.isInfoMessage(playerMessage))
        assertTrue(ChatTabs.shouldDisplay(ChatTab.ALL, playerMessage, emptySet(), muteInfoMessages = true))
    }
}
