/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1792
 *  net.minecraft.class_1802
 */
package yourmod.modules.misc;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class CooldownGui
extends Module {
    private static boolean moduleEnabled = false;
    private static int windowX = 200;
    private static int windowY = 200;
    private static final Map<class_1792, Long> cooldowns = new HashMap<class_1792, Long>();
    private static final Map<class_1792, Integer> cooldownDurations = new HashMap<class_1792, Integer>();

    public CooldownGui() {
        super("CooldownGui", "Shows item cooldowns", ModuleCategory.MISC);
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
    }

    public static void triggerCooldown(class_1792 item) {
        if (cooldownDurations.containsKey(item)) {
            cooldowns.put(item, System.currentTimeMillis());
        }
    }

    public static float getCooldownRemaining(class_1792 item) {
        if (!cooldowns.containsKey(item)) {
            return 0.0f;
        }
        long startTime = cooldowns.get(item);
        int duration = cooldownDurations.getOrDefault(item, 0);
        float elapsed = (float)(System.currentTimeMillis() - startTime) / 1000.0f;
        return Math.max(0.0f, (float)duration - elapsed);
    }

    public static Map<class_1792, Float> getActiveCooldowns() {
        HashMap<class_1792, Float> active = new HashMap<class_1792, Float>();
        for (class_1792 item : cooldownDurations.keySet()) {
            float remaining = CooldownGui.getCooldownRemaining(item);
            if (!(remaining > 0.0f)) continue;
            active.put(item, Float.valueOf(remaining));
        }
        return active;
    }

    public static boolean isModuleEnabled() {
        return moduleEnabled;
    }

    public static int getWindowX() {
        return windowX;
    }

    public static int getWindowY() {
        return windowY;
    }

    public static void setWindowX(int x) {
        windowX = x;
    }

    public static void setWindowY(int y) {
        windowY = y;
    }

    static {
        cooldownDurations.put(class_1802.field_8634, 15);
        cooldownDurations.put(class_1802.field_8233, 1);
        cooldownDurations.put(class_1802.field_8463, 5);
        cooldownDurations.put(class_1802.field_8367, 300);
    }
}

