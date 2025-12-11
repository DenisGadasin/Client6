/*
 * Decompiled with CFR 0.152.
 */
package yourmod.modules.player;

import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class EffectStatus
extends Module {
    private static boolean moduleEnabled = false;
    private static int windowX = 10;
    private static int windowY = 100;

    public EffectStatus() {
        super("EffectStatus", "Shows active effects", ModuleCategory.PLAYER);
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

    public static int getWindowX() {
        return windowX;
    }

    public static int getWindowY() {
        return windowY;
    }

    public static void setWindowX(int x) {
        windowX = x;
    }

    public static void setWindowY(int y) {
        windowY = y;
    }
}

