package com.grove.chatsep.mixin

import com.grove.chatsep.ui.ChatTabBar
import net.minecraft.client.gui.screens.ChatScreen
import net.minecraft.client.input.MouseButtonEvent
import org.spongepowered.asm.mixin.Mixin
import org.spongepowered.asm.mixin.injection.At
import org.spongepowered.asm.mixin.injection.Inject
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable

@Mixin(ChatScreen::class)
abstract class ChatScreenMixin {
    @Inject(method = ["mouseClicked"], at = [At("HEAD")], cancellable = true)
    private fun chatsepHandleTabClick(
        event: MouseButtonEvent,
        doubleClick: Boolean,
        callbackInfo: CallbackInfoReturnable<Boolean>
    ) {
        if (event.button() == 0 && ChatTabBar.handleClick(event.x(), event.y())) {
            callbackInfo.returnValue = true
        }
    }
}
