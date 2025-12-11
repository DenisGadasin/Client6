/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1268
 *  net.minecraft.class_1536
 *  net.minecraft.class_1657
 *  net.minecraft.class_1802
 */
package yourmod.modules.misc;

import net.minecraft.class_1268;
import net.minecraft.class_1536;
import net.minecraft.class_1657;
import net.minecraft.class_1802;
import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class AutoFish
extends Module {
    private boolean waitingForBite = false;

    public AutoFish() {
        super("AutoFish", "Automatically catches fish", ModuleCategory.MISC);
    }

    @Override
    public void onEnable() {
        this.waitingForBite = false;
    }

    @Override
    public void onDisable() {
    }

    @Override
    public void onTick() {
        if (this.mc.field_1724 == null || this.mc.field_1761 == null) {
            return;
        }
        if (this.mc.field_1724.method_6047().method_7909() != class_1802.field_8378) {
            return;
        }
        class_1536 fishingBobber = this.mc.field_1724.field_7513;
        if (fishingBobber != null && fishingBobber.method_26088()) {
            if (fishingBobber.method_18798().field_1351 < -0.05) {
                this.mc.field_1761.method_2919((class_1657)this.mc.field_1724, class_1268.field_5808);
                this.waitingForBite = false;
            } else {
                this.waitingForBite = true;
            }
        } else if (!this.waitingForBite) {
            this.mc.field_1761.method_2919((class_1657)this.mc.field_1724, class_1268.field_5808);
            this.waitingForBite = true;
        }
    }
}

