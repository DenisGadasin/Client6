/*
 * Decompiled with CFR 0.152.
 */
package yourmod.modules;

public enum ModuleCategory {
    COMBAT("Combat", "\u2694"),
    MOVEMENT("Movement", "\u2933"),
    RENDER("Render", "\u2726"),
    PLAYER("Player", "\u263a"),
    MISC("Misc", "\u2699");

    private final String displayName;
    private final String icon;

    private ModuleCategory(String displayName, String icon) {
        this.displayName = displayName;
        this.icon = icon;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getIcon() {
        return this.icon;
    }
}

