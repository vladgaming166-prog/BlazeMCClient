package com.blazemc.client.mods.impl;

import com.blazemc.client.mods.ModCategory;
import com.blazemc.client.mods.ModModule;

public final class WeatherToggleMod extends ModModule {
    public WeatherToggleMod() {
        super("weather_toggle", "Weather Toggle", "Toggle rain/snow client-side", ModCategory.VISUAL, false);
    }

}
