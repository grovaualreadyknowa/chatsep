package com.grove.chatsep.chat

import net.minecraft.ChatFormatting
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.Style
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class CrownMessageClassifierTest {
    @Test
    fun `detects a styled MCCI crown glyph before a player name`() {
        val message = playerChat(ChatFormatting.RED)

        assertEquals(CrownColor.LEVEL_60_69, CrownMessageClassifier.crownColor(message))
        assertTrue(CrownMuteFilter.isMuted(message, setOf(CrownColor.LEVEL_60_69)))
        assertFalse(CrownMuteFilter.isMuted(message, setOf(CrownColor.LEVEL_70_79)))
    }

    @Test
    fun `uses the crown glyph rather than its text style`() {
        val message = playerChat(0xFF0000, "\uE069")

        assertEquals(CrownColor.LEVEL_0_9, CrownMessageClassifier.crownColor(message))
    }

    @Test
    fun `does not treat a MCCI server notice as player chat`() {
        val notice = Component.literal("[MCCTabPlayer#08 head]")
            .append(Component.literal("\uE2EE").withStyle(ChatFormatting.GRAY))
            .append(Component.literal("\uE254").withStyle(ChatFormatting.RED))
            .append(Component.literal("Player has entered the lobby."))

        assertNull(CrownMessageClassifier.crownColor(notice))
    }

    @Test
    fun `does not infer a crown from ordinary colored chat text`() {
        val message = Component.literal("player: this text is red").withStyle(ChatFormatting.RED)

        assertNull(CrownMessageClassifier.crownColor(message))
    }

    @Test
    fun `combines crown mute with every chat tab`() {
        val message = Component.literal("[Trade] ").append(playerChat(ChatFormatting.AQUA.color!!, "\uE081"))

        ChatTab.entries.forEach { tab ->
            assertFalse(ChatTabs.shouldDisplay(tab, message, setOf(CrownColor.LEVEL_70_79)))
        }
        assertTrue(ChatTabs.shouldDisplay(ChatTab.ALL, message, emptySet()))
    }

    @Test
    fun `maps every current MCCI crown glyph to its level band`() {
        val crowns = mapOf(
            '\uE069' to CrownColor.LEVEL_0_9,
            '\uE06C' to CrownColor.LEVEL_10_19,
            '\uE072' to CrownColor.LEVEL_20_29,
            '\uE075' to CrownColor.LEVEL_30_39,
            '\uE078' to CrownColor.LEVEL_40_49,
            '\uE07B' to CrownColor.LEVEL_50_59,
            '\uE07E' to CrownColor.LEVEL_60_69,
            '\uE081' to CrownColor.LEVEL_70_79,
            '\uE084' to CrownColor.LEVEL_80_89,
            '\uE087' to CrownColor.LEVEL_90_99,
            '\uE06D' to CrownColor.LEVEL_100_PLUS
        )

        crowns.forEach { (glyph, level) ->
            assertEquals(level, CrownMessageClassifier.crownColor(playerChat(0xFFFFFF, glyph.toString())))
        }
    }

    @Test
    fun `mutes exact low-level messages captured from live MCCI chat`() {
        val levelZero = Component.literal(
            "[MCCTabPlayer#09 head]\uE2EE\uE24D\uE069\uE002co5ine\uE2E6: why am I being beat up"
        )
        val levelTen = Component.literal(
            "[MCCTabPlayer#32 head]\uE2E1\uE28F\uE06C\uE002Kaithegoodguy: idk lol"
        )
        val muted = setOf(CrownColor.LEVEL_0_9, CrownColor.LEVEL_10_19)

        assertEquals(CrownColor.LEVEL_0_9, CrownMessageClassifier.crownColor(levelZero))
        assertEquals(CrownColor.LEVEL_10_19, CrownMessageClassifier.crownColor(levelTen))
        assertTrue(CrownMuteFilter.isMuted(levelZero, muted))
        assertTrue(CrownMuteFilter.isMuted(levelTen, muted))
    }

    private fun playerChat(styleColor: ChatFormatting): Component =
        playerChat(styleColor.color!!)

    private fun playerChat(rgb: Int, crown: String = "\uE07E"): Component =
        Component.literal("[MCCTabPlayer#07 head]")
            .append(Component.literal("\uE2EE").withStyle(Style.EMPTY.withColor(0x555555)))
            .append(Component.literal("\uE254").withStyle(Style.EMPTY.withColor(rgb)))
            .append(Component.literal("${crown}\uE002player\uE2E8: hello").withStyle(Style.EMPTY.withColor(0xFFFFFF)))
}
