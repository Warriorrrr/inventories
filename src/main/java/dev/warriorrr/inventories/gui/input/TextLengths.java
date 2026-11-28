package dev.warriorrr.inventories.gui.input;

/**
 * Holder for ambitious text lengths
 * @deprecated Scheduled for removal in 1.2.0, UX between the various input methods varies wildly, it's best to reference a specific input method directly.
 */
@Deprecated(forRemoval = true, since = "1.1.6")
public class TextLengths {
    private TextLengths() {}

    public static final TextLength SHORT = TextLength.ofAtLeast(15);
    public static final TextLength LONG = TextLength.ofAtLeast(256);
}
