package com.blazemc.client.mods.impl;

import com.blazemc.client.mods.ModManager;

final class ModManagerHelper {
    private ModManagerHelper() {
    }

    static boolean isEnabled(String id) {
        return ModManager.get(id).map(m -> m.isEnabled()).orElse(false);
    }
}
