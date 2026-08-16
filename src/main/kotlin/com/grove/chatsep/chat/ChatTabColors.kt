package com.grove.chatsep.chat

import net.minecraft.network.chat.Component

/** Keeps tab labels aligned with the actual colors sent by the server. */
object ChatTabColors {
    private val observedColors = mutableMapOf<ChatTab, Int>()

    fun colorFor(tab: ChatTab): Int = observedColors[tab] ?: tab.fallbackTextColor

    fun remember(tab: ChatTab?, message: Component) {
        if (tab == null || tab == ChatTab.ALL) return

        val color = message.toFlatList()
            .firstOrNull { run -> run.string.any { character -> !character.isWhitespace() } }
            ?.style
            ?.color
            ?.value
            ?: return

        observedColors[tab] = color
    }
}
