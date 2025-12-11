/*
 * Decompiled with CFR 0.152.
 */
package yourmod.modules.misc;

import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class AntiAFK
extends Module {
    private int tickCounter = 0;
    private static int interval = 1200;

    public AntiAFK() {
        super("AntiAFK", "Prevents AFK kick", ModuleCategory.MISC);
    }

    @Override
    public void onEnable() {
        this.tickCounter = 0;
    }

    @Override
    public void onDisable() {
    }

    @Override
    public void onTick() {
        if (this.mc.field_1724 == null) {
            return;
        }
        if (++this.tickCounter >= interval) {
            this.tickCounter = 0;
            this.mc.field_1724.method_6043();
        }
    }

    public static int getInterval() {
        return interval;
    }

    public static void setInterval(int i) {
        interval = i;
    }
}

