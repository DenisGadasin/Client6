/*
 * Decompiled with CFR 0.152.
 */
package yourmod.modules.render;

import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class CustomCrosshair
extends Module {
    private static boolean moduleEnabled = false;
    private static int thickness = 2;
    private static int size = 8;
    private static int gap = 3;
    private static boolean showCooldownInside = true;

    public CustomCrosshair() {
        super("CustomCrosshair", "Custom crosshair with cooldown", ModuleCategory.RENDER);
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

    public static int getThickness() {
        return thickness;
    }

    public static void setThickness(int t) {
        thickness = t;
    }

    public static int getSize() {
        return size;
    }

    public static void setSize(int s) {
        size = s;
    }

    public static int getGap() {
        return gap;
    }

    public static void setGap(int g) {
        gap = g;
    }

    public static boolean isShowCooldownInside() {
        return showCooldownInside;
    }

    public static void setShowCooldownInside(boolean show) {
        showCooldownInside = show;
    }
}

