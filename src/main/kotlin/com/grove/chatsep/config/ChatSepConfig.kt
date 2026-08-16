package com.grove.chatsep.config

import com.grove.chatsep.chat.CrownColor

data class ChatSepConfig(
    var tabVisibility: TabVisibility = TabVisibility.OPEN_CHAT_ONLY,
    var mutedCrownColors: MutableSet<CrownColor> = mutableSetOf(),
    var muteInfoMessages: Boolean = false,
    var coloredTabLabels: Boolean = false
)

enum class TabVisibility {
    OPEN_CHAT_ONLY,
    ALWAYS_VISIBLE
}
