package dev.warriorrr.inventories.gui.input;

import com.google.common.base.Preconditions;
import org.jetbrains.annotations.Range;

/**
 * Represents a desired amount of characters to be usable in an input method.
 * @param characters The amount of characters
 * @deprecated Scheduled for removal in 1.2.0, UX between the various input methods varies wildly, it's best to reference a specific input method directly.
 */
@Deprecated(forRemoval = true, since = "1.1.6")
public record TextLength(@Range(from = 1, to = Integer.MAX_VALUE) int characters) implements Comparable<TextLength> {
    public TextLength {
        Preconditions.checkArgument(characters > 0, "characters must be positive, got %s", characters);
    }

    @Override
    public int compareTo(TextLength o) {
        return Integer.compare(this.characters, o.characters);
    }

    /**
     * @param characters The minimum number of needed characters
     * @return A new {@link TextLength} instance.
     * @throws IllegalArgumentException if characters &lt;= 0
     */
    public static TextLength ofAtLeast(final @Range(from = 1, to = Integer.MAX_VALUE) int characters) {
        Preconditions.checkArgument(characters > 0, "characters must be positive, got %s", characters);
        return new TextLength(characters);
    }
}
