/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1268
 *  net.minecraft.class_1297
 *  net.minecraft.class_1657
 *  net.minecraft.class_1802
 */
package yourmod.modules.combat;

import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1802;
import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class AutoPearl
extends Module {
    public AutoPearl() {
        super("AutoPearl", "Automatically throws pearls", ModuleCategory.COMBAT);
    }

    @Override
    public void onEnable() {
    }

    @Override
    public void onDisable() {
    }

    @Override
    public void onTick() {
        if (this.mc.field_1724 == null || this.mc.field_1761 == null) {
            return;
        }
        if (this.mc.field_1724.method_6047().method_7909() == class_1802.field_8634 || this.mc.field_1724.method_6079().method_7909() == class_1802.field_8634) {
            for (class_1297 entity : this.mc.field_1687.method_18112()) {
                class_1657 player;
                if (!(entity instanceof class_1657) || (player = (class_1657)entity) == this.mc.field_1724 || !(this.mc.field_1724.method_5739((class_1297)player) < 3.0f)) continue;
                class_1268 hand = this.mc.field_1724.method_6047().method_7909() == class_1802.field_8634 ? class_1268.field_5808 : class_1268.field_5810;
                this.mc.field_1761.method_2919((class_1657)this.mc.field_1724, hand);
                break;
            }
        }
    }
}

