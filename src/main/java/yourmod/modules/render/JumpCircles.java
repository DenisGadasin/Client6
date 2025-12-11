/*
 * Decompiled with CFR 0.152.
 */
package yourmod.modules.render;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class JumpCircles
extends Module {
    private static boolean moduleEnabled = false;
    private static final List<JumpCircle> circles = new ArrayList<JumpCircle>();
    private boolean wasOnGround = true;
    private static CircleMode mode = CircleMode.NORMAL;
    private static int customColor = -1;
    private static float duration = 1.0f;

    public JumpCircles() {
        super("JumpCircles", "Shows circles when jumping", ModuleCategory.RENDER);
    }

    @Override
    public void onEnable() {
        moduleEnabled = true;
        circles.clear();
    }

    @Override
    public void onDisable() {
        moduleEnabled = false;
        circles.clear();
    }

    @Override
    public void onTick() {
        if (this.mc.field_1724 == null) {
            return;
        }
        boolean onGround = this.mc.field_1724.method_24828();
        if (this.wasOnGround && !onGround && this.mc.field_1724.method_18798().field_1351 > 0.0) {
            circles.add(new JumpCircle(this.mc.field_1724.method_23317(), this.mc.field_1724.method_23318(), this.mc.field_1724.method_23321(), System.currentTimeMillis()));
        }
        this.wasOnGround = onGround;
        long now = System.currentTimeMillis();
        long maxAge = (long)(JumpCircles.getDuration() * 1000.0f);
        Iterator<JumpCircle> it = circles.iterator();
        while (it.hasNext()) {
            if (now - it.next().createdAt <= maxAge) continue;
            it.remove();
        }
    }

    public static List<JumpCircle> getCircles() {
        return circles;
    }

    public static boolean isModuleEnabled() {
        return moduleEnabled;
    }

    public static CircleMode getMode() {
        return mode;
    }

    public static void setMode(CircleMode m) {
        mode = m;
    }

    public static int getCustomColor() {
        return customColor;
    }

    public static void setCustomColor(int color) {
        customColor = color;
    }

    public static float getDuration() {
        return mode == CircleMode.BLUR ? 2.5f : 1.0f;
    }

    public static class JumpCircle {
        public final double x;
        public final double y;
        public final double z;
        public final long createdAt;

        public JumpCircle(double x, double y, double z, long createdAt) {
            this.x = x;
            this.y = y;
            this.z = z;
            this.createdAt = createdAt;
        }

        public float getAlpha() {
            long age = System.currentTimeMillis() - this.createdAt;
            float maxAge = JumpCircles.getDuration() * 1000.0f;
            float alpha = Math.max(0.0f, 1.0f - (float)age / maxAge);
            if (mode == CircleMode.BLUR) {
                alpha *= 0.6f;
            }
            return alpha;
        }

        public float getRadius() {
            long age = System.currentTimeMillis() - this.createdAt;
            float maxAge = JumpCircles.getDuration() * 1000.0f;
            float baseRadius = 0.5f;
            float maxRadius = mode == CircleMode.BLUR ? 3.0f : 2.0f;
            return baseRadius + (float)age / maxAge * maxRadius;
        }

        public int getColor() {
            if (mode == CircleMode.RAINBOW) {
                float hue = (float)(System.currentTimeMillis() % 3000L) / 3000.0f;
                return Color.HSBtoRGB(hue, 1.0f, 1.0f) | 0xFF000000;
            }
            return customColor;
        }
    }

    public static enum CircleMode {
        NORMAL,
        BLUR,
        RAINBOW;

    }
}

