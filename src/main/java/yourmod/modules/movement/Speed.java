/*
 * Decompiled with CFR 0.152.
 */
package yourmod.modules.movement;

import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class Speed
extends Module {
    private static float speed = 1.5f;

    public Speed() {
        super("Speed", "Increases movement speed", ModuleCategory.MOVEMENT);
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
        if (this.mc.field_1724.method_24828() && (this.mc.field_1724.field_6250 != 0.0f || this.mc.field_1724.field_6212 != 0.0f)) {
            this.mc.field_1724.method_18800(this.mc.field_1724.method_18798().field_1352 * (double)speed, this.mc.field_1724.method_18798().field_1351, this.mc.field_1724.method_18798().field_1350 * (double)speed);
        }
    }

    public static float getSpeed() {
        return speed;
    }

    public static void setSpeed(float s) {
        speed = Math.max(1.0f, Math.min(5.0f, s));
    }
}

