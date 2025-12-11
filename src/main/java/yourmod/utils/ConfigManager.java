/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 */
package yourmod.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.util.HashMap;
import java.util.Map;
import yourmod.FaeroClient;
import yourmod.modules.Module;

public class ConfigManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final File CONFIG_FILE = new File("config/faeroclient.json");

    public static void save() {
        try {
            CONFIG_FILE.getParentFile().mkdirs();
            HashMap<String, ModuleConfig> configs = new HashMap<String, ModuleConfig>();
            for (Module module : FaeroClient.getInstance().getModuleManager().getModules()) {
                ModuleConfig config = new ModuleConfig();
                config.enabled = module.isEnabled();
                config.keyBind = module.getKeyBind();
                configs.put(module.getName(), config);
            }
            try (FileWriter writer = new FileWriter(CONFIG_FILE);){
                GSON.toJson(configs, (Appendable)writer);
            }
        }
        catch (IOException e) {
            System.err.println("[FaeroClient] Failed to save config: " + e.getMessage());
        }
    }

    public static void load() {
        if (!CONFIG_FILE.exists()) {
            return;
        }
        try (FileReader reader = new FileReader(CONFIG_FILE);){
            Map configs = (Map)GSON.fromJson((Reader)reader, Map.class);
            if (configs == null) {
                return;
            }
            for (Module module : FaeroClient.getInstance().getModuleManager().getModules()) {
                Map config = (Map)configs.get(module.getName());
                if (config == null) continue;
                if (config.containsKey("enabled") && ((Boolean)config.get("enabled")).booleanValue()) {
                    module.enable();
                }
                if (!config.containsKey("keyBind")) continue;
                module.setKeyBind(((Double)config.get("keyBind")).intValue());
            }
        }
        catch (IOException e) {
            System.err.println("[FaeroClient] Failed to load config: " + e.getMessage());
        }
    }

    private static class ModuleConfig {
        boolean enabled;
        int keyBind;

        private ModuleConfig() {
        }
    }
}

