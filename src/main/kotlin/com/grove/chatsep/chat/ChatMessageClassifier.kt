package com.grove.chatsep.chat

import net.minecraft.client.multiplayer.chat.GuiMessage
import net.minecraft.network.chat.Component

object ChatMessageClassifier {
    private val privateMessagePrefix = Regex(
        pattern = """^\[[^\]\r\n]*\bPM\s+(?:From|To)\b[^\]\r\n]*]""",
        option = RegexOption.IGNORE_CASE
    )
    private val tradePrefix = Regex(
        pattern = """^\[Trade]""",
        option = RegexOption.IGNORE_CASE
    )
    private val partyPrefix = Regex(
        pattern = """^\[Party]""",
        option = RegexOption.IGNORE_CASE
    )
    private val plobbyPrefix = Regex(
        pattern = """^\[Plobby]""",
        option = RegexOption.IGNORE_CASE
    )
    private val technicalPlayerHeadPrefix = Regex(
        pattern = """^\[MCCTabPlayer#\d+\s+head]\s*""",
        option = RegexOption.IGNORE_CASE
    )
    private val roomPrefix = Regex("""^\[[A-Za-z][A-Za-z0-9_-]{1,15}]""")

    fun classify(message: GuiMessage): ChatTab? = classify(message.content())

    internal fun classify(component: Component): ChatTab? {
        val plainText = component.string.trimStart()
        val playerText = technicalPlayerHeadPrefix.replaceFirst(plainText, "")

        return when {
            privateMessagePrefix.containsMatchIn(plainText) -> ChatTab.PM
            tradePrefix.containsMatchIn(plainText) -> ChatTab.TRADE
            partyPrefix.containsMatchIn(plainText) -> ChatTab.PARTY
            plobbyPrefix.containsMatchIn(plainText) -> ChatTab.PLOBBY
            isRoomMessage(plainText) -> ChatTab.ROOMS
            looksLikeMcciPlayerMessage(playerText) && hasWhiteBody(component) -> ChatTab.LOCAL
            else -> null
        }
    }

    private fun isRoomMessage(plainText: String): Boolean {
        val prefix = roomPrefix.find(plainText) ?: return false
        return looksLikePlayerMessage(plainText.substring(prefix.range.last + 1).trimStart())
    }

    private fun looksLikePlayerMessage(text: String): Boolean = text.indexOf(": ") > 0

    private fun looksLikeMcciPlayerMessage(text: String): Boolean =
        looksLikePlayerMessage(text) && text.firstOrNull()?.isPrivateUseCharacter() == true

    private fun Char.isPrivateUseCharacter(): Boolean = code in 0xE000..0xF8FF

    internal fun hasWhiteBody(component: Component): Boolean {
        val finalRun = component.toFlatList().lastOrNull { run ->
            run.string.any { character -> !character.isWhitespace() }
        } ?: return false

        val color = finalRun.style.color?.value
        return color == null || color == 0xFFFFFF
    }
}
