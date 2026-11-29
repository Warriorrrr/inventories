package dev.warriorrr.inventories.gui.input;

import dev.warriorrr.inventories.gui.MenuInventory;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.ApiStatus;

public interface UserInputMethod<T extends InputOptionsBuilder> {
    void startAwaitingInput(final Player player, final MenuInventory currentInventory, T options);

    /**
     * {@return the maximum supported text length for this input method type}
     */
    @Deprecated(forRemoval = true, since = "1.1.6")
    TextLength maximumTextLength();

    @ApiStatus.OverrideOnly
    T newOptionsBuilder();

    default void disable() {}
}
