/*
 * Decompiled with CFR 0.152.
 */
package yourmod.modules;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;
import yourmod.modules.combat.Aimbot;
import yourmod.modules.combat.AutoCrit;
import yourmod.modules.combat.AutoPearl;
import yourmod.modules.combat.KillAura;
import yourmod.modules.combat.TriggerBot;
import yourmod.modules.combat.Velocity;
import yourmod.modules.misc.AntiAFK;
import yourmod.modules.misc.AutoFish;
import yourmod.modules.misc.BindGui;
import yourmod.modules.misc.CooldownGui;
import yourmod.modules.misc.StaffCheck;
import yourmod.modules.movement.Fly;
import yourmod.modules.movement.NoFall;
import yourmod.modules.movement.Speed;
import yourmod.modules.movement.Sprint;
import yourmod.modules.movement.Step;
import yourmod.modules.player.AutoEat;
import yourmod.modules.player.ChestStealer;
import yourmod.modules.player.EffectStatus;
import yourmod.modules.player.InvMove;
import yourmod.modules.render.CustomCrosshair;
import yourmod.modules.render.CustomSky;
import yourmod.modules.render.ESP;
import yourmod.modules.render.Fullbright;
import yourmod.modules.render.JumpCircles;
import yourmod.modules.render.NoHurtCam;
import yourmod.modules.render.Tracers;

public class ModuleManager {
    private static ModuleManager INSTANCE;
    private final List<Module> modules = new ArrayList<Module>();

    public ModuleManager() {
        INSTANCE = this;
        this.registerModules();
    }

    private void registerModules() {
        this.modules.add(new KillAura());
        this.modules.add(new TriggerBot());
        this.modules.add(new AutoCrit());
        this.modules.add(new Velocity());
        this.modules.add(new AutoPearl());
        this.modules.add(new Aimbot());
        this.modules.add(new Fly());
        this.modules.add(new Speed());
        this.modules.add(new Sprint());
        this.modules.add(new NoFall());
        this.modules.add(new Step());
        this.modules.add(new Fullbright());
        this.modules.add(new ESP());
        this.modules.add(new Tracers());
        this.modules.add(new NoHurtCam());
        this.modules.add(new JumpCircles());
        this.modules.add(new CustomCrosshair());
        this.modules.add(new CustomSky());
        this.modules.add(new AutoEat());
        this.modules.add(new ChestStealer());
        this.modules.add(new InvMove());
        this.modules.add(new EffectStatus());
        this.modules.add(new AntiAFK());
        this.modules.add(new AutoFish());
        this.modules.add(new BindGui());
        this.modules.add(new CooldownGui());
        this.modules.add(new StaffCheck());
    }

    public void onTick() {
        for (Module module : this.modules) {
            if (!module.isEnabled()) continue;
            module.onTick();
        }
    }

    public List<Module> getModules() {
        return this.modules;
    }

    public List<Module> getModulesByCategory(ModuleCategory category) {
        return this.modules.stream().filter(m -> m.getCategory() == category).collect(Collectors.toList());
    }

    public <T extends Module> T getModule(Class<T> clazz) {
        return (T)((Module)this.modules.stream().filter(m -> m.getClass() == clazz).findFirst().orElse(null));
    }

    public Module getModule(String name) {
        return this.modules.stream().filter(m -> m.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }

    public static ModuleManager getInstance() {
        return INSTANCE;
    }
}

