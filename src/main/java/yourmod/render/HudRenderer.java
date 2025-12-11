/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback
 *  net.minecraft.class_1292
 *  net.minecraft.class_1293
 *  net.minecraft.class_1792
 *  net.minecraft.class_1802
 *  net.minecraft.class_243
 *  net.minecraft.class_310
 *  net.minecraft.class_332
 */
package yourmod.render;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.class_1292;
import net.minecraft.class_1293;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_332;
import yourmod.modules.Module;
import yourmod.modules.ModuleManager;
import yourmod.modules.misc.BindGui;
import yourmod.modules.misc.CooldownGui;
import yourmod.modules.misc.StaffCheck;
import yourmod.modules.player.EffectStatus;
import yourmod.modules.render.CustomCrosshair;

public class HudRenderer
implements HudRenderCallback {
    private final class_310 mc = class_310.method_1551();
    private float gradientOffset = 0.0f;

    public void register() {
        HudRenderCallback.EVENT.register((Object)this);
    }

    public void onHudRender(class_332 ctx, float tickDelta) {
        if (this.mc.field_1724 == null || this.mc.field_1690.field_1842) {
            return;
        }
        this.gradientOffset += 0.02f;
        if ((double)this.gradientOffset > Math.PI * 2) {
            this.gradientOffset = 0.0f;
        }
        this.renderLeftHud(ctx);
        this.renderRightHud(ctx);
        if (CustomCrosshair.isModuleEnabled()) {
            this.renderCustomCrosshair(ctx);
        }
        if (EffectStatus.isModuleEnabled()) {
            this.renderEffectStatusWindow(ctx);
        }
        if (BindGui.isModuleEnabled()) {
            this.renderBindGui(ctx);
        }
        if (CooldownGui.isModuleEnabled()) {
            this.renderCooldownGui(ctx);
        }
        if (StaffCheck.isModuleEnabled()) {
            this.renderStaffCheck(ctx);
        }
    }

    private void renderLeftHud(class_332 ctx) {
        int y = 4;
        int x = 4;
        String clientName = "FaeroClient 5.0";
        this.renderGradientText(ctx, clientName, x, y);
        int fps = this.mc.method_47599();
        String fpsText = "FPS: " + fps;
        int fpsColor = fps >= 60 ? -11141291 : (fps >= 30 ? -171 : -43691);
        ctx.method_51433(this.mc.field_1772, fpsText, x, y + 14, fpsColor, false);
        y += 24;
        if (this.mc.field_1724 != null) {
            class_243 pos = this.mc.field_1724.method_19538();
            String posText = String.format("XYZ: %.1f, %.1f, %.1f", pos.field_1352, pos.field_1351, pos.field_1350);
            ctx.method_51433(this.mc.field_1772, posText, x, y, -5592406, false);
        }
    }

    private void renderGradientText(class_332 ctx, String text, int x, int y) {
        ctx.method_51433(this.mc.field_1772, text, x + 1, y + 1, 0x55000000, false);
        int charX = x;
        for (int i = 0; i < text.length(); ++i) {
            char c = text.charAt(i);
            float phase = this.gradientOffset + (float)i * 0.3f;
            float t = (float)(Math.sin(phase) * 0.5 + 0.5);
            int r = (int)(139.0f + 116.0f * t);
            int g = (int)(69.0f + 71.0f * t);
            int b = (int)(19.0f + -19.0f * t);
            int color = 0xFF000000 | r << 16 | g << 8 | b;
            ctx.method_51433(this.mc.field_1772, String.valueOf(c), charX, y, color, false);
            charX += this.mc.field_1772.method_1727(String.valueOf(c));
        }
    }

    private void renderRightHud(class_332 ctx) {
        if (ModuleManager.getInstance() == null) {
            return;
        }
        List enabledModules = ModuleManager.getInstance().getModules().stream().filter(Module::isEnabled).sorted((a, b) -> this.mc.field_1772.method_1727(b.getName()) - this.mc.field_1772.method_1727(a.getName())).collect(Collectors.toList());
        if (enabledModules.isEmpty()) {
            return;
        }
        int screenWidth = this.mc.method_22683().method_4486();
        int y = 4;
        for (Module module : enabledModules) {
            String name = module.getName();
            int width = this.mc.field_1772.method_1727(name);
            int xPos = screenWidth - width - 4;
            ctx.method_25294(xPos - 2, y - 1, screenWidth - 2, y + 9, -1879048192);
            ctx.method_25294(screenWidth - 2, y - 1, screenWidth, y + 9, -7667712);
            ctx.method_51433(this.mc.field_1772, name, xPos, y, -1, false);
            y += 11;
        }
    }

    private void renderCustomCrosshair(class_332 ctx) {
        if (this.mc.field_1724 == null) {
            return;
        }
        int centerX = this.mc.method_22683().method_4486() / 2;
        int centerY = this.mc.method_22683().method_4502() / 2;
        float cooldown = this.mc.field_1724.method_7261(0.0f);
        int thickness = CustomCrosshair.getThickness();
        int size = CustomCrosshair.getSize();
        int gap = CustomCrosshair.getGap();
        int baseColor = cooldown >= 1.0f ? -1 : -7829368;
        int fillColor = -7667712;
        ctx.method_25294(centerX - thickness / 2, centerY - gap - size, centerX + thickness / 2 + 1, centerY - gap, baseColor);
        ctx.method_25294(centerX - thickness / 2, centerY + gap, centerX + thickness / 2 + 1, centerY + gap + size, baseColor);
        ctx.method_25294(centerX - gap - size, centerY - thickness / 2, centerX - gap, centerY + thickness / 2 + 1, baseColor);
        ctx.method_25294(centerX + gap, centerY - thickness / 2, centerX + gap + size, centerY + thickness / 2 + 1, baseColor);
        if (CustomCrosshair.isShowCooldownInside() && cooldown < 1.0f) {
            int cdSize = (int)((float)((gap - 1) * 2) * cooldown);
            ctx.method_25294(centerX - gap + 1, centerY - gap + 1, centerX - gap + 1 + cdSize, centerY + gap, fillColor);
        }
    }

    private void renderEffectStatusWindow(class_332 ctx) {
        if (this.mc.field_1724 == null) {
            return;
        }
        Collection effects = this.mc.field_1724.method_6026();
        int windowX = EffectStatus.getWindowX();
        int windowY = EffectStatus.getWindowY();
        int windowWidth = 160;
        int headerHeight = 22;
        int effectHeight = 22;
        int windowHeight = headerHeight + Math.max(effects.size(), 1) * effectHeight + 4;
        ctx.method_25294(windowX, windowY, windowX + windowWidth, windowY + windowHeight, -585491922);
        ctx.method_25296(windowX, windowY, windowX + windowWidth, windowY + headerHeight, -9753253, -11921086);
        ctx.method_51433(this.mc.field_1772, "Effects", windowX + 8, windowY + 7, -1, true);
        int y = windowY + headerHeight + 2;
        if (effects.isEmpty()) {
            ctx.method_51433(this.mc.field_1772, "No active effects", windowX + 8, y + 5, -7829368, false);
        } else {
            for (class_1293 effect : effects) {
                String effectName = effect.method_5579().method_5560().getString();
                int amplifier = effect.method_5578() + 1;
                String duration = class_1292.method_5577((class_1293)effect, (float)1.0f).getString();
                ctx.method_25294(windowX + 4, y, windowX + windowWidth - 4, y + effectHeight - 2, 0x40000000);
                String displayName = effectName + " " + amplifier;
                if (displayName.length() > 14) {
                    displayName = displayName.substring(0, 12) + "..";
                }
                ctx.method_51433(this.mc.field_1772, displayName, windowX + 8, y + 5, -1, false);
                int timeWidth = this.mc.field_1772.method_1727(duration);
                ctx.method_25294(windowX + windowWidth - timeWidth - 12, y + 3, windowX + windowWidth - 8, y + effectHeight - 5, -15119053);
                ctx.method_51433(this.mc.field_1772, duration, windowX + windowWidth - timeWidth - 10, y + 5, -1, false);
                y += effectHeight;
            }
        }
    }

    private void renderBindGui(class_332 ctx) {
        int windowX = BindGui.getWindowX();
        int windowY = BindGui.getWindowY();
        int windowWidth = 150;
        List boundModules = ModuleManager.getInstance().getModules().stream().filter(m -> m.getKeyBind() != -1).collect(Collectors.toList());
        int windowHeight = 26 + Math.max(boundModules.size(), 1) * 16 + 4;
        ctx.method_25294(windowX, windowY, windowX + windowWidth, windowY + windowHeight, -585491922);
        ctx.method_25296(windowX, windowY, windowX + windowWidth, windowY + 22, -9753253, -11921086);
        ctx.method_51433(this.mc.field_1772, "Keybinds", windowX + 8, windowY + 7, -1, true);
        int y = windowY + 26;
        if (boundModules.isEmpty()) {
            ctx.method_51433(this.mc.field_1772, "No keybinds set", windowX + 8, y + 2, -7829368, false);
        } else {
            for (Module module : boundModules) {
                int color = module.isEnabled() ? -11141291 : -1;
                ctx.method_51433(this.mc.field_1772, module.getName() + " - " + module.getKeyBindName(), windowX + 8, y + 2, color, false);
                y += 16;
            }
        }
    }

    private void renderCooldownGui(class_332 ctx) {
        int windowX = CooldownGui.getWindowX();
        int windowY = CooldownGui.getWindowY();
        int windowWidth = 140;
        Map<class_1792, Float> cooldowns = CooldownGui.getActiveCooldowns();
        int windowHeight = 26 + Math.max(cooldowns.size(), 1) * 20 + 4;
        ctx.method_25294(windowX, windowY, windowX + windowWidth, windowY + windowHeight, -585491922);
        ctx.method_25296(windowX, windowY, windowX + windowWidth, windowY + 22, -9753253, -11921086);
        ctx.method_51433(this.mc.field_1772, "Cooldowns", windowX + 8, windowY + 7, -1, true);
        int y = windowY + 26;
        if (cooldowns.isEmpty()) {
            ctx.method_51433(this.mc.field_1772, "No active cooldowns", windowX + 8, y + 2, -7829368, false);
        } else {
            for (Map.Entry<class_1792, Float> entry : cooldowns.entrySet()) {
                String itemName = this.getItemIcon(entry.getKey());
                String time = String.format("%.1fs", entry.getValue());
                ctx.method_51433(this.mc.field_1772, itemName + " - " + time, windowX + 8, y + 4, -1, false);
                y += 20;
            }
        }
    }

    private String getItemIcon(class_1792 item) {
        if (item == class_1802.field_8634) {
            return "\u26ab Pearl";
        }
        if (item == class_1802.field_8463) {
            return "\u2665 GApple";
        }
        if (item == class_1802.field_8367) {
            return "\u2665 EGApple";
        }
        if (item == class_1802.field_8233) {
            return "\u273f Chorus";
        }
        return item.method_7848().getString();
    }

    private void renderStaffCheck(class_332 ctx) {
        int windowX = StaffCheck.getWindowX();
        int windowY = StaffCheck.getWindowY();
        int windowWidth = 160;
        List<StaffCheck.StaffMember> staff = StaffCheck.getOnlineStaff();
        int windowHeight = 26 + Math.max(staff.size(), 1) * 14 + 4;
        ctx.method_25294(windowX, windowY, windowX + windowWidth, windowY + windowHeight, -585491922);
        ctx.method_25296(windowX, windowY, windowX + windowWidth, windowY + 22, -3407872, -7864320);
        ctx.method_51433(this.mc.field_1772, "\u26a0 Staff Online", windowX + 8, windowY + 7, -1, true);
        int y = windowY + 26;
        if (staff.isEmpty()) {
            ctx.method_51433(this.mc.field_1772, "No staff detected", windowX + 8, y + 2, -11141291, false);
        } else {
            for (StaffCheck.StaffMember member : staff) {
                ctx.method_51433(this.mc.field_1772, member.name + " - " + member.role, windowX + 8, y + 2, -43691, false);
                y += 14;
            }
        }
    }
}

