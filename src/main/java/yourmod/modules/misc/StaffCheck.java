/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_310
 *  net.minecraft.class_640
 */
package yourmod.modules.misc;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_310;
import net.minecraft.class_640;
import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class StaffCheck
extends Module {
    private static boolean moduleEnabled = false;
    private static int windowX = 10;
    private static int windowY = 300;
    private static final String[] ADMIN_PATTERNS = new String[]{"admin", "mod", "helper", "owner", "staff", "\u0430\u0434\u043c\u0438\u043d", "\u043c\u043e\u0434\u0435\u0440", "\u0445\u0435\u043b\u043f\u0435\u0440", "\u0432\u043b\u0430\u0434\u0435\u043b\u0435\u0446"};

    public StaffCheck() {
        super("StaffCheck", "Shows online staff members", ModuleCategory.MISC);
    }

    @Override
    public void onEnable() {
        moduleEnabled = true;
    }

    @Override
    public void onDisable() {
        moduleEnabled = false;
    }

    @Override
    public void onTick() {
    }

    public static List<StaffMember> getOnlineStaff() {
        ArrayList<StaffMember> staff = new ArrayList<StaffMember>();
        class_310 mc = class_310.method_1551();
        if (mc.method_1562() == null) {
            return staff;
        }
        for (class_640 entry : mc.method_1562().method_2880()) {
            String name = entry.method_2966().getName();
            String displayName = entry.method_2971() != null ? entry.method_2971().getString().toLowerCase() : name.toLowerCase();
            String role = StaffCheck.detectRole(displayName, name);
            if (role == null) continue;
            staff.add(new StaffMember(name, role));
        }
        return staff;
    }

    private static String detectRole(String displayName, String name) {
        String lower = displayName.toLowerCase();
        String nameLower = name.toLowerCase();
        if (lower.contains("owner") || lower.contains("\u0432\u043b\u0430\u0434\u0435\u043b\u0435\u0446")) {
            return "Owner";
        }
        if (lower.contains("admin") || lower.contains("\u0430\u0434\u043c\u0438\u043d")) {
            return "Admin";
        }
        if (lower.contains("mod") || lower.contains("\u043c\u043e\u0434\u0435\u0440")) {
            return "Moder";
        }
        if (lower.contains("helper") || lower.contains("\u0445\u0435\u043b\u043f\u0435\u0440")) {
            return "Helper";
        }
        if (lower.contains("staff") || lower.contains("\u0441\u0442\u0430\u0444\u0444")) {
            return "Staff";
        }
        for (String pattern : ADMIN_PATTERNS) {
            if (!nameLower.contains(pattern)) continue;
            return "Staff";
        }
        return null;
    }

    public static boolean isModuleEnabled() {
        return moduleEnabled;
    }

    public static int getWindowX() {
        return windowX;
    }

    public static int getWindowY() {
        return windowY;
    }

    public static void setWindowX(int x) {
        windowX = x;
    }

    public static void setWindowY(int y) {
        windowY = y;
    }

    public static class StaffMember {
        public final String name;
        public final String role;

        public StaffMember(String name, String role) {
            this.name = name;
            this.role = role;
        }
    }
}

