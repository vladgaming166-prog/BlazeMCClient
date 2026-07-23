package com.blazemc.client.mods;

import com.blazemc.client.config.BlazeConfig;

public abstract class ModModule {
    private final String id;
    private final String name;
    private final String description;
    private final ModCategory category;
    private boolean enabled;

    protected ModModule(String id, String name, String description, ModCategory category, boolean defaultEnabled) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.category = category;
        this.enabled = BlazeConfig.getBoolean("mod." + id + ".enabled", defaultEnabled);
    }

    public void onEnable() {
    }

    public void onDisable() {
    }

    public void tick() {
    }

    public void toggle() {
        setEnabled(!enabled);
    }

    public void setEnabled(boolean enabled) {
        if (this.enabled == enabled) return;
        this.enabled = enabled;
        BlazeConfig.set("mod." + id + ".enabled", enabled);
        if (enabled) onEnable();
        else onDisable();
    }

    public boolean isEnabled() {
        return enabled;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public ModCategory getCategory() {
        return category;
    }
}
