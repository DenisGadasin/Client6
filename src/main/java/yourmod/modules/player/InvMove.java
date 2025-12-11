/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_3675
 *  net.minecraft.class_476
 *  net.minecraft.class_490
 */
package yourmod.modules.player;

import net.minecraft.class_3675;
import net.minecraft.class_476;
import net.minecraft.class_490;
import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class InvMove
extends Module {
    public InvMove() {
        super("InvMove", "Move in inventory", ModuleCategory.PLAYER);
    }

    @Override
    public void onEnable() {
    }

    @Override
    public void onDisable() {
    }

    @Override
    public void onTick() {
        if (this.mc.field_1724 == null) {
            return;
        }
        if (this.mc.field_1755 instanceof class_490 || this.mc.field_1755 instanceof class_476) {
            this.mc.field_1690.field_1894.method_23481(class_3675.method_15987((long)this.mc.method_22683().method_4490(), (int)this.mc.field_1690.field_1894.method_1429().method_1444()));
            this.mc.field_1690.field_1881.method_23481(class_3675.method_15987((long)this.mc.method_22683().method_4490(), (int)this.mc.field_1690.field_1881.method_1429().method_1444()));
            this.mc.field_1690.field_1913.method_23481(class_3675.method_15987((long)this.mc.method_22683().method_4490(), (int)this.mc.field_1690.field_1913.method_1429().method_1444()));
            this.mc.field_1690.field_1849.method_23481(class_3675.method_15987((long)this.mc.method_22683().method_4490(), (int)this.mc.field_1690.field_1849.method_1429().method_1444()));
            this.mc.field_1690.field_1903.method_23481(class_3675.method_15987((long)this.mc.method_22683().method_4490(), (int)this.mc.field_1690.field_1903.method_1429().method_1444()));
        }
    }
}

