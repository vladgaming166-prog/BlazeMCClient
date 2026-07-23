package com.blazemc.client.mixin;

import com.blazemc.client.mods.impl.ChatTweaksMod;
import net.minecraft.client.gui.screens.ChatScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatScreen.class)
public class ChatScreenMixin {
    @Inject(method = "init", at = @At("TAIL"))
    private void blazemc$init(CallbackInfo ci) {
        ChatTweaksMod.onChatOpen();
    }
}
