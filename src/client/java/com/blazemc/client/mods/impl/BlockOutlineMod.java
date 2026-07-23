package com.blazemc.client.mods.impl;

import com.blazemc.client.mods.ModCategory;
import com.blazemc.client.mods.ModModule;

public final class BlockOutlineMod extends ModModule {
    public BlockOutlineMod() {
        super("block_outline", "Block Outline", "Custom block selection outline", ModCategory.VISUAL, true);
    }

    public static void onRender() {
    }
}
