/*
 * Decompiled with CFR 0.152.
 */
package yourmod.modules.render;

import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class Tracers
extends Module {
    private static boolean moduleEnabled = false;
    public static boolean showPlayers = true;
    public static boolean showMobs = true;

    public Tracers() {
        super("Tracers", "Draw lines to entities", ModuleCategory.RENDER);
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

    public static boolean isShowPlayers() {
        return showPlayers;
    }

    public static void setShowPlayers(boolean show) {
        showPlayers = show;
    }

    public static boolean isShowMobs() {
        return showMobs;
    }

    public static void setShowMobs(boolean show) {
        showMobs = show;
    }
}

