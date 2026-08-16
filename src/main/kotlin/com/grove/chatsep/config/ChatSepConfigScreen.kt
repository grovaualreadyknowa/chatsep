package com.grove.chatsep.config

import com.grove.chatsep.chat.CrownColor
import net.minecraft.client.gui.GuiGraphicsExtractor
import net.minecraft.client.gui.components.Button
import net.minecraft.client.gui.components.CycleButton
import net.minecraft.client.gui.screens.Screen
import net.minecraft.network.chat.Component

class ChatSepConfigScreen(private val parent: Screen?) : Screen(TITLE) {
    override fun init() {
        val controlWidth = 220
        val left = (width - controlWidth) / 2
        val crownControlWidth = 150
        val crownGap = 10
        val crownLeft = (width - crownControlWidth * 2 - crownGap) / 2
        val crownRows = (CrownColor.crownLevels.size + 1) / 2
        val controlsHeight = 20 + 12 + 20 + 12 + 20 + 12 + crownRows * 24 + 12 + 20
        val controlsTop = (height - controlsHeight) / 2
        val coloredTabsTop = controlsTop + 32
        val infoTop = coloredTabsTop + 32
        val crownTop = infoTop + 32

        addRenderableWidget(
            CycleButton.builder(
                { value: TabVisibility -> value.displayName() },
                ChatSepConfigManager.config.tabVisibility
            )
                .withValues(TabVisibility.entries)
                .create(
                    left,
                    controlsTop,
                    controlWidth,
                    20,
                    Component.translatable("chatsep.config.tab_visibility")
                ) { _, value -> ChatSepConfigManager.updateTabVisibility(value) }
        )

        addRenderableWidget(
            CycleButton.builder(
                { colored: Boolean -> colored.displayName() },
                ChatSepConfigManager.config.coloredTabLabels
            )
                .withValues(listOf(false, true))
                .create(
                    left,
                    coloredTabsTop,
                    controlWidth,
                    20,
                    Component.translatable("chatsep.config.colored_tab_labels")
                ) { _, colored -> ChatSepConfigManager.updateColoredTabLabels(colored) }
        )

        addRenderableWidget(
            CycleButton.builder(
                { muted: Boolean -> muted.displayName() },
                ChatSepConfigManager.config.muteInfoMessages
            )
                .withValues(listOf(false, true))
                .create(
                    left,
                    infoTop,
                    controlWidth,
                    20,
                    Component.translatable("chatsep.config.mute_info_messages")
                ) { _, muted -> ChatSepConfigManager.updateInfoMessagesMuted(muted) }
        )

        CrownColor.crownLevels.forEachIndexed { index, color ->
            val column = index % 2
            val row = index / 2
            addRenderableWidget(
                CycleButton.builder(
                    { muted: Boolean -> muted.displayName() },
                    ChatSepConfigManager.isCrownMuted(color)
                )
                    .withValues(listOf(false, true))
                    .create(
                        crownLeft + column * (crownControlWidth + crownGap),
                        crownTop + row * 24,
                        crownControlWidth,
                        20,
                        Component.translatable("chatsep.config.mute_crown_level", color.displayName())
                    ) { _, muted -> ChatSepConfigManager.updateCrownMuted(color, muted) }
            )
        }

        addRenderableWidget(
            Button.builder(Component.translatable("chatsep.config.done")) { onClose() }
                .bounds(left + 35, crownTop + crownRows * 24 + 12, controlWidth - 70, 20)
                .build()
        )
    }

    override fun extractRenderState(
        graphics: GuiGraphicsExtractor,
        mouseX: Int,
        mouseY: Int,
        partialTick: Float
    ) {
        super.extractRenderState(graphics, mouseX, mouseY, partialTick)
        val crownRows = (CrownColor.crownLevels.size + 1) / 2
        val controlsHeight = 20 + 12 + 20 + 12 + 20 + 12 + crownRows * 24 + 12 + 20
        val controlsTop = (height - controlsHeight) / 2
        graphics.centeredText(font, title, width / 2, controlsTop - 28, 0xFFFFFFFF.toInt())
    }

    override fun onClose() {
        minecraft.setScreen(parent)
    }

    private fun TabVisibility.displayName(): Component = when (this) {
        TabVisibility.OPEN_CHAT_ONLY -> Component.translatable("chatsep.config.tab_visibility.open_chat_only")
        TabVisibility.ALWAYS_VISIBLE -> Component.translatable("chatsep.config.tab_visibility.always_visible")
    }

    private fun Boolean.displayName(): Component = Component.translatable(
        if (this) "chatsep.config.enabled" else "chatsep.config.disabled"
    )

    private fun CrownColor.displayName(): Component =
        Component.translatable(translationKey).withStyle { style -> style.withColor(rgb) }

    companion object {
        private val TITLE = Component.translatable("chatsep.config.title")
    }
}
