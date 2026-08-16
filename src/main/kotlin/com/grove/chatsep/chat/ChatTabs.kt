package com.grove.chatsep.chat

import com.grove.chatsep.config.ChatSepConfigManager
import net.minecraft.client.gui.components.ChatComponent
import net.minecraft.client.multiplayer.chat.GuiMessage
import net.minecraft.network.chat.Component
import java.util.function.Predicate

object ChatTabs {
    const val HISTORY_LIMIT = 1_000

    var selected: ChatTab = ChatTab.ALL
        private set

    fun isVisible(message: GuiMessage): Boolean =
        !CrownMuteFilter.isMuted(message, ChatSepConfigManager.config.mutedCrownColors) &&
            !(ChatSepConfigManager.config.muteInfoMessages && InfoMessageFilter.isInfoMessage(message)) &&
            matches(selected, message)

    internal fun matches(tab: ChatTab, message: GuiMessage): Boolean {
        val classifiedTab = ChatMessageClassifier.classify(message)
        ChatTabColors.remember(classifiedTab, message.content())
        return tab == ChatTab.ALL || classifiedTab == tab
    }

    internal fun shouldDisplay(
        tab: ChatTab,
        component: Component,
        mutedCrownColors: Set<CrownColor>,
        muteInfoMessages: Boolean = false
    ): Boolean =
        !CrownMuteFilter.isMuted(component, mutedCrownColors) &&
            !(muteInfoMessages && InfoMessageFilter.isInfoMessage(component)) &&
            (tab == ChatTab.ALL || ChatMessageClassifier.classify(component) == tab)

    fun select(tab: ChatTab, chat: ChatComponent) {
        if (selected == tab) return

        selected = tab
        refresh(chat)
    }

    fun refresh(chat: ChatComponent) {
        chat.setVisibleMessageFilter(Predicate(::isVisible))
        chat.resetChatScroll()
    }

    fun resetSelection() {
        selected = ChatTab.ALL
    }
}
