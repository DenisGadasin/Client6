/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2596
 *  net.minecraft.class_2828$class_5911
 */
package yourmod.modules.movement;

import net.minecraft.class_2596;
import net.minecraft.class_2828;
import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class NoFall
extends Module {
    public NoFall() {
        super("NoFall", "Prevents fall damage", ModuleCategory.MOVEMENT);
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
        if (this.mc.field_1724.field_6017 > 2.0f) {
            this.mc.field_1724.field_3944.method_2883((class_2596)new class_2828.class_5911(true));
        }
    }
}

