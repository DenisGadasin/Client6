/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_1308
 *  net.minecraft.class_1309
 *  net.minecraft.class_1657
 *  net.minecraft.class_243
 */
package yourmod.modules.combat;

import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class Aimbot
extends Module {
    private static AimTarget aimTarget = AimTarget.HEAD;
    private static EntityTarget entityTarget = EntityTarget.PLAYERS;
    private static float range = 6.0f;
    private static boolean moduleEnabled = false;

    public Aimbot() {
        super("Aimbot", "Automatically aims at targets", ModuleCategory.COMBAT);
    }

    @Override
    public void onEnable() {
        moduleEnabled = true;
    }

    @Override
    public void onDisable() {
        moduleEnabled = false;
    }

    @Override
    public void onTick() {
        if (this.mc.field_1724 == null || this.mc.field_1687 == null) {
            return;
        }
        class_1309 target = this.findTarget();
        if (target == null) {
            return;
        }
        class_243 targetPos = aimTarget == AimTarget.HEAD ? target.method_33571() : target.method_19538().method_1031(0.0, (double)(target.method_17682() / 2.0f), 0.0);
        double deltaX = targetPos.field_1352 - this.mc.field_1724.method_23317();
        double deltaY = targetPos.field_1351 - this.mc.field_1724.method_23320();
        double deltaZ = targetPos.field_1350 - this.mc.field_1724.method_23321();
        double distance = Math.sqrt(deltaX * deltaX + deltaZ * deltaZ);
        float yaw = (float)Math.toDegrees(Math.atan2(deltaZ, deltaX)) - 90.0f;
        float pitch = (float)(-Math.toDegrees(Math.atan2(deltaY, distance)));
        this.mc.field_1724.method_36456(yaw);
        this.mc.field_1724.method_36457(pitch);
    }

    private class_1309 findTarget() {
        class_1309 closest = null;
        double closestDist = range;
        block5: for (class_1297 entity : this.mc.field_1687.method_18112()) {
            double distance;
            class_1309 living;
            if (!(entity instanceof class_1309) || (living = (class_1309)entity) == this.mc.field_1724 || !living.method_5805()) continue;
            boolean isPlayer = living instanceof class_1657;
            boolean isMob = living instanceof class_1308;
            switch (entityTarget) {
                case PLAYERS: {
                    if (isPlayer) break;
                    continue block5;
                }
                case MOBS: {
                    if (isMob) break;
                    continue block5;
                }
                case BOTH: {
                    if (isPlayer || isMob) break;
                    continue block5;
                }
            }
            if (!((distance = (double)this.mc.field_1724.method_5739((class_1297)living)) < closestDist)) continue;
            closest = living;
            closestDist = distance;
        }
        return closest;
    }

    public static boolean isModuleEnabled() {
        return moduleEnabled;
    }

    public static AimTarget getAimTarget() {
        return aimTarget;
    }

    public static void setAimTarget(AimTarget target) {
        aimTarget = target;
    }

    public static EntityTarget getEntityTarget() {
        return entityTarget;
    }

    public static void setEntityTarget(EntityTarget target) {
        entityTarget = target;
    }

    public static float getRange() {
        return range;
    }

    public static void setRange(float r) {
        range = r;
    }

    public static enum AimTarget {
        HEAD,
        BODY;

    }

    public static enum EntityTarget {
        PLAYERS,
        MOBS,
        BOTH;

    }
}

