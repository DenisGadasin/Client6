/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_310
 *  org.lwjgl.glfw.GLFW
 */
package yourmod.modules;

import net.minecraft.class_310;
import org.lwjgl.glfw.GLFW;
import yourmod.modules.ModuleCategory;

public abstract class Module {
    protected final class_310 mc = class_310.method_1551();
    private final String name;
    private final String description;
    private final ModuleCategory category;
    private boolean enabled = false;
    private int keyBind = -1;

    public Module(String name, String description, ModuleCategory category) {
        this.name = name;
        this.description = description;
        this.category = category;
    }

    public void toggle() {
        if (this.enabled) {
            this.disable();
        } else {
            this.enable();
        }
    }

    public void enable() {
        this.enabled = true;
        this.onEnable();
    }

    public void disable() {
        this.enabled = false;
        this.onDisable();
    }

    public abstract void onEnable();

    public abstract void onDisable();

    public abstract void onTick();

    public String getName() {
        return this.name;
    }

    public String getDescription() {
        return this.description;
    }

    public ModuleCategory getCategory() {
        return this.category;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public void setEnabled(boolean enabled) {
        if (enabled) {
            this.enable();
        } else {
            this.disable();
        }
    }

    public int getKeyBind() {
        return this.keyBind;
    }

    public void setKeyBind(int key) {
        this.keyBind = key;
    }

    public String getKeyBindName() {
        if (this.keyBind == -1) {
            return "None";
        }
        String name = GLFW.glfwGetKeyName((int)this.keyBind, (int)0);
        return name != null ? name.toUpperCase() : "KEY_" + this.keyBind;
    }
}

