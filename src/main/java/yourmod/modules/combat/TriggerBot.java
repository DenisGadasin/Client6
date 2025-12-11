/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1268
 *  net.minecraft.class_1297
 *  net.minecraft.class_1309
 *  net.minecraft.class_1657
 *  net.minecraft.class_239
 *  net.minecraft.class_3966
 */
package yourmod.modules.combat;

import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_239;
import net.minecraft.class_3966;
import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;
import yourmod.utils.FriendManager;

public class TriggerBot
extends Module {
    public TriggerBot() {
        super("TriggerBot", "Attacks entity you're looking at", ModuleCategory.COMBAT);
    }

    @Override
    public void onEnable() {
    }

    @Override
    public void onDisable() {
    }

    @Override
    public void onTick() {
        class_1309 living;
        class_3966 ehr;
        class_1297 target;
        class_239 class_2392;
        if (this.mc.field_1724 == null || this.mc.field_1687 == null || this.mc.field_1761 == null) {
            return;
        }
        if (this.mc.field_1724.method_7261(0.5f) < 1.0f) {
            return;
        }
        if (this.mc.field_1765 != null && (class_2392 = this.mc.field_1765) instanceof class_3966 && (target = (ehr = (class_3966)class_2392).method_17782()) instanceof class_1309 && (living = (class_1309)target).method_5805()) {
            class_1657 player;
            if (living instanceof class_1657 && FriendManager.isFriend((player = (class_1657)living).method_5477().getString())) {
                return;
            }
            this.mc.field_1761.method_2918((class_1657)this.mc.field_1724, target);
            this.mc.field_1724.method_6104(class_1268.field_5808);
        }
    }
}

