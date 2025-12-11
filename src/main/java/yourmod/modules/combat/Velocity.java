/*
 * Decompiled with CFR 0.152.
 */
package yourmod.modules.combat;

import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class Velocity
extends Module {
    private static float horizontal = 0.0f;
    private static float vertical = 0.0f;

    public Velocity() {
        super("Velocity", "Reduces knockback", ModuleCategory.COMBAT);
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
        if (this.mc.field_1724.field_6235 > 0) {
            this.mc.field_1724.method_18800(this.mc.field_1724.method_18798().field_1352 * (double)horizontal, this.mc.field_1724.method_18798().field_1351 * (double)vertical, this.mc.field_1724.method_18798().field_1350 * (double)horizontal);
        }
    }

    public static float getHorizontal() {
        return horizontal;
    }

    public static void setHorizontal(float h) {
        horizontal = h;
    }

    public static float getVertical() {
        return vertical;
    }

    public static void setVertical(float v) {
        vertical = v;
    }
}

