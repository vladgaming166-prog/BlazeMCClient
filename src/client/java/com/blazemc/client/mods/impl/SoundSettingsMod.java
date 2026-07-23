package com.blazemc.client.mods.impl;

import com.blazemc.client.mods.ModCategory;
import com.blazemc.client.mods.ModModule;

public final class SoundSettingsMod extends ModModule {
    public SoundSettingsMod() {
        super("sound_settings", "Sound Settings", "Per-category sound controls", ModCategory.UTILITY, true);
    }

}
