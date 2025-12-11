/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_310
 *  net.minecraft.class_332
 */
package yourmod.ui;

import java.util.List;
import net.minecraft.class_310;
import net.minecraft.class_332;
import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;
import yourmod.modules.ModuleManager;
import yourmod.modules.combat.Aimbot;
import yourmod.modules.combat.KillAura;
import yourmod.modules.combat.TriggerBot;
import yourmod.modules.movement.Speed;
import yourmod.modules.render.CustomSky;
import yourmod.modules.render.JumpCircles;
import yourmod.ui.ClickGuiScreen;

public class Panel {
    private final ModuleCategory category;
    private int x;
    private int y;
    private final int width;
    private final int height;
    private int scrollOffset = 0;
    private static final int MODULE_HEIGHT = 20;
    private static final int HEADER_HEIGHT = 26;
    private boolean dragging = false;
    private int dragOffsetX;
    private int dragOffsetY;
    private boolean expanded = true;
    private final ClickGuiScreen parentScreen;
    private final class_310 mc = class_310.method_1551();

    public Panel(ModuleCategory category, int x, int y, int width, int height, ClickGuiScreen parentScreen) {
        this.category = category;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.parentScreen = parentScreen;
    }

    public void render(class_332 ctx, int mouseX, int mouseY) {
        int totalModulesHeight;
        List<Module> modules = ModuleManager.getInstance().getModulesByCategory(this.category);
        int contentHeight = this.expanded ? Math.min(this.height - 26, modules.size() * 20 + 8) : 0;
        int totalHeight = 26 + contentHeight;
        ctx.method_25294(this.x, this.y, this.x + this.width, this.y + totalHeight, -585491922);
        ctx.method_25296(this.x, this.y, this.x + this.width, this.y + 26, -12772811, -14020059);
        ctx.method_25294(this.x, this.y + 26 - 2, this.x + this.width, this.y + 26, -7667712);
        int borderColor = -11912630;
        ctx.method_25294(this.x, this.y, this.x + this.width, this.y + 1, borderColor);
        ctx.method_25294(this.x, this.y, this.x + 1, this.y + totalHeight, borderColor);
        ctx.method_25294(this.x + this.width - 1, this.y, this.x + this.width, this.y + totalHeight, borderColor);
        ctx.method_25294(this.x, this.y + totalHeight - 1, this.x + this.width, this.y + totalHeight, borderColor);
        String header = this.category.getIcon() + " " + this.category.getDisplayName();
        ctx.method_51433(this.mc.field_1772, header, this.x + 8, this.y + 8, -2045736, true);
        String expandIcon = this.expanded ? "-" : "+";
        ctx.method_51433(this.mc.field_1772, expandIcon, this.x + this.width - 14, this.y + 8, -5592406, false);
        if (!this.expanded) {
            return;
        }
        int contentY = this.y + 26;
        int moduleY = contentY + 4 - this.scrollOffset;
        for (Module module : modules) {
            boolean hasSettings;
            boolean hovered;
            if (moduleY + 20 < contentY) {
                moduleY += 20;
                continue;
            }
            if (moduleY > contentY + contentHeight) break;
            boolean bl = hovered = mouseX >= this.x + 4 && mouseX <= this.x + this.width - 4 && mouseY >= moduleY && mouseY <= moduleY + 20 - 2;
            int moduleBg = module.isEnabled() ? (hovered ? -12767939 : -13820627) : (hovered ? -14013894 : -15066582);
            ctx.method_25294(this.x + 4, moduleY, this.x + this.width - 4, moduleY + 20 - 2, moduleBg);
            int moduleFrameColor = module.isEnabled() ? -11715251 : -14013894;
            ctx.method_25294(this.x + 4, moduleY, this.x + this.width - 4, moduleY + 1, moduleFrameColor);
            ctx.method_25294(this.x + 4, moduleY + 20 - 3, this.x + this.width - 4, moduleY + 20 - 2, moduleFrameColor);
            int moduleTextColor = module.isEnabled() ? -7811960 : -4473925;
            ctx.method_51433(this.mc.field_1772, module.getName(), this.x + 10, moduleY + 5, moduleTextColor, false);
            boolean bl2 = hasSettings = module instanceof KillAura || module instanceof TriggerBot || module instanceof Speed || module instanceof JumpCircles || module instanceof Aimbot || module instanceof CustomSky;
            if (hasSettings) {
                int gearX = this.x + this.width - 32;
                boolean gearHovered = mouseX >= gearX && mouseX <= gearX + 12 && mouseY >= moduleY && mouseY <= moduleY + 20 - 2;
                ctx.method_51433(this.mc.field_1772, "*", gearX, moduleY + 5, gearHovered ? -171 : -7829368, false);
            }
            int indicatorX = this.x + this.width - 18;
            int indicatorColor = module.isEnabled() ? -11141291 : -10066330;
            ctx.method_25294(indicatorX, moduleY + 5, indicatorX + 8, moduleY + 20 - 7, indicatorColor);
            moduleY += 20;
        }
        if ((totalModulesHeight = modules.size() * 20) > contentHeight) {
            int scrollbarHeight = Math.max(20, contentHeight * contentHeight / totalModulesHeight);
            int maxScroll = totalModulesHeight - contentHeight + 8;
            int scrollbarY = contentY + this.scrollOffset * (contentHeight - scrollbarHeight) / maxScroll;
            ctx.method_25294(this.x + this.width - 5, contentY, this.x + this.width - 2, contentY + contentHeight, 0x40FFFFFF);
            ctx.method_25294(this.x + this.width - 5, scrollbarY, this.x + this.width - 2, scrollbarY + scrollbarHeight, -1426063361);
        }
    }

    public boolean mouseClicked(double mx, double my, int btn) {
        List<Module> modules = ModuleManager.getInstance().getModulesByCategory(this.category);
        int contentHeight = this.expanded ? Math.min(this.height - 26, modules.size() * 20 + 8) : 0;
        int totalHeight = 26 + contentHeight;
        if (mx < (double)this.x || mx > (double)(this.x + this.width) || my < (double)this.y || my > (double)(this.y + totalHeight)) {
            return false;
        }
        if (my < (double)(this.y + 26)) {
            if (btn == 1) {
                this.expanded = !this.expanded;
                return true;
            }
            this.dragging = true;
            this.dragOffsetX = (int)(mx - (double)this.x);
            this.dragOffsetY = (int)(my - (double)this.y);
            return true;
        }
        if (!this.expanded) {
            return true;
        }
        int contentY = this.y + 26;
        int moduleY = contentY + 4 - this.scrollOffset;
        for (Module module : modules) {
            if (moduleY + 20 < contentY) {
                moduleY += 20;
                continue;
            }
            if (moduleY > contentY + contentHeight) break;
            if (my >= (double)moduleY && my <= (double)(moduleY + 20 - 2) && mx >= (double)(this.x + 4) && mx <= (double)(this.x + this.width - 4)) {
                boolean hasSettings = module instanceof KillAura || module instanceof TriggerBot || module instanceof Speed || module instanceof JumpCircles || module instanceof Aimbot || module instanceof CustomSky;
                int gearX = this.x + this.width - 32;
                if (hasSettings && mx >= (double)gearX && mx <= (double)(gearX + 12)) {
                    if (module instanceof KillAura || module instanceof TriggerBot) {
                        this.parentScreen.openFriendsWindow();
                    } else if (module instanceof Speed) {
                        this.parentScreen.openSpeedWindow();
                    } else if (module instanceof JumpCircles) {
                        this.parentScreen.openJumpCirclesWindow();
                    } else if (module instanceof Aimbot) {
                        this.parentScreen.openAimbotWindow();
                    } else if (module instanceof CustomSky) {
                        this.parentScreen.openCustomSkyWindow();
                    }
                    return true;
                }
                if (btn == 1) {
                    this.parentScreen.openKeybindWindow();
                    return true;
                }
                module.toggle();
                return true;
            }
            moduleY += 20;
        }
        return true;
    }

    public boolean mouseReleased(double mx, double my, int btn) {
        this.dragging = false;
        return false;
    }

    public boolean mouseDragged(double mx, double my, int btn, double dx, double dy) {
        if (this.dragging) {
            this.x = (int)(mx - (double)this.dragOffsetX);
            this.y = (int)(my - (double)this.dragOffsetY);
            return true;
        }
        return false;
    }

    public boolean mouseScrolled(double mx, double my, double amount) {
        List<Module> modules = ModuleManager.getInstance().getModulesByCategory(this.category);
        int contentHeight = this.expanded ? Math.min(this.height - 26, modules.size() * 20 + 8) : 0;
        int totalHeight = 26 + contentHeight;
        if (mx >= (double)this.x && mx <= (double)(this.x + this.width) && my >= (double)this.y && my <= (double)(this.y + totalHeight)) {
            int totalModulesHeight = modules.size() * 20;
            int maxScroll = Math.max(0, totalModulesHeight - contentHeight + 8);
            this.scrollOffset -= (int)(amount * 15.0);
            this.scrollOffset = Math.max(0, Math.min(this.scrollOffset, maxScroll));
            return true;
        }
        return false;
    }
}

