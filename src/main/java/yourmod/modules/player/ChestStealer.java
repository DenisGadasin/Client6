/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1657
 *  net.minecraft.class_1707
 *  net.minecraft.class_1713
 *  net.minecraft.class_437
 *  net.minecraft.class_476
 */
package yourmod.modules.player;

import net.minecraft.class_1657;
import net.minecraft.class_1707;
import net.minecraft.class_1713;
import net.minecraft.class_437;
import net.minecraft.class_476;
import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class ChestStealer
extends Module {
    private static int delay = 2;
    private int tickCounter = 0;

    public ChestStealer() {
        super("ChestStealer", "Steals items from chests", ModuleCategory.PLAYER);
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
        if (this.mc.field_1724 == null || this.mc.field_1761 == null) {
            return;
        }
        class_437 class_4372 = this.mc.field_1755;
        if (!(class_4372 instanceof class_476)) {
            return;
        }
        class_476 containerScreen = (class_476)class_4372;
        if (this.tickCounter++ < delay) {
            return;
        }
        this.tickCounter = 0;
        class_1707 handler = (class_1707)containerScreen.method_17577();
        int containerSize = handler.method_17388() * 9;
        for (int i = 0; i < containerSize; ++i) {
            if (handler.method_7611(i).method_7677().method_7960()) continue;
            this.mc.field_1761.method_2906(handler.field_7763, i, 0, class_1713.field_7794, (class_1657)this.mc.field_1724);
            return;
        }
    }

    public static int getDelay() {
        return delay;
    }

    public static void setDelay(int d) {
        delay = d;
    }
}

