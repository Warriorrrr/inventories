package dev.warriorrr.inventories.gui.input;

import dev.warriorrr.inventories.gui.input.impl.dialog.DialogInputOptionsBuilder;
import dev.warriorrr.inventories.gui.input.impl.sign.SignInputOptionsBuilder;
import dev.warriorrr.inventories.gui.input.impl.text.ChatInputOptionsBuilder;
import net.kyori.adventure.key.Key;
import org.jetbrains.annotations.Unmodifiable;

import java.util.Collection;

/**
 * @deprecated Renamed to {@link InputMethods}
 */
@Deprecated(forRemoval = true, since = "1.1.6")
public class BuiltinInputMethods {
    private BuiltinInputMethods() {}

    /**
     * Key for the builtin chat input method.
     */
    public static final InputMethodKey<ChatInputOptionsBuilder> CHAT = InputMethods.CHAT;

    /**
     * Key for the builtin sign input method.
     */
    public static final InputMethodKey<SignInputOptionsBuilder> SIGN = InputMethods.SIGN;

    /**
     * Key for the builtin dialog input method.
     */
    public static final InputMethodKey<DialogInputOptionsBuilder> DIALOG = InputMethods.DIALOG;

    /**
     * {@return the keys for all builtin input methods}
     */
    public static @Unmodifiable Collection<Key> keys() {
        return InputMethods.keys();
    }
}
