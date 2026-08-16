package com.grove.chatsep.chat

import net.minecraft.client.multiplayer.chat.GuiMessage
import net.minecraft.network.chat.Component

/** Recognizes MCCI's icon-prefixed server notices labelled "Info:". */
object InfoMessageFilter {
    private val technicalPlayerHead = Regex(
        pattern = """\[MCCTabPlayer#\d+\s+head]\s*""",
        option = RegexOption.IGNORE_CASE
    )

    fun isInfoMessage(message: GuiMessage): Boolean = isInfoMessage(message.content())

    internal fun isInfoMessage(component: Component): Boolean {
        val message = component.string.trimStart()
        val withoutTechnicalHead = message.replaceFirst(technicalPlayerHead, "")
        val iconLength = withoutTechnicalHead.indexOfFirst { !it.isPrivateUseCharacter() && !it.isWhitespace() }
        if (iconLength <= 0) return false

        return withoutTechnicalHead.substring(iconLength).startsWith("Info:")
    }

    private fun Char.isPrivateUseCharacter(): Boolean = code in 0xE000..0xF8FF
}
