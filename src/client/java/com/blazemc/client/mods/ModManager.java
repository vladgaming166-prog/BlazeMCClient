package com.blazemc.client.mods;

import com.blazemc.client.mods.impl.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public final class ModManager {
    private static final List<ModModule> MODULES = new ArrayList<>();

    private ModManager() {
    }

    public static void initialize() {
        MODULES.clear();
        register(new ToggleSprintMod());
        register(new ToggleSneakMod());
        register(new ZoomMod());
        register(new FreeLookMod());
        register(new ItemPhysicsMod());
        register(new MotionBlurMod());
        register(new FullBrightMod());
        register(new HitColorMod());
        register(new HitParticlesMod());
        register(new DamageTintMod());
        register(new CrosshairEditorMod());
        register(new ChatTweaksMod());
        register(new ScreenshotViewerMod());
        register(new ArmorHudMod());
        register(new InventoryHudMod());
        register(new CompassMod());
        register(new MinimalScoreboardMod());
        register(new WeatherToggleMod());
        register(new SoundSettingsMod());
        register(new MusicControlMod());
        register(new BetterHotbarMod());
        register(new BlockOutlineMod());
        register(new ItemCounterMod());
        register(new AutoGgMod());
        register(new AutoTipMod());
        register(new NameProtectMod());
        register(new FpsOptimizerMod());
        register(new MemoryOptimizerMod());
        register(new SmartVsyncMod());
        register(new DynamicFovMod());
        register(new AnimationsMod());
        register(new CosmeticsMod());
    }

    private static void register(ModModule module) {
        if (module.isEnabled()) module.onEnable();
        MODULES.add(module);
    }

    public static void tick() {
        for (ModModule module : MODULES) {
            if (module.isEnabled()) module.tick();
        }
    }

    public static List<ModModule> getModules() {
        return List.copyOf(MODULES);
    }

    public static Optional<ModModule> get(String id) {
        return MODULES.stream().filter(m -> m.getId().equals(id)).findFirst();
    }

    @SuppressWarnings("unchecked")
    public static <T extends ModModule> Optional<T> get(Class<T> type) {
        return MODULES.stream().filter(type::isInstance).map(m -> (T) m).findFirst();
    }
}
