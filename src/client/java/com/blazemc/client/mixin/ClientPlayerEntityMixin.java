package com.blazemc.client.mixin;

import com.blazemc.client.mods.impl.ToggleSprintMod;
import com.blazemc.client.mods.impl.ToggleSneakMod;
import com.blazemc.client.mods.impl.FreeLookMod;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LocalPlayer.class)
public class ClientPlayerEntityMixin {
    @Inject(method = "tick", at = @At("TAIL"))
    private void blazemc$tick(CallbackInfo ci) {
        LocalPlayer player = (LocalPlayer) (Object) this;
        if (ToggleSprintMod.shouldSprintToggle() && player.input.keyPresses.sprint()) {
            player.setSprinting(true);
        }
        if (ToggleSneakMod.isToggled()) {
            player.setShiftKeyDown(true);
        }
        FreeLookMod.tick(player);
    }
}
