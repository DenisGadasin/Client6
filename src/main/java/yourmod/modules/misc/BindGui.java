/*
 * Decompiled with CFR 0.152.
 */
package yourmod.modules.misc;

import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class BindGui
extends Module {
    private static boolean moduleEnabled = false;
    private static int windowX = 200;
    private static int windowY = 100;
    private static boolean dragging = false;

    public BindGui() {
        super("BindGui", "Shows active keybinds", ModuleCategory.MISC);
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

    public static boolean isDragging() {
        return dragging;
    }

    public static void setDragging(boolean d) {
        dragging = d;
    }
}

