/*
 * Decompiled with CFR 0.152.
 */
package yourmod.modules.combat;

import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class AutoCrit
extends Module {
    public AutoCrit() {
        super("AutoCrit", "Automatically criticals", ModuleCategory.COMBAT);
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
        if (this.mc.field_1724.method_24828() && this.mc.field_1690.field_1886.method_1434()) {
            this.mc.field_1724.method_6043();
        }
    }
}

