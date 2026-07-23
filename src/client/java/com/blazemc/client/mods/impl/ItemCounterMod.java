package com.blazemc.client.mods.impl;

import com.blazemc.client.mods.ModCategory;
import com.blazemc.client.mods.ModModule;

public final class ItemCounterMod extends ModModule {
    public ItemCounterMod() {
        super("item_counter", "Item Counter", "Count items in inventory", ModCategory.HUD, true);
    }

}
