/*
 * Decompiled with CFR 0.152.
 */
package yourmod.modules.render;

import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class CustomSky
extends Module {
    private static boolean moduleEnabled = false;
    private static SkyMode currentMode = SkyMode.DAY;

    public CustomSky() {
        super("CustomSky", "Changes sky appearance", ModuleCategory.RENDER);
    }

    @Override
    public void onEnable() {
        moduleEnabled = true;
    }

    @Override
    public void onDisable() {
        moduleEnabled = false;
    }

    @Override
    public void onTick() {
    }

    public static boolean isModuleEnabled() {
        return moduleEnabled;
    }

    public static SkyMode getMode() {
        return currentMode;
    }

    public static void setMode(SkyMode mode) {
        currentMode = mode;
    }

    public static void nextMode() {
        SkyMode[] modes = SkyMode.values();
        int nextIndex = (currentMode.ordinal() + 1) % modes.length;
        currentMode = modes[nextIndex];
    }

    public static enum SkyMode {
        EVENING("Evening", -38091),
        ANIME("Anime", -18491),
        NIGHT("Night", -16119250),
        DAY("Day", -7876885),
        GALAXY("Galaxy", -15073229);

        private final String name;
        private final int color;

        private SkyMode(String name, int color) {
            this.name = name;
            this.color = color;
        }

        public String getName() {
            return this.name;
        }

        public int getColor() {
            return this.color;
        }
    }
}

