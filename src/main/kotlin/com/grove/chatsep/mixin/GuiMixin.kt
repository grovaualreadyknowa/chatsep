package com.grove.chatsep.mixin

import com.grove.chatsep.chat.ChatTabs
import net.minecraft.client.gui.Gui
import org.spongepowered.asm.mixin.Mixin
import org.spongepowered.asm.mixin.injection.At
import org.spongepowered.asm.mixin.injection.Inject
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo

@Mixin(Gui::class)
abstract class GuiMixin {
    @Inject(method = ["onDisconnected"], at = [At("HEAD")])
    private fun chatsepResetSelectedTab(callbackInfo: CallbackInfo) {
        ChatTabs.resetSelection()
    }
}
