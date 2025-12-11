/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2561
 *  net.minecraft.class_332
 *  net.minecraft.class_437
 */
package yourmod.ui;

import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;
import yourmod.modules.Module;
import yourmod.modules.ModuleManager;

public class KeybindScreen
extends class_437 {
    private Module selectedModule = null;
    private boolean waitingForKey = false;
    private int scrollOffset = 0;

    public KeybindScreen() {
        super((class_2561)class_2561.method_43470((String)"Keybinds"));
    }

    public void method_25394(class_332 ctx, int mouseX, int mouseY, float delta) {
        this.method_25420(ctx);
        int wX = this.field_22789 / 2 - 150;
        int wY = 50;
        int wW = 300;
        int wH = this.field_22790 - 100;
        ctx.method_25294(wX, wY, wX + wW, wY + wH, -300279250);
        ctx.method_25296(wX, wY, wX + wW, wY + 26, -9753253, -11921086);
        ctx.method_51433(this.field_22793, "Keybinds - Press ESC to close", wX + 8, wY + 9, -1, true);
        if (this.waitingForKey && this.selectedModule != null) {
            ctx.method_51433(this.field_22793, "Press any key for: " + this.selectedModule.getName(), wX + 10, wY + 35, -171, false);
            ctx.method_51433(this.field_22793, "(DELETE to unbind)", wX + 10, wY + 50, -5592406, false);
        } else {
            int moduleY = wY + 35 - this.scrollOffset;
            for (Module module : ModuleManager.getInstance().getModules()) {
                if (moduleY > wY + 26 && moduleY < wY + wH - 10) {
                    boolean hovered;
                    boolean bl = hovered = mouseX >= wX + 10 && mouseX <= wX + wW - 10 && mouseY >= moduleY && mouseY <= moduleY + 18;
                    if (hovered) {
                        ctx.method_25294(wX + 10, moduleY, wX + wW - 10, moduleY + 18, 0x40FFFFFF);
                    }
                    ctx.method_51433(this.field_22793, module.getName(), wX + 15, moduleY + 5, -1, false);
                    String keyName = module.getKeyBindName();
                    int keyWidth = this.field_22793.method_1727(keyName);
                    ctx.method_25294(wX + wW - keyWidth - 25, moduleY + 2, wX + wW - 15, moduleY + 16, -13421739);
                    ctx.method_51433(this.field_22793, keyName, wX + wW - keyWidth - 20, moduleY + 5, -171, false);
                }
                moduleY += 20;
            }
        }
        super.method_25394(ctx, mouseX, mouseY, delta);
    }

    public boolean method_25402(double mouseX, double mouseY, int button) {
        if (!this.waitingForKey) {
            int wX = this.field_22789 / 2 - 150;
            int wY = 50;
            int wW = 300;
            int wH = this.field_22790 - 100;
            int moduleY = wY + 35 - this.scrollOffset;
            for (Module module : ModuleManager.getInstance().getModules()) {
                if (mouseY >= (double)moduleY && mouseY <= (double)(moduleY + 18) && mouseX >= (double)(wX + 10) && mouseX <= (double)(wX + wW - 10)) {
                    this.selectedModule = module;
                    this.waitingForKey = true;
                    return true;
                }
                moduleY += 20;
            }
        }
        return super.method_25402(mouseX, mouseY, button);
    }

    public boolean method_25404(int keyCode, int scanCode, int modifiers) {
        if (this.waitingForKey && this.selectedModule != null) {
            if (keyCode == 261) {
                this.selectedModule.setKeyBind(-1);
            } else if (keyCode != 256) {
                this.selectedModule.setKeyBind(keyCode);
            }
            this.waitingForKey = false;
            this.selectedModule = null;
            return true;
        }
        return super.method_25404(keyCode, scanCode, modifiers);
    }

    public boolean method_25401(double mouseX, double mouseY, double verticalAmount) {
        this.scrollOffset -= (int)(verticalAmount * 20.0);
        this.scrollOffset = Math.max(0, this.scrollOffset);
        return true;
    }

    public boolean method_25421() {
        return false;
    }
}

