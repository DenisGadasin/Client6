/*
 * Decompiled with CFR 0.152.
 */
package yourmod.modules.movement;

import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class Fly
extends Module {
    private static float speed = 1.0f;

    public Fly() {
        super("Fly", "Allows you to fly", ModuleCategory.MOVEMENT);
    }

    @Override
    public void onEnable() {
    }

    @Override
    public void onDisable() {
        if (this.mc.field_1724 != null) {
            this.mc.field_1724.method_31549().field_7479 = false;
        }
    }

    @Override
    public void onTick() {
        if (this.mc.field_1724 == null) {
            return;
        }
        this.mc.field_1724.method_31549().field_7479 = true;
        this.mc.field_1724.method_31549().method_7248(speed * 0.05f);
    }

    public static float getSpeed() {
        return speed;
    }

    public static void setSpeed(float s) {
        speed = s;
    }
}

