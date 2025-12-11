/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2874
 *  net.minecraft.class_765
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package yourmod.mixin;

import net.minecraft.class_2874;
import net.minecraft.class_765;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import yourmod.modules.render.Fullbright;

@Mixin(value={class_765.class})
public class LightmapMixin {
    @Inject(method={"getBrightness"}, at={@At(value="HEAD")}, cancellable=true)
    private static void onGetBrightness(class_2874 type, int lightLevel, CallbackInfoReturnable<Float> cir) {
        if (Fullbright.isModuleEnabled()) {
            cir.setReturnValue((Object)Float.valueOf(1.0f));
        }
    }
}

