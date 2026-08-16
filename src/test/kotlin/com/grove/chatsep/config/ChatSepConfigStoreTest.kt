package com.grove.chatsep.config

import com.grove.chatsep.chat.CrownColor
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import java.nio.file.Files
import java.nio.file.Path

class ChatSepConfigStoreTest {
    @TempDir
    lateinit var temporaryDirectory: Path

    @Test
    fun `missing and malformed files use open chat only`() {
        val path = temporaryDirectory.resolve("chatsep.json")
        val store = ChatSepConfigStore(path)

        assertEquals(TabVisibility.OPEN_CHAT_ONLY, store.load().tabVisibility)
        assertTrue(store.load().mutedCrownColors.isEmpty())
        assertTrue(!store.load().muteInfoMessages)

        Files.writeString(path, "{ definitely-not-json")
        assertEquals(TabVisibility.OPEN_CHAT_ONLY, store.load().tabVisibility)
        assertTrue(store.load().mutedCrownColors.isEmpty())
        assertTrue(!store.load().muteInfoMessages)

        Files.writeString(path, "{}")
        assertEquals(TabVisibility.OPEN_CHAT_ONLY, store.load().tabVisibility)
        assertTrue(store.load().mutedCrownColors.isEmpty())
        assertTrue(!store.load().muteInfoMessages)
    }

    @Test
    fun `saved visibility survives reload`() {
        val path = temporaryDirectory.resolve("nested").resolve("chatsep.json")
        val store = ChatSepConfigStore(path)

        store.save(ChatSepConfig(TabVisibility.ALWAYS_VISIBLE, mutableSetOf(CrownColor.LEVEL_60_69, CrownColor.LEVEL_70_79), true, true))

        assertTrue(Files.isRegularFile(path))
        assertEquals(TabVisibility.ALWAYS_VISIBLE, store.load().tabVisibility)
        assertEquals(setOf(CrownColor.LEVEL_60_69, CrownColor.LEVEL_70_79), store.load().mutedCrownColors)
        assertTrue(store.load().muteInfoMessages)
        assertTrue(store.load().coloredTabLabels)
    }

    @Test
    fun `migrates temporary colour settings to crown-level bands`() {
        val path = temporaryDirectory.resolve("chatsep.json")
        Files.writeString(
            path,
            """{"tabVisibility":"ALWAYS_VISIBLE","mutedCrownColors":["RED","YELLOW"]}"""
        )

        val config = ChatSepConfigStore(path).load()

        assertEquals(TabVisibility.ALWAYS_VISIBLE, config.tabVisibility)
        assertEquals(setOf(CrownColor.LEVEL_60_69, CrownColor.LEVEL_50_59), config.mutedCrownColors)
    }
}
