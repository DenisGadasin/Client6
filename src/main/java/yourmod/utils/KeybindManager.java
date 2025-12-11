/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_310
 *  org.lwjgl.glfw.GLFW
 */
package yourmod.utils;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_310;
import org.lwjgl.glfw.GLFW;
import yourmod.FaeroClient;
import yourmod.modules.Module;

public class KeybindManager {
    private final class_310 mc = class_310.method_1551();
    private final Map<Integer, Boolean> keyStates = new HashMap<Integer, Boolean>();

    public void onTick() {
        if (this.mc.field_1755 != null) {
            return;
        }
        for (Module module : FaeroClient.getInstance().getModuleManager().getModules()) {
            int key = module.getKeyBind();
            if (key == -1) continue;
            boolean pressed = GLFW.glfwGetKey((long)this.mc.method_22683().method_4490(), (int)key) == 1;
            boolean wasPressed = this.keyStates.getOrDefault(key, false);
            if (pressed && !wasPressed) {
                module.toggle();
            }
            this.keyStates.put(key, pressed);
        }
    }
}

