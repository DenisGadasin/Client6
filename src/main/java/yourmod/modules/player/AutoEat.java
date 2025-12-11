/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1799
 */
package yourmod.modules.player;

import net.minecraft.class_1799;
import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class AutoEat
extends Module {
    private static int minHunger = 14;
    private boolean isEating = false;

    public AutoEat() {
        super("AutoEat", "Automatically eats food", ModuleCategory.PLAYER);
    }

    @Override
    public void onEnable() {
    }

    @Override
    public void onDisable() {
        if (this.isEating && this.mc.field_1690.field_1904.method_1434()) {
            this.mc.field_1690.field_1904.method_23481(false);
        }
        this.isEating = false;
    }

    @Override
    public void onTick() {
        if (this.mc.field_1724 == null || this.mc.field_1761 == null) {
            return;
        }
        int hunger = this.mc.field_1724.method_7344().method_7586();
        if (hunger <= minHunger) {
            class_1799 mainHand = this.mc.field_1724.method_6047();
            if (mainHand.method_19267()) {
                this.mc.field_1690.field_1904.method_23481(true);
                this.isEating = true;
            }
        } else if (this.isEating) {
            this.mc.field_1690.field_1904.method_23481(false);
            this.isEating = false;
        }
    }

    public static int getMinHunger() {
        return minHunger;
    }

    public static void setMinHunger(int h) {
        minHunger = h;
    }
}

