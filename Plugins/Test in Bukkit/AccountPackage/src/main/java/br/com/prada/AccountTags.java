package br.com.prada;

import org.bukkit.ChatColor;

public enum AccountTags {

    ADMIN(ChatColor.DARK_RED + "ADMIN"),
    FUDELANCIO(ChatColor.DARK_BLUE + "FUDELANCIO");

    private final String display;

    AccountTags(String display) {
        this.display = display;
    }

    public String getDisplay() {
        return display;
    }
    
    public static AccountTags fromString(String name) {
        for (AccountTags tag : values()) {
            if (tag.name().equalsIgnoreCase(name)) {
                return tag;
            }
        }
        return null;
    }
}
