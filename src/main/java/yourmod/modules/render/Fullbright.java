/*
 * Decompiled with CFR 0.152.
 */
package yourmod.modules.render;

import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class Fullbright
extends Module {
    private static boolean moduleEnabled = false;

    public Fullbright() {
        super("Fullbright", "See in the dark", ModuleCategory.RENDER);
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
}

