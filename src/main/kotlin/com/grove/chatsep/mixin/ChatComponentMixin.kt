package com.grove.chatsep.mixin

import com.grove.chatsep.chat.ChatTabs
import com.grove.chatsep.ui.ChatTabBar
import com.llamalad7.mixinextras.injector.ModifyExpressionValue
import com.llamalad7.mixinextras.injector.WrapWithCondition
import net.minecraft.client.gui.Font
import net.minecraft.client.gui.GuiGraphicsExtractor
import net.minecraft.client.gui.components.ChatComponent
import net.minecraft.client.multiplayer.chat.GuiMessage
import org.spongepowered.asm.mixin.Mixin
import org.spongepowered.asm.mixin.injection.At
import org.spongepowered.asm.mixin.injection.Constant
import org.spongepowered.asm.mixin.injection.ModifyConstant
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo

@Mixin(ChatComponent::class)
abstract class ChatComponentMixin {
    @ModifyExpressionValue(
        method = ["addMessage"],
        at = [At(
            value = "INVOKE",
            target = "Ljava/util/function/Predicate;test(Ljava/lang/Object;)Z"
        )]
    )
    private fun chatsepStoreEveryMessage(original: Boolean): Boolean = true

    @WrapWithCondition(
        method = ["addMessage"],
        at = [At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/gui/components/ChatComponent;addMessageToDisplayQueue(Lnet/minecraft/client/multiplayer/chat/GuiMessage;)V"
        )]
    )
    private fun chatsepDisplaySelectedMessage(
        chat: ChatComponent,
        message: GuiMessage
    ): Boolean = ChatTabs.isVisible(message)

    @ModifyConstant(
        method = ["addMessageToDisplayQueue", "addMessageToQueue"],
        constant = [Constant(intValue = 100)]
    )
    private fun chatsepKeepMoreMessages(original: Int): Int = ChatTabs.HISTORY_LIMIT

    @org.spongepowered.asm.mixin.injection.Inject(
        method = ["extractRenderState(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/gui/Font;IIILnet/minecraft/client/gui/components/ChatComponent\$DisplayMode;Z)V"],
        at = [At("RETURN")]
    )
    private fun chatsepRenderTabs(
        graphics: GuiGraphicsExtractor,
        font: Font,
        ticks: Int,
        mouseX: Int,
        mouseY: Int,
        displayMode: ChatComponent.DisplayMode,
        changeCursorOnInsertions: Boolean,
        callbackInfo: CallbackInfo
    ) {
        ChatTabBar.render(graphics, mouseX, mouseY, displayMode)
    }
}
