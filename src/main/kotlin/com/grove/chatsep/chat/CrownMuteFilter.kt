package com.grove.chatsep.chat

import net.minecraft.client.multiplayer.chat.GuiMessage
import net.minecraft.network.chat.Component

object CrownMuteFilter {
    fun isMuted(message: GuiMessage, mutedCrownColors: Set<CrownColor>): Boolean =
        isMuted(message.content(), mutedCrownColors)

    internal fun isMuted(component: Component, mutedCrownColors: Set<CrownColor>): Boolean =
        CrownMessageClassifier.crownColor(component) in mutedCrownColors
}
