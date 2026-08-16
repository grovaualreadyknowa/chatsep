package com.grove.chatsep.config

import com.grove.chatsep.ChatSepClient
import com.grove.chatsep.chat.ChatTabs
import com.grove.chatsep.chat.CrownColor
import net.minecraft.client.Minecraft
import net.fabricmc.loader.api.FabricLoader

object ChatSepConfigManager {
    private val store by lazy {
        ChatSepConfigStore(FabricLoader.getInstance().configDir.resolve("chatsep.json"))
    }

    var config: ChatSepConfig = ChatSepConfig()
        private set

    fun load() {
        config = store.load()
    }

    fun updateTabVisibility(value: TabVisibility) {
        config.tabVisibility = value
        save()
    }

    fun updateColoredTabLabels(colored: Boolean) {
        config.coloredTabLabels = colored
        save()
    }

    fun isCrownMuted(color: CrownColor): Boolean = color in config.mutedCrownColors

    fun updateCrownMuted(color: CrownColor, muted: Boolean) {
        if (muted) {
            config.mutedCrownColors.add(color)
        } else {
            config.mutedCrownColors.remove(color)
        }

        ChatTabs.refresh(Minecraft.getInstance().gui.chat)
        save()
    }

    fun updateInfoMessagesMuted(muted: Boolean) {
        config.muteInfoMessages = muted
        ChatTabs.refresh(Minecraft.getInstance().gui.chat)
        save()
    }

    private fun save() {
        runCatching { store.save(config) }
            .onFailure { error -> ChatSepClient.LOGGER.warn("Could not save Chat Separator config", error) }
    }
}
