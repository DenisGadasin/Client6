/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2596
 *  net.minecraft.class_2828$class_2831
 *  net.minecraft.class_310
 *  net.minecraft.class_3532
 */
package yourmod.utils;

import net.minecraft.class_2596;
import net.minecraft.class_2828;
import net.minecraft.class_310;
import net.minecraft.class_3532;

public class RotationManager {
    private static final class_310 mc = class_310.method_1551();
    private static float serverYaw = 0.0f;
    private static float serverPitch = 0.0f;
    private static boolean rotating = false;

    public static void setServerRotation(double targetX, double targetY, double targetZ) {
        if (RotationManager.mc.field_1724 == null) {
            return;
        }
        double deltaX = targetX - RotationManager.mc.field_1724.method_23317();
        double deltaY = targetY - RotationManager.mc.field_1724.method_23320();
        double deltaZ = targetZ - RotationManager.mc.field_1724.method_23321();
        double distance = Math.sqrt(deltaX * deltaX + deltaZ * deltaZ);
        float yaw = (float)Math.toDegrees(Math.atan2(deltaZ, deltaX)) - 90.0f;
        float pitch = (float)(-Math.toDegrees(Math.atan2(deltaY, distance)));
        pitch = class_3532.method_15363((float)pitch, (float)-90.0f, (float)90.0f);
        serverYaw = yaw;
        serverPitch = pitch;
        rotating = true;
        RotationManager.mc.field_1724.field_3944.method_2883((class_2596)new class_2828.class_2831(serverYaw, serverPitch, RotationManager.mc.field_1724.method_24828()));
        RotationManager.mc.field_1724.field_6241 = serverYaw;
        RotationManager.mc.field_1724.field_6283 = serverYaw;
    }

    public static void resetRotations() {
        rotating = false;
    }

    public static boolean isRotating() {
        return rotating;
    }

    public static float getServerYaw() {
        return serverYaw;
    }

    public static float getServerPitch() {
        return serverPitch;
    }
}

