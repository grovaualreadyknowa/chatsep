package com.grove.chatsep.chat

enum class ChatTab(val label: String, val narrowLabel: String, val fallbackTextColor: Int = 0xFFFFFF) {
    ALL("All", "A"),
    PARTY("Party", "Y", 0xAAABFE),
    ROOMS("Rooms", "R"),
    PM("PM", "P"),
    LOCAL("Local", "L"),
    TRADE("Trade", "T"),
    PLOBBY("Plobby", "B")
}
