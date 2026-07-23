package com.blazemc.client.mixin;

import com.blazemc.client.gui.screen.BlazeMainMenuScreen;
import net.minecraft.client.gui.screens.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public class TitleScreenMixin {
    @Inject(method = "init", at = @At("HEAD"), cancellable = true)
    private void blazemc$redirectInit(CallbackInfo ci) {
        TitleScreen self = (TitleScreen) (Object) this;
        if (!(self instanceof BlazeMainMenuScreen)) {
            net.minecraft.client.Minecraft.getInstance().setScreen(new BlazeMainMenuScreen());
            ci.cancel();
        }
    }
}
