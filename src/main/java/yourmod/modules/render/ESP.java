/*
 * Decompiled with CFR 0.152.
 */
package yourmod.modules.render;

import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class ESP
extends Module {
    public static boolean showPlayers = true;
    public static boolean showMobs = true;
    public static final int COLOR_PASSIVE = -16711936;
    public static final int COLOR_HOSTILE = Short.MIN_VALUE;
    public static final int COLOR_PLAYER = -65536;

    public ESP() {
        super("ESP", "See entities through walls", ModuleCategory.RENDER);
    }

    @Override
    public void onEnable() {
    }

    @Override
    public void onDisable() {
    }

    @Override
    public void onTick() {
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

