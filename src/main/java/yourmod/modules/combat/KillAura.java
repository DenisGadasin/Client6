/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1268
 *  net.minecraft.class_1297
 *  net.minecraft.class_1309
 *  net.minecraft.class_1569
 *  net.minecraft.class_1657
 */
package yourmod.modules.combat;

import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1569;
import net.minecraft.class_1657;
import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;
import yourmod.utils.FriendManager;
import yourmod.utils.RotationManager;

public class KillAura
extends Module {
    private static float range = 4.0f;
    private int tickDelay = 0;
    private static boolean rotateHead = true;
    private static boolean lockCamera = true;

    public KillAura() {
        super("KillAura", "Automatically attacks nearby entities", ModuleCategory.COMBAT);
    }

    @Override
    public void onEnable() {
        this.tickDelay = 0;
    }

    @Override
    public void onDisable() {
        RotationManager.resetRotations();
    }

    @Override
    public void onTick() {
        if (this.mc.field_1724 == null || this.mc.field_1687 == null || this.mc.field_1761 == null) {
            return;
        }
        if (this.tickDelay > 0) {
            --this.tickDelay;
            return;
        }
        if (this.mc.field_1724.method_7261(0.5f) < 1.0f) {
            return;
        }
        class_1309 target = this.findTarget();
        if (target == null) {
            RotationManager.resetRotations();
            return;
        }
        if (rotateHead && lockCamera) {
            double targetX = target.method_23317();
            double targetY = target.method_23320();
            double targetZ = target.method_23321();
            RotationManager.setServerRotation(targetX, targetY, targetZ);
        }
        this.mc.field_1761.method_2918((class_1657)this.mc.field_1724, (class_1297)target);
        this.mc.field_1724.method_6104(class_1268.field_5808);
        this.tickDelay = 2;
    }

    private class_1309 findTarget() {
        class_1309 closest = null;
        double closestDist = range;
        for (class_1297 entity : this.mc.field_1687.method_18112()) {
            double distance;
            class_1657 player;
            class_1309 living;
            if (!(entity instanceof class_1309) || (living = (class_1309)entity) == this.mc.field_1724 || !living.method_5805() || (!(living instanceof class_1657) ? !(living instanceof class_1569) : FriendManager.isFriend((player = (class_1657)living).method_5477().getString())) || !((distance = (double)this.mc.field_1724.method_5739((class_1297)living)) < closestDist)) continue;
            closest = living;
            closestDist = distance;
        }
        return closest;
    }

    public static float getRange() {
        return range;
    }

    public static void setRange(float newRange) {
        range = newRange;
    }

    public static boolean isRotateHead() {
        return rotateHead;
    }

    public static void setRotateHead(boolean rotate) {
        rotateHead = rotate;
    }

    public static boolean isLockCamera() {
        return lockCamera;
    }

    public static void setLockCamera(boolean lock) {
        lockCamera = lock;
    }
}

