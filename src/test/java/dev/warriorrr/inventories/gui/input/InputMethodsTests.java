package dev.warriorrr.inventories.gui.input;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;

public class InputMethodsTests {
    @Test
    void testKeys_isNotEmpty() {
        assertFalse(InputMethods.keys().isEmpty(), "InputMethods#keys must not be empty");
    }
}
