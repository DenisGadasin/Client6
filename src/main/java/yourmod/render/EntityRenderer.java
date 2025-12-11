/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext
 *  net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents
 *  net.minecraft.class_1296
 *  net.minecraft.class_1297
 *  net.minecraft.class_1308
 *  net.minecraft.class_1309
 *  net.minecraft.class_1588
 *  net.minecraft.class_1657
 *  net.minecraft.class_238
 *  net.minecraft.class_243
 *  net.minecraft.class_286
 *  net.minecraft.class_287
 *  net.minecraft.class_287$class_7433
 *  net.minecraft.class_289
 *  net.minecraft.class_290
 *  net.minecraft.class_293$class_5596
 *  net.minecraft.class_310
 *  net.minecraft.class_4587
 *  net.minecraft.class_757
 *  org.joml.Matrix4f
 */
package yourmod.render;

import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.class_1296;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1588;
import net.minecraft.class_1657;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import org.joml.Matrix4f;
import yourmod.modules.ModuleManager;
import yourmod.modules.render.ESP;
import yourmod.modules.render.JumpCircles;
import yourmod.modules.render.Tracers;

public class EntityRenderer {
    private final class_310 mc = class_310.method_1551();

    public void register() {
        WorldRenderEvents.AFTER_ENTITIES.register(this::onWorldRender);
    }

    private void onWorldRender(WorldRenderContext context) {
        if (this.mc.field_1724 == null || this.mc.field_1687 == null) {
            return;
        }
        class_4587 matrices = context.matrixStack();
        class_243 camera = context.camera().method_19326();
        if (ModuleManager.getInstance() != null) {
            Tracers tracersModule;
            ESP espModule = ModuleManager.getInstance().getModule(ESP.class);
            if (espModule != null && espModule.isEnabled()) {
                this.renderESP(matrices, camera);
            }
            if ((tracersModule = ModuleManager.getInstance().getModule(Tracers.class)) != null && tracersModule.isEnabled()) {
                this.renderTracers(matrices, camera, context.tickDelta());
            }
        }
        if (JumpCircles.isModuleEnabled()) {
            this.renderJumpCircles(matrices, camera);
        }
    }

    private void renderESP(class_4587 matrices, class_243 camera) {
        for (class_1297 entity : this.mc.field_1687.method_18112()) {
            class_1309 living;
            if (entity == this.mc.field_1724 || !(entity instanceof class_1309) || !(living = (class_1309)entity).method_5805()) continue;
            boolean isPlayer = entity instanceof class_1657;
            boolean isHostile = entity instanceof class_1588;
            boolean isPassive = entity instanceof class_1296;
            if (isPlayer && !ESP.isShowPlayers() || !isPlayer && !ESP.isShowMobs()) continue;
            class_238 box = entity.method_5829().method_989(-camera.field_1352, -camera.field_1351, -camera.field_1350);
            int color = isPlayer ? -65536 : (isHostile ? Short.MIN_VALUE : -16711936);
            this.renderBox(matrices, box, color);
        }
    }

    private void renderTracers(class_4587 matrices, class_243 camera, float tickDelta) {
        class_243 start = new class_243(0.0, (double)this.mc.field_1724.method_5751(), 0.0);
        for (class_1297 entity : this.mc.field_1687.method_18112()) {
            if (entity == this.mc.field_1724 || !entity.method_5805()) continue;
            boolean isPlayer = entity instanceof class_1657;
            boolean isMob = entity instanceof class_1308;
            if (isPlayer && !Tracers.isShowPlayers() || isMob && !Tracers.isShowMobs() || !isPlayer && !isMob) continue;
            class_243 entityPos = entity.method_19538().method_1031(0.0, (double)(entity.method_17682() / 2.0f), 0.0).method_1020(camera);
            int color = isPlayer ? -65536 : (entity instanceof class_1588 ? Short.MIN_VALUE : -16711936);
            this.renderLine(matrices, start, entityPos, color);
        }
    }

    private void renderJumpCircles(class_4587 matrices, class_243 camera) {
        for (JumpCircles.JumpCircle circle : JumpCircles.getCircles()) {
            float alpha = circle.getAlpha();
            float radius = circle.getRadius();
            if (alpha <= 0.0f) continue;
            int baseColor = circle.getColor();
            int colorWithAlpha = baseColor & 0xFFFFFF | (int)(alpha * 255.0f) << 24;
            double x = circle.x - camera.field_1352;
            double y = circle.y - camera.field_1351 + 0.01;
            double z = circle.z - camera.field_1350;
            if (JumpCircles.getMode() == JumpCircles.CircleMode.BLUR) {
                for (int i = 0; i < 3; ++i) {
                    float blurRadius = radius * (1.0f + (float)i * 0.2f);
                    int blurAlpha = (int)(alpha * 255.0f * (1.0f - (float)i * 0.3f));
                    int blurColor = baseColor & 0xFFFFFF | blurAlpha << 24;
                    this.renderCircle(matrices, x, y, z, blurRadius, blurColor);
                }
                continue;
            }
            this.renderCircle(matrices, x, y, z, radius, colorWithAlpha);
        }
    }

    private void renderBox(class_4587 matrices, class_238 box, int color) {
        float a = (float)(color >> 24 & 0xFF) / 255.0f;
        float r = (float)(color >> 16 & 0xFF) / 255.0f;
        float g = (float)(color >> 8 & 0xFF) / 255.0f;
        float b = (float)(color & 0xFF) / 255.0f;
        matrices.method_22903();
        RenderSystem.enableBlend();
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(class_757::method_34540);
        class_287 buffer = class_289.method_1348().method_1349();
        buffer.method_1328(class_293.class_5596.field_29344, class_290.field_1576);
        Matrix4f matrix = matrices.method_23760().method_23761();
        buffer.method_22918(matrix, (float)box.field_1323, (float)box.field_1322, (float)box.field_1321).method_22915(r, g, b, a).method_1344();
        buffer.method_22918(matrix, (float)box.field_1320, (float)box.field_1322, (float)box.field_1321).method_22915(r, g, b, a).method_1344();
        buffer.method_22918(matrix, (float)box.field_1320, (float)box.field_1322, (float)box.field_1321).method_22915(r, g, b, a).method_1344();
        buffer.method_22918(matrix, (float)box.field_1320, (float)box.field_1322, (float)box.field_1324).method_22915(r, g, b, a).method_1344();
        buffer.method_22918(matrix, (float)box.field_1320, (float)box.field_1322, (float)box.field_1324).method_22915(r, g, b, a).method_1344();
        buffer.method_22918(matrix, (float)box.field_1323, (float)box.field_1322, (float)box.field_1324).method_22915(r, g, b, a).method_1344();
        buffer.method_22918(matrix, (float)box.field_1323, (float)box.field_1322, (float)box.field_1324).method_22915(r, g, b, a).method_1344();
        buffer.method_22918(matrix, (float)box.field_1323, (float)box.field_1322, (float)box.field_1321).method_22915(r, g, b, a).method_1344();
        buffer.method_22918(matrix, (float)box.field_1323, (float)box.field_1325, (float)box.field_1321).method_22915(r, g, b, a).method_1344();
        buffer.method_22918(matrix, (float)box.field_1320, (float)box.field_1325, (float)box.field_1321).method_22915(r, g, b, a).method_1344();
        buffer.method_22918(matrix, (float)box.field_1320, (float)box.field_1325, (float)box.field_1321).method_22915(r, g, b, a).method_1344();
        buffer.method_22918(matrix, (float)box.field_1320, (float)box.field_1325, (float)box.field_1324).method_22915(r, g, b, a).method_1344();
        buffer.method_22918(matrix, (float)box.field_1320, (float)box.field_1325, (float)box.field_1324).method_22915(r, g, b, a).method_1344();
        buffer.method_22918(matrix, (float)box.field_1323, (float)box.field_1325, (float)box.field_1324).method_22915(r, g, b, a).method_1344();
        buffer.method_22918(matrix, (float)box.field_1323, (float)box.field_1325, (float)box.field_1324).method_22915(r, g, b, a).method_1344();
        buffer.method_22918(matrix, (float)box.field_1323, (float)box.field_1325, (float)box.field_1321).method_22915(r, g, b, a).method_1344();
        buffer.method_22918(matrix, (float)box.field_1323, (float)box.field_1322, (float)box.field_1321).method_22915(r, g, b, a).method_1344();
        buffer.method_22918(matrix, (float)box.field_1323, (float)box.field_1325, (float)box.field_1321).method_22915(r, g, b, a).method_1344();
        buffer.method_22918(matrix, (float)box.field_1320, (float)box.field_1322, (float)box.field_1321).method_22915(r, g, b, a).method_1344();
        buffer.method_22918(matrix, (float)box.field_1320, (float)box.field_1325, (float)box.field_1321).method_22915(r, g, b, a).method_1344();
        buffer.method_22918(matrix, (float)box.field_1320, (float)box.field_1322, (float)box.field_1324).method_22915(r, g, b, a).method_1344();
        buffer.method_22918(matrix, (float)box.field_1320, (float)box.field_1325, (float)box.field_1324).method_22915(r, g, b, a).method_1344();
        buffer.method_22918(matrix, (float)box.field_1323, (float)box.field_1322, (float)box.field_1324).method_22915(r, g, b, a).method_1344();
        buffer.method_22918(matrix, (float)box.field_1323, (float)box.field_1325, (float)box.field_1324).method_22915(r, g, b, a).method_1344();
        class_286.method_43433((class_287.class_7433)buffer.method_1326());
        RenderSystem.enableDepthTest();
        RenderSystem.disableBlend();
        matrices.method_22909();
    }

    private void renderLine(class_4587 matrices, class_243 start, class_243 end, int color) {
        float a = (float)(color >> 24 & 0xFF) / 255.0f;
        float r = (float)(color >> 16 & 0xFF) / 255.0f;
        float g = (float)(color >> 8 & 0xFF) / 255.0f;
        float b = (float)(color & 0xFF) / 255.0f;
        matrices.method_22903();
        RenderSystem.enableBlend();
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(class_757::method_34540);
        class_287 buffer = class_289.method_1348().method_1349();
        buffer.method_1328(class_293.class_5596.field_29344, class_290.field_1576);
        Matrix4f matrix = matrices.method_23760().method_23761();
        buffer.method_22918(matrix, (float)start.field_1352, (float)start.field_1351, (float)start.field_1350).method_22915(r, g, b, a).method_1344();
        buffer.method_22918(matrix, (float)end.field_1352, (float)end.field_1351, (float)end.field_1350).method_22915(r, g, b, a).method_1344();
        class_286.method_43433((class_287.class_7433)buffer.method_1326());
        RenderSystem.enableDepthTest();
        RenderSystem.disableBlend();
        matrices.method_22909();
    }

    private void renderCircle(class_4587 matrices, double x, double y, double z, float radius, int color) {
        float a = (float)(color >> 24 & 0xFF) / 255.0f;
        float r = (float)(color >> 16 & 0xFF) / 255.0f;
        float g = (float)(color >> 8 & 0xFF) / 255.0f;
        float b = (float)(color & 0xFF) / 255.0f;
        matrices.method_22903();
        RenderSystem.enableBlend();
        RenderSystem.disableDepthTest();
        RenderSystem.disableCull();
        RenderSystem.setShader(class_757::method_34540);
        class_287 buffer = class_289.method_1348().method_1349();
        buffer.method_1328(class_293.class_5596.field_29345, class_290.field_1576);
        Matrix4f matrix = matrices.method_23760().method_23761();
        int segments = 32;
        for (int i = 0; i <= segments; ++i) {
            float angle = (float)((double)(i * 2) * Math.PI / (double)segments);
            float px = (float)x + (float)Math.cos(angle) * radius;
            float pz = (float)z + (float)Math.sin(angle) * radius;
            buffer.method_22918(matrix, px, (float)y, pz).method_22915(r, g, b, a).method_1344();
        }
        class_286.method_43433((class_287.class_7433)buffer.method_1326());
        RenderSystem.enableCull();
        RenderSystem.enableDepthTest();
        RenderSystem.disableBlend();
        matrices.method_22909();
    }
}

