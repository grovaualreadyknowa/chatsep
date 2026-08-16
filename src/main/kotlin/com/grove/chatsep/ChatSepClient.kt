package com.grove.chatsep

import com.grove.chatsep.config.ChatSepConfigManager
import net.fabricmc.api.ClientModInitializer
import org.slf4j.LoggerFactory

class ChatSepClient : ClientModInitializer {
    override fun onInitializeClient() {
        ChatSepConfigManager.load()
        LOGGER.info("Chat Separator initialized")
    }

    companion object {
        const val MOD_ID = "chatsep"
        val LOGGER = LoggerFactory.getLogger(MOD_ID)
    }
}
