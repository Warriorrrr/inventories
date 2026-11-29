package dev.warriorrr.inventories.gui.input;

import org.bukkit.entity.Player;

public record PlayerInput(Player player, String text) {
    public String getText() {
        return this.text();
    }
}
