/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2561
 *  net.minecraft.class_332
 *  net.minecraft.class_342
 *  net.minecraft.class_364
 *  net.minecraft.class_437
 */
package yourmod.ui;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_364;
import net.minecraft.class_437;
import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;
import yourmod.modules.ModuleManager;
import yourmod.modules.combat.Aimbot;
import yourmod.modules.movement.Speed;
import yourmod.modules.render.CustomSky;
import yourmod.modules.render.JumpCircles;
import yourmod.ui.Panel;
import yourmod.utils.FriendManager;

public class ClickGuiScreen
extends class_437 {
    private final List<Panel> panels = new ArrayList<Panel>();
    private boolean showFriendsWindow = false;
    private boolean showSpeedWindow = false;
    private boolean showJumpCirclesWindow = false;
    private boolean showAimbotWindow = false;
    private boolean showCustomSkyWindow = false;
    private boolean showKeybindWindow = false;
    private class_342 friendInput;
    private String statusMessage = "";
    private long statusTime = 0L;
    private Module selectedModuleForKeybind = null;
    private boolean waitingForKey = false;

    public ClickGuiScreen() {
        super((class_2561)class_2561.method_43470((String)"FaeroClient"));
        ModuleCategory[] categories = ModuleCategory.values();
        int startX = 20;
        int startY = 30;
        for (int i = 0; i < categories.length; ++i) {
            int panelX = startX + 150 * i;
            this.panels.add(new Panel(categories[i], panelX, startY, 140, 280, this));
        }
    }

    protected void method_25426() {
        super.method_25426();
        this.friendInput = new class_342(this.field_22793, this.field_22789 / 2 - 80, this.field_22790 / 2, 160, 20, (class_2561)class_2561.method_43470((String)"Friend name"));
        this.friendInput.method_1880(16);
        this.method_37063((class_364)this.friendInput);
        this.friendInput.field_22764 = false;
    }

    public void method_25394(class_332 ctx, int mouseX, int mouseY, float delta) {
        this.method_25420(ctx);
        for (Panel panel : this.panels) {
            panel.render(ctx, mouseX, mouseY);
        }
        super.method_25394(ctx, mouseX, mouseY, delta);
        String title = "FaeroClient 5.0 - Right Shift to close";
        int titleWidth = this.field_22793.method_1727(title);
        ctx.method_51433(this.field_22793, title, (this.field_22789 - titleWidth) / 2, 10, -3355444, true);
        if (this.showFriendsWindow) {
            this.renderFriendsWindow(ctx, mouseX, mouseY);
        }
        if (this.showSpeedWindow) {
            this.renderSpeedWindow(ctx, mouseX, mouseY);
        }
        if (this.showJumpCirclesWindow) {
            this.renderJumpCirclesWindow(ctx, mouseX, mouseY);
        }
        if (this.showAimbotWindow) {
            this.renderAimbotWindow(ctx, mouseX, mouseY);
        }
        if (this.showCustomSkyWindow) {
            this.renderCustomSkyWindow(ctx, mouseX, mouseY);
        }
        if (this.showKeybindWindow) {
            this.renderKeybindWindow(ctx, mouseX, mouseY);
        }
    }

    private void renderFriendsWindow(class_332 ctx, int mouseX, int mouseY) {
        int wX = this.field_22789 / 2 - 100;
        int wY = this.field_22790 / 2 - 80;
        int wW = 200;
        int wH = 180;
        ctx.method_25294(wX, wY, wX + wW, wY + wH, -300279250);
        ctx.method_25296(wX, wY, wX + wW, wY + 22, -9753253, -11921086);
        ctx.method_51433(this.field_22793, "Friends List", wX + 8, wY + 7, -7667712, false);
        boolean closeHovered = mouseX >= wX + wW - 18 && mouseX <= wX + wW - 4 && mouseY >= wY + 3 && mouseY <= wY + 17;
        ctx.method_51433(this.field_22793, "X", wX + wW - 14, wY + 6, closeHovered ? -43691 : -5592406, false);
        this.friendInput.method_46421(wX + 10);
        this.friendInput.method_46419(wY + 28);
        this.friendInput.method_25358(wW - 20);
        this.friendInput.field_22764 = true;
        int btnY = wY + 55;
        boolean addHovered = mouseX >= wX + 10 && mouseX <= wX + 70 && mouseY >= btnY && mouseY <= btnY + 18;
        ctx.method_25294(wX + 10, btnY, wX + 70, btnY + 18, addHovered ? -11900086 : -12953030);
        ctx.method_51433(this.field_22793, "Add", wX + 30, btnY + 5, -11141291, false);
        boolean rmHovered = mouseX >= wX + wW - 70 && mouseX <= wX + wW - 10 && mouseY >= btnY && mouseY <= btnY + 18;
        ctx.method_25294(wX + wW - 70, btnY, wX + wW - 10, btnY + 18, rmHovered ? -9745846 : -10864070);
        ctx.method_51433(this.field_22793, "Remove", wX + wW - 60, btnY + 5, -43691, false);
        if (System.currentTimeMillis() - this.statusTime < 2000L) {
            ctx.method_51433(this.field_22793, this.statusMessage, wX + 10, wY + 78, -171, false);
        }
        ctx.method_51433(this.field_22793, "Current friends:", wX + 10, wY + 95, -5592406, false);
        Set<String> friends = FriendManager.getFriends();
        int friendY = wY + 108;
        for (String friend : friends) {
            if (friendY >= wY + wH - 15) continue;
            ctx.method_51433(this.field_22793, "- " + friend, wX + 15, friendY, -7811960, false);
            friendY += 12;
        }
        if (friends.isEmpty()) {
            ctx.method_51433(this.field_22793, "No friends added", wX + 15, friendY, -10066330, false);
        }
    }

    private void renderSpeedWindow(class_332 ctx, int mouseX, int mouseY) {
        int wX = this.field_22789 / 2 - 100;
        int wY = this.field_22790 / 2 - 50;
        int wW = 200;
        int wH = 100;
        ctx.method_25294(wX, wY, wX + wW, wY + wH, -300279250);
        ctx.method_25296(wX, wY, wX + wW, wY + 22, -9753253, -11921086);
        ctx.method_51433(this.field_22793, "Speed Settings", wX + 8, wY + 7, -7667712, false);
        boolean closeHovered = mouseX >= wX + wW - 18 && mouseX <= wX + wW - 4 && mouseY >= wY + 3 && mouseY <= wY + 17;
        ctx.method_51433(this.field_22793, "X", wX + wW - 14, wY + 6, closeHovered ? -43691 : -5592406, false);
        int sliderX = wX + 20;
        int sliderY = wY + 50;
        int sliderW = wW - 40;
        int sliderH = 8;
        ctx.method_25294(sliderX, sliderY, sliderX + sliderW, sliderY + sliderH, -13421773);
        float speedPercent = (Speed.getSpeed() - 1.0f) / 4.0f;
        int fillWidth = (int)((float)sliderW * speedPercent);
        ctx.method_25294(sliderX, sliderY, sliderX + fillWidth, sliderY + sliderH, -7667712);
        String speedText = String.format("Speed: %.1fx", Float.valueOf(Speed.getSpeed()));
        int textWidth = this.field_22793.method_1727(speedText);
        ctx.method_51433(this.field_22793, speedText, wX + (wW - textWidth) / 2, wY + 32, -1, false);
    }

    private void renderJumpCirclesWindow(class_332 ctx, int mouseX, int mouseY) {
        int wX = this.field_22789 / 2 - 120;
        int wY = this.field_22790 / 2 - 100;
        int wW = 240;
        int wH = 200;
        ctx.method_25294(wX, wY, wX + wW, wY + wH, -300279250);
        ctx.method_25296(wX, wY, wX + wW, wY + 22, -9753253, -11921086);
        ctx.method_51433(this.field_22793, "JumpCircles Settings", wX + 8, wY + 7, -7667712, false);
        boolean closeHovered = mouseX >= wX + wW - 18 && mouseX <= wX + wW - 4 && mouseY >= wY + 3 && mouseY <= wY + 17;
        ctx.method_51433(this.field_22793, "X", wX + wW - 14, wY + 6, closeHovered ? -43691 : -5592406, false);
        ctx.method_51433(this.field_22793, "Mode:", wX + 10, wY + 35, -1, false);
        JumpCircles.CircleMode[] modes = JumpCircles.CircleMode.values();
        int btnY = wY + 50;
        for (JumpCircles.CircleMode mode : modes) {
            boolean hovered;
            boolean selected = JumpCircles.getMode() == mode;
            boolean bl = hovered = mouseX >= wX + 10 && mouseX <= wX + wW - 10 && mouseY >= btnY && mouseY <= btnY + 18;
            ctx.method_25294(wX + 10, btnY, wX + wW - 10, btnY + 18, selected ? -7667712 : (hovered ? -12303292 : -13421773));
            ctx.method_51433(this.field_22793, mode.name(), wX + 20, btnY + 5, -1, false);
            btnY += 22;
        }
        ctx.method_51433(this.field_22793, "Color:", wX + 10, btnY + 10, -1, false);
        int[] colors = new int[]{-1, -65536, -16711936, -16776961, -256, -65281, -16711681};
        int colorX = wX + 60;
        for (int color : colors) {
            boolean selected = JumpCircles.getCustomColor() == color;
            ctx.method_25294(colorX - 1, btnY + 8, colorX + 17, btnY + 26, selected ? -1 : -16777216);
            ctx.method_25294(colorX, btnY + 9, colorX + 16, btnY + 25, color);
            colorX += 22;
        }
    }

    private void renderAimbotWindow(class_332 ctx, int mouseX, int mouseY) {
        int wX = this.field_22789 / 2 - 120;
        int wY = this.field_22790 / 2 - 80;
        int wW = 240;
        int wH = 160;
        ctx.method_25294(wX, wY, wX + wW, wY + wH, -300279250);
        ctx.method_25296(wX, wY, wX + wW, wY + 22, -9753253, -11921086);
        ctx.method_51433(this.field_22793, "Aimbot Settings", wX + 8, wY + 7, -7667712, false);
        boolean closeHovered = mouseX >= wX + wW - 18 && mouseX <= wX + wW - 4 && mouseY >= wY + 3 && mouseY <= wY + 17;
        ctx.method_51433(this.field_22793, "X", wX + wW - 14, wY + 6, closeHovered ? -43691 : -5592406, false);
        ctx.method_51433(this.field_22793, "Target:", wX + 10, wY + 35, -1, false);
        Aimbot.AimTarget[] aimTargets = Aimbot.AimTarget.values();
        int btnX = wX + 60;
        for (Aimbot.AimTarget target : aimTargets) {
            boolean hovered;
            boolean selected = Aimbot.getAimTarget() == target;
            boolean bl = hovered = mouseX >= btnX && mouseX <= btnX + 60 && mouseY >= wY + 32 && mouseY <= wY + 50;
            ctx.method_25294(btnX, wY + 32, btnX + 60, wY + 50, selected ? -7667712 : (hovered ? -12303292 : -13421773));
            ctx.method_51433(this.field_22793, target.name(), btnX + 5, wY + 37, -1, false);
            btnX += 65;
        }
        ctx.method_51433(this.field_22793, "Entity:", wX + 10, wY + 60, -1, false);
        Aimbot.EntityTarget[] entityTargets = Aimbot.EntityTarget.values();
        btnX = wX + 60;
        for (Aimbot.EntityTarget target : entityTargets) {
            boolean hovered;
            boolean selected = Aimbot.getEntityTarget() == target;
            boolean bl = hovered = mouseX >= btnX && mouseX <= btnX + 55 && mouseY >= wY + 57 && mouseY <= wY + 75;
            ctx.method_25294(btnX, wY + 57, btnX + 55, wY + 75, selected ? -7667712 : (hovered ? -12303292 : -13421773));
            ctx.method_51433(this.field_22793, target.name(), btnX + 3, wY + 62, -1, false);
            btnX += 58;
        }
    }

    private void renderCustomSkyWindow(class_332 ctx, int mouseX, int mouseY) {
        int wX = this.field_22789 / 2 - 100;
        int wY = this.field_22790 / 2 - 80;
        int wW = 200;
        int wH = 160;
        ctx.method_25294(wX, wY, wX + wW, wY + wH, -300279250);
        ctx.method_25296(wX, wY, wX + wW, wY + 22, -9753253, -11921086);
        ctx.method_51433(this.field_22793, "CustomSky Settings", wX + 8, wY + 7, -7667712, false);
        boolean closeHovered = mouseX >= wX + wW - 18 && mouseX <= wX + wW - 4 && mouseY >= wY + 3 && mouseY <= wY + 17;
        ctx.method_51433(this.field_22793, "X", wX + wW - 14, wY + 6, closeHovered ? -43691 : -5592406, false);
        CustomSky.SkyMode[] modes = CustomSky.SkyMode.values();
        int btnY = wY + 30;
        for (CustomSky.SkyMode mode : modes) {
            boolean hovered;
            boolean selected = CustomSky.getMode() == mode;
            boolean bl = hovered = mouseX >= wX + 10 && mouseX <= wX + wW - 10 && mouseY >= btnY && mouseY <= btnY + 20;
            ctx.method_25294(wX + 10, btnY, wX + wW - 10, btnY + 20, selected ? -7667712 : (hovered ? -12303292 : -13421773));
            ctx.method_25294(wX + 12, btnY + 2, wX + 28, btnY + 18, mode.getColor());
            ctx.method_51433(this.field_22793, mode.getName(), wX + 35, btnY + 6, -1, false);
            btnY += 24;
        }
    }

    private void renderKeybindWindow(class_332 ctx, int mouseX, int mouseY) {
        int wX = this.field_22789 / 2 - 150;
        int wY = this.field_22790 / 2 - 120;
        int wW = 300;
        int wH = 240;
        ctx.method_25294(wX, wY, wX + wW, wY + wH, -300279250);
        ctx.method_25296(wX, wY, wX + wW, wY + 22, -9753253, -11921086);
        ctx.method_51433(this.field_22793, "Keybinds", wX + 8, wY + 7, -7667712, false);
        boolean closeHovered = mouseX >= wX + wW - 18 && mouseX <= wX + wW - 4 && mouseY >= wY + 3 && mouseY <= wY + 17;
        ctx.method_51433(this.field_22793, "X", wX + wW - 14, wY + 6, closeHovered ? -43691 : -5592406, false);
        if (this.waitingForKey && this.selectedModuleForKeybind != null) {
            ctx.method_51433(this.field_22793, "Press any key for: " + this.selectedModuleForKeybind.getName(), wX + 10, wY + 30, -171, false);
            ctx.method_51433(this.field_22793, "(ESC to cancel, DELETE to unbind)", wX + 10, wY + 42, -5592406, false);
        } else {
            int moduleY = wY + 30;
            for (Module module : ModuleManager.getInstance().getModules()) {
                boolean hovered;
                if (moduleY > wY + wH - 20) break;
                boolean bl = hovered = mouseX >= wX + 10 && mouseX <= wX + wW - 10 && mouseY >= moduleY && mouseY <= moduleY + 14;
                if (hovered) {
                    ctx.method_25294(wX + 10, moduleY, wX + wW - 10, moduleY + 14, 0x40FFFFFF);
                }
                ctx.method_51433(this.field_22793, module.getName() + ": " + module.getKeyBindName(), wX + 15, moduleY + 3, -1, false);
                moduleY += 16;
            }
        }
    }

    public boolean method_25402(double mouseX, double mouseY, int button) {
        int btnY;
        int wW;
        int wY;
        int wX;
        if (this.showFriendsWindow) {
            wX = this.field_22789 / 2 - 100;
            wY = this.field_22790 / 2 - 80;
            wW = 200;
            if (mouseX >= (double)(wX + wW - 18) && mouseX <= (double)(wX + wW - 4) && mouseY >= (double)(wY + 3) && mouseY <= (double)(wY + 17)) {
                this.showFriendsWindow = false;
                this.friendInput.field_22764 = false;
                return true;
            }
            int btnY2 = wY + 55;
            if (mouseX >= (double)(wX + 10) && mouseX <= (double)(wX + 70) && mouseY >= (double)btnY2 && mouseY <= (double)(btnY2 + 18)) {
                String name = this.friendInput.method_1882().trim();
                if (!name.isEmpty()) {
                    FriendManager.addFriend(name);
                    this.statusMessage = "Added: " + name;
                    this.statusTime = System.currentTimeMillis();
                    this.friendInput.method_1852("");
                }
                return true;
            }
            if (mouseX >= (double)(wX + wW - 70) && mouseX <= (double)(wX + wW - 10) && mouseY >= (double)btnY2 && mouseY <= (double)(btnY2 + 18)) {
                String name = this.friendInput.method_1882().trim();
                if (!name.isEmpty()) {
                    FriendManager.removeFriend(name);
                    this.statusMessage = "Removed: " + name;
                    this.statusTime = System.currentTimeMillis();
                    this.friendInput.method_1852("");
                }
                return true;
            }
        }
        if (this.showSpeedWindow) {
            wX = this.field_22789 / 2 - 100;
            wY = this.field_22790 / 2 - 50;
            wW = 200;
            if (mouseX >= (double)(wX + wW - 18) && mouseX <= (double)(wX + wW - 4) && mouseY >= (double)(wY + 3) && mouseY <= (double)(wY + 17)) {
                this.showSpeedWindow = false;
                return true;
            }
            int sliderX = wX + 20;
            int sliderY = wY + 50;
            int sliderW = wW - 40;
            int sliderH = 8;
            if (mouseX >= (double)sliderX && mouseX <= (double)(sliderX + sliderW) && mouseY >= (double)(sliderY - 5) && mouseY <= (double)(sliderY + sliderH + 5)) {
                float percent = (float)(mouseX - (double)sliderX) / (float)sliderW;
                Speed.setSpeed(1.0f + percent * 4.0f);
                return true;
            }
        }
        if (this.showJumpCirclesWindow) {
            wX = this.field_22789 / 2 - 120;
            wY = this.field_22790 / 2 - 100;
            wW = 240;
            if (mouseX >= (double)(wX + wW - 18) && mouseX <= (double)(wX + wW - 4) && mouseY >= (double)(wY + 3) && mouseY <= (double)(wY + 17)) {
                this.showJumpCirclesWindow = false;
                return true;
            }
            JumpCircles.CircleMode[] modes = JumpCircles.CircleMode.values();
            btnY = wY + 50;
            for (JumpCircles.CircleMode mode : modes) {
                if (mouseX >= (double)(wX + 10) && mouseX <= (double)(wX + wW - 10) && mouseY >= (double)btnY && mouseY <= (double)(btnY + 18)) {
                    JumpCircles.setMode(mode);
                    return true;
                }
                btnY += 22;
            }
            int[] colors = new int[]{-1, -65536, -16711936, -16776961, -256, -65281, -16711681};
            int colorX = wX + 60;
            for (int color : colors) {
                if (mouseX >= (double)colorX && mouseX <= (double)(colorX + 16) && mouseY >= (double)(btnY + 9) && mouseY <= (double)(btnY + 25)) {
                    JumpCircles.setCustomColor(color);
                    return true;
                }
                colorX += 22;
            }
        }
        if (this.showAimbotWindow) {
            wX = this.field_22789 / 2 - 120;
            wY = this.field_22790 / 2 - 80;
            wW = 240;
            if (mouseX >= (double)(wX + wW - 18) && mouseX <= (double)(wX + wW - 4) && mouseY >= (double)(wY + 3) && mouseY <= (double)(wY + 17)) {
                this.showAimbotWindow = false;
                return true;
            }
            Aimbot.AimTarget[] aimTargets = Aimbot.AimTarget.values();
            int btnX = wX + 60;
            for (Aimbot.AimTarget target : aimTargets) {
                if (mouseX >= (double)btnX && mouseX <= (double)(btnX + 60) && mouseY >= (double)(wY + 32) && mouseY <= (double)(wY + 50)) {
                    Aimbot.setAimTarget(target);
                    return true;
                }
                btnX += 65;
            }
            Aimbot.EntityTarget[] entityTargets = Aimbot.EntityTarget.values();
            btnX = wX + 60;
            for (Aimbot.EntityTarget target : entityTargets) {
                if (mouseX >= (double)btnX && mouseX <= (double)(btnX + 55) && mouseY >= (double)(wY + 57) && mouseY <= (double)(wY + 75)) {
                    Aimbot.setEntityTarget(target);
                    return true;
                }
                btnX += 58;
            }
        }
        if (this.showCustomSkyWindow) {
            wX = this.field_22789 / 2 - 100;
            wY = this.field_22790 / 2 - 80;
            wW = 200;
            if (mouseX >= (double)(wX + wW - 18) && mouseX <= (double)(wX + wW - 4) && mouseY >= (double)(wY + 3) && mouseY <= (double)(wY + 17)) {
                this.showCustomSkyWindow = false;
                return true;
            }
            CustomSky.SkyMode[] modes = CustomSky.SkyMode.values();
            btnY = wY + 30;
            for (CustomSky.SkyMode mode : modes) {
                if (mouseX >= (double)(wX + 10) && mouseX <= (double)(wX + wW - 10) && mouseY >= (double)btnY && mouseY <= (double)(btnY + 20)) {
                    CustomSky.setMode(mode);
                    return true;
                }
                btnY += 24;
            }
        }
        if (this.showKeybindWindow) {
            wX = this.field_22789 / 2 - 150;
            wY = this.field_22790 / 2 - 120;
            wW = 300;
            int wH = 240;
            if (mouseX >= (double)(wX + wW - 18) && mouseX <= (double)(wX + wW - 4) && mouseY >= (double)(wY + 3) && mouseY <= (double)(wY + 17)) {
                this.showKeybindWindow = false;
                this.waitingForKey = false;
                this.selectedModuleForKeybind = null;
                return true;
            }
            if (!this.waitingForKey) {
                int moduleY = wY + 30;
                for (Module module : ModuleManager.getInstance().getModules()) {
                    if (moduleY > wY + wH - 20) break;
                    if (mouseX >= (double)(wX + 10) && mouseX <= (double)(wX + wW - 10) && mouseY >= (double)moduleY && mouseY <= (double)(moduleY + 14)) {
                        this.selectedModuleForKeybind = module;
                        this.waitingForKey = true;
                        return true;
                    }
                    moduleY += 16;
                }
            }
        }
        for (Panel panel : this.panels) {
            if (!panel.mouseClicked(mouseX, mouseY, button)) continue;
            return true;
        }
        return super.method_25402(mouseX, mouseY, button);
    }

    public boolean method_25403(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (this.showSpeedWindow) {
            int wX = this.field_22789 / 2 - 100;
            int wY = this.field_22790 / 2 - 50;
            int wW = 200;
            int sliderX = wX + 20;
            int sliderY = wY + 50;
            int sliderW = wW - 40;
            int sliderH = 8;
            if (mouseX >= (double)sliderX && mouseX <= (double)(sliderX + sliderW) && mouseY >= (double)(sliderY - 10) && mouseY <= (double)(sliderY + sliderH + 10)) {
                float percent = (float)Math.max(0.0, Math.min(1.0, (mouseX - (double)sliderX) / (double)sliderW));
                Speed.setSpeed(1.0f + percent * 4.0f);
                return true;
            }
        }
        for (Panel panel : this.panels) {
            if (!panel.mouseDragged(mouseX, mouseY, button, deltaX, deltaY)) continue;
            return true;
        }
        return super.method_25403(mouseX, mouseY, button, deltaX, deltaY);
    }

    public boolean method_25406(double mouseX, double mouseY, int button) {
        for (Panel panel : this.panels) {
            panel.mouseReleased(mouseX, mouseY, button);
        }
        return super.method_25406(mouseX, mouseY, button);
    }

    public boolean method_25401(double mouseX, double mouseY, double verticalAmount) {
        for (Panel panel : this.panels) {
            if (!panel.mouseScrolled(mouseX, mouseY, verticalAmount)) continue;
            return true;
        }
        return super.method_25401(mouseX, mouseY, verticalAmount);
    }

    public boolean method_25404(int keyCode, int scanCode, int modifiers) {
        if (this.waitingForKey && this.selectedModuleForKeybind != null) {
            if (keyCode == 256) {
                this.waitingForKey = false;
                this.selectedModuleForKeybind = null;
            } else if (keyCode == 261) {
                this.selectedModuleForKeybind.setKeyBind(-1);
                this.waitingForKey = false;
                this.selectedModuleForKeybind = null;
            } else {
                this.selectedModuleForKeybind.setKeyBind(keyCode);
                this.waitingForKey = false;
                this.selectedModuleForKeybind = null;
            }
            return true;
        }
        return super.method_25404(keyCode, scanCode, modifiers);
    }

    public void openFriendsWindow() {
        this.closeAllWindows();
        this.showFriendsWindow = true;
    }

    public void openSpeedWindow() {
        this.closeAllWindows();
        this.showSpeedWindow = true;
    }

    public void openJumpCirclesWindow() {
        this.closeAllWindows();
        this.showJumpCirclesWindow = true;
    }

    public void openAimbotWindow() {
        this.closeAllWindows();
        this.showAimbotWindow = true;
    }

    public void openCustomSkyWindow() {
        this.closeAllWindows();
        this.showCustomSkyWindow = true;
    }

    public void openKeybindWindow() {
        this.closeAllWindows();
        this.showKeybindWindow = true;
    }

    private void closeAllWindows() {
        this.showFriendsWindow = false;
        this.showSpeedWindow = false;
        this.showJumpCirclesWindow = false;
        this.showAimbotWindow = false;
        this.showCustomSkyWindow = false;
        this.showKeybindWindow = false;
        this.friendInput.field_22764 = false;
    }

    public boolean method_25421() {
        return false;
    }
}

